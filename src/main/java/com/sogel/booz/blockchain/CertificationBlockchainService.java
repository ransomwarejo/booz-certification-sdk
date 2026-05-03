package com.sogel.booz.blockchain;

import com.sogel.booz.blockchain.exception.DocumentNotFoundException;
import com.sogel.booz.config.CertificationConfig;
import com.sogel.booz.contract.DocumentCertification;
import com.sogel.booz.crypto.HashUtil;
import com.sogel.booz.crypto.Signature;
import com.sogel.booz.crypto.SignatureUtil;
import com.sogel.booz.model.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.exceptions.TransactionException;
import org.web3j.tx.RawTransactionManager;
import org.web3j.tx.TransactionManager;
import org.web3j.tx.gas.ContractGasProvider;
import org.web3j.tx.gas.DefaultGasProvider;
import org.web3j.tx.response.PollingTransactionReceiptProcessor;

import java.io.IOException;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;

public class CertificationBlockchainService {

    private static final Logger log = LoggerFactory.getLogger(CertificationBlockchainService.class);

    private final Web3j web3j;
    private final CertificationConfig config;
    private final BlockchainConnector readOnlyConnector;   // for read-only queries

    public CertificationBlockchainService(Web3j web3j, CertificationConfig config) {
        this.web3j = web3j;
        this.config = config;
        this.readOnlyConnector = new Web3jConnector(web3j, config);
    }

    /**
     * Main certification flow.
     */
    public CertificationResult certify(CertificationRequest request, Credentials credentials) {
        // 1. Hash du contenu
        Hash contentHash = HashUtil.hash(request.getContent());
        log.info("Certification demandée pour documentId: {}", request.getDocumentId());
        log.info("Hash du contenu: {}", contentHash);

        // 2. Version et previousHash
        BigInteger version;
        Hash previousHash;
        try {
            BigInteger currentVersion = readOnlyConnector.latestVersion(request.getDocumentId());
            if (currentVersion.signum() >= 0) {
                version = currentVersion.add(BigInteger.ONE);
                previousHash = readOnlyConnector.versionHash(request.getDocumentId(), currentVersion);
                log.info("Version précédente: {}, previousHash: {}", currentVersion, previousHash);
            } else {
                version = BigInteger.ZERO;
                previousHash = Hash.ZERO;
                log.info("Première version (nouveau document)");
            }
        } catch (Exception e) {
            version = BigInteger.ZERO;
            previousHash = Hash.ZERO;
            log.warn("Impossible de récupérer la version précédente, traitement comme nouveau document: {}", e.getMessage());
        }

        // 3. Vérification de l'issuer (optionnel, pour diagnostic)
        try {
            var contract = loadContractWithCredentials(credentials);
            var issuerInfo = contract.issuers(credentials.getAddress()).send();
            log.info("Issuer autorisé: nom={}, actif={}", issuerInfo.component1(), issuerInfo.component2());
        } catch (Exception e) {
            log.warn("Impossible de vérifier l'issuer pour l'adresse {}: {}", credentials.getAddress(), e.getMessage());
        }

        // 4. Signature
        Signature signature = SignatureUtil.sign(contentHash.getBytes(), credentials);
        log.info("Signature générée pour le hash");

        // 5. Transaction (une seule fois !)
        try {
            DocumentCertification txContract = loadContractWithCredentials(credentials);
            var receipt = txContract.certifyDocument(
                    contentHash.getBytes(),
                    signature.toBytes(),
                    request.getDocumentId(),
                    version,
                    previousHash.getBytes()
            ).send();
            String txHash = receipt.getTransactionHash();
            BigInteger blockNumber = receipt.getBlockNumber();
            log.info("Transaction réussie: txHash={}, block={}", txHash, blockNumber);
            return CertificationResult.success(request.getDocumentId(), txHash, blockNumber).build();
        } catch (TransactionException e) {
            // Gestion spécifique du "Hash exists"
            if (e.getMessage() != null && e.getMessage().contains("Hash exists")) {
                log.warn("Le hash existe déjà pour le documentId {}", request.getDocumentId());
                return CertificationResult.failure(request.getDocumentId(),
                        "Ce document a déjà été certifié (hash existant sur la blockchain).").build();
            }
            log.error("Certification transaction failed", e);
            return CertificationResult.failure(request.getDocumentId(), e.getMessage()).build();
        } catch (Exception e) {
            log.error("Erreur inattendue lors de la certification", e);
            return CertificationResult.failure(request.getDocumentId(), e.getMessage()).build();
        }
    }

