package com.sogel.booz.blockchain;

import com.sogel.booz.blockchain.exception.BlockchainCommunicationException;
import com.sogel.booz.config.CertificationConfig;
import com.sogel.booz.contract.DocumentCertification;
import com.sogel.booz.crypto.HashUtil;
import com.sogel.booz.crypto.Signature;
import com.sogel.booz.model.Hash;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.RemoteCall;
import org.web3j.protocol.core.RemoteFunctionCall;
import org.web3j.protocol.exceptions.TransactionException;
import org.web3j.tuples.generated.Tuple7;
import org.web3j.tx.ReadonlyTransactionManager;
import org.web3j.tx.gas.ContractGasProvider;
import org.web3j.tx.gas.StaticGasProvider;

import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

public class Web3jConnector implements BlockchainConnector {

    private static final Logger log = LoggerFactory.getLogger(Web3jConnector.class);

    private final DocumentCertification contract;
    private final Web3j web3j;

    public Web3jConnector(Web3j web3j, CertificationConfig config) {
        this.web3j = web3j;
        String contractAddress = config.getContractAddress();
        // Use a transaction manager / gas provider as per config
        // For simplicity, we'll use the credentials from config (but the service will pass them)
        // Actually, Web3jConnector should not hold credentials; the Certify method receives credentials.
        // For read-only calls, we only need Web3j + contract address.
        // We'll use the load method that doesn't require credentials for read-only calls.
        this.contract = DocumentCertification.load(
                contractAddress,
                web3j,
                new ReadonlyTransactionManager(web3j, contractAddress),  // dummy for reads
                new StaticGasProvider(BigInteger.ZERO, BigInteger.valueOf(4_000_000))
        );
    }

    // For transaction calls, we'll need to instantiate a contract with Credentials.
    // We'll do that inside certifyDocument (or have an overloaded load method).

    @Override
    public String certifyDocument(Hash docHash, Signature signature, String documentId, BigInteger version, Hash previousHash) {
        // This method will be called by the service after passing credentials.
        // We'll get credentials from the service layer and create a contract instance temporarily.

        // For the connector interface, we need a way to pass credentials.
        // Better: add an overload or let the service handle the transaction by creating a
        // contract instance with the provided credentials and gas provider. We'll adjust the design:
        // The service will directly use the contract wrapper with credentials, not through this connector.
        // So maybe certifyDocument should accept credentials. We'll refactor.
        throw new UnsupportedOperationException("Use the overloaded method with Credentials");
    }

    // Actually, to keep it clean, the service will manage the transaction contract instance.
    // For read-only calls, the connector can be used.

    @Override
    public boolean isAuthentic(Hash docHash) {
        try {
            return contract.isAuthentic(docHash.getBytes()).send();
        } catch (Exception e) {
            log.error("isAuthentic failed for hash {}", docHash, e);
            throw new BlockchainCommunicationException("Failed to check authenticity", e);
        }
    }

    @Override
    public DocumentStruct getDocument(Hash docHash) {
        try {
            Tuple7<byte[], byte[], BigInteger, String, BigInteger, byte[], String> result =
                    contract.documents(docHash.getBytes()).send();
            if (result.component1() == null || result.component1().length == 0) {
                return null;
            }
            return new DocumentStruct(
                    new Hash(result.component1()),   // docHash
                    result.component2(),             // signature
                    result.component3(),             // version
                    result.component4(),             // documentId
                    result.component5(),             // timestamp
                    new Hash(result.component6()),   // previousHash
                    result.component7()              // issuer address
            );
        } catch (Exception e) {
            log.error("getDocument failed for hash {}", docHash, e);
            throw new BlockchainCommunicationException("Failed to retrieve document", e);
        }
    }

    @Override
    public List<Hash> getDocumentHistory(String documentId) {
        try {
            List<byte[]> rawList = contract.getDocumentHistory(documentId).send();
            // convert each byte[] to Hash
            return rawList.stream()
                    .map(Hash::new)
                    .toList();
        } catch (Exception e) {
            log.error("getDocumentHistory failed for documentId {}", documentId, e);
            throw new BlockchainCommunicationException("Failed to retrieve document history", e);
        }
    }

    @Override
    public BigInteger latestVersion(String documentId) {
        try {
            return contract.latestVersion(documentId).send();
        } catch (Exception e) {
            log.error("latestVersion failed for documentId {}", documentId, e);
            throw new BlockchainCommunicationException("Failed to get latest version", e);
        }
    }

    @Override
    public Hash versionHash(String documentId, BigInteger version) {
        try {
            byte[] hashBytes = contract.versionHash(documentId, version).send();
            return new Hash(hashBytes);
        } catch (Exception e) {
            log.error("versionHash failed for documentId {} version {}", documentId, version, e);
            throw new BlockchainCommunicationException("Failed to get version hash", e);
        }
    }
}