    /**
     * Verify a document content against the blockchain.
     */
    public VerificationResult verify(byte[] content, String documentId) {
        Hash computedHash = HashUtil.hash(content);

        // Check if hash exists as authentic
        boolean authentic;
        try {
            authentic = readOnlyConnector.isAuthentic(computedHash);
        } catch (Exception e) {
            return VerificationResult.forged(documentId, computedHash)
                    .message("Verification query failed: " + e.getMessage())
                    .build();
        }

        if (authentic) {
            // Get stored hash from blockchain
            DocumentStruct struct = readOnlyConnector.getDocument(computedHash);
            Hash storedHash = struct != null ? struct.getDocHash() : null;
            return VerificationResult.authentic(documentId, storedHash, computedHash)
                    .build();
        } else {
            return VerificationResult.forged(documentId, computedHash).build();
        }
    }

    /**
     * Get full document info by document ID (using latest version).
     */
    public DocumentInfo getDocumentInfo(String documentId) {
        try {
            BigInteger version = readOnlyConnector.latestVersion(documentId);
            Hash hash = readOnlyConnector.versionHash(documentId, version);
            DocumentStruct struct = readOnlyConnector.getDocument(hash);
            if (struct == null) {
                throw new DocumentNotFoundException(documentId);
            }
            return DocumentInfo.builder()
                    .documentId(struct.getDocumentId())
                    // fileName and contentType would need to be stored elsewhere or retrieved from off-chain DB
                    // For now, we may not have them on-chain. The smart contract only stores hash, signature, version, etc.
                    // You may need to store metadata off-chain or add them in a future contract version.
                    .fileName("N/A")
                    .contentType("N/A")
                    .size(0)  // unknown
                    .hash(struct.getDocHash())
                    .createdAt(Instant.ofEpochSecond(struct.getTimestamp().longValue()))
                    .build();
        } catch (Exception e) {
            log.error("Error getting document info for {}", documentId, e);
            throw new DocumentNotFoundException(documentId, e);
        }
    }

   /* private DocumentCertification loadContractWithCredentials(Credentials credentials) {
        ContractGasProvider gasProvider = new DefaultGasProvider(); // or configurable
        return DocumentCertification.load(
                config.getContractAddress(),
                web3j,
                credentials,
                gasProvider
        );
    } */



    // Dans CertificationBlockchainService, remplacez la méthode loadContractWithCredentials
    private DocumentCertification loadContractWithCredentials(Credentials credentials) throws IOException {
        TransactionManager txManager = getTransactionManager(credentials);
        ContractGasProvider gasProvider = new SdkGasProvider(config, web3j);
        return DocumentCertification.load(
                config.getContractAddress(),
                web3j,
                txManager,
                gasProvider
        );
    }

    private TransactionManager getTransactionManager(Credentials credentials) throws IOException {
        long chainId = config.getChainId();
        if (chainId <= 0) {
            // Récupération automatique du chain ID depuis le nœud
            chainId = web3j.ethChainId().send().getChainId().longValue();
            log.info("Chain ID automatically detected: {}", chainId);
        }
        return new RawTransactionManager(
                web3j,
                credentials,
                chainId,
                new PollingTransactionReceiptProcessor(web3j, 1000, 40) // timeout 40s
        );
    }
}