package com.sogel.booz.blockchain;

import com.sogel.booz.config.CertificationConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameterName;
import org.web3j.tx.gas.ContractGasProvider;

import java.io.IOException;
import java.math.BigInteger;
public class SdkGasProvider implements ContractGasProvider {

    private static final Logger log = LoggerFactory.getLogger(SdkGasProvider.class);

    private final CertificationConfig config;
    private final Web3j web3j;

    // Marges de sécurité recommandées
    private static final BigInteger PRIORITY_FEE_MULTIPLIER = BigInteger.valueOf(130); // 1.3x
    private static final BigInteger MAX_FEE_MULTIPLIER = BigInteger.valueOf(2);       // 2x base fee classique

    public SdkGasProvider(CertificationConfig config, Web3j web3j) {
        this.config = config;
        this.web3j = web3j;
    }

    @Override
    public BigInteger getGasPrice(String contractFunc) {
        return getGasPrice(); // Legacy - à éviter si possible
    }

    @Override
    public BigInteger getGasPrice() {
        // Pour compatibilité legacy seulement
        if (config.getGasPrice() != null) {
            return BigInteger.valueOf(config.getGasPrice());
        }
        return BigInteger.valueOf(25_000_000_000L); // 25 Gwei fallback
    }

    @Override
    public BigInteger getGasLimit(String contractFunc) {
        // Priorité à la config, sinon valeur par défaut sécurisée
        if (config.getGasLimit() != null && config.getGasLimit() > 0) {
            return BigInteger.valueOf(config.getGasLimit());
        }
        // Valeurs sécurisées selon la fonction
        return switch (contractFunc != null ? contractFunc.toLowerCase() : "") {
            case "deploy" -> BigInteger.valueOf(8_000_000);
            case "certifydocument" -> BigInteger.valueOf(500_000);   // à ajuster après tests
            case "registerissuer" -> BigInteger.valueOf(150_000);
            default -> BigInteger.valueOf(1_000_000); // fallback sécurisé
        };
    }

    @Override
    public BigInteger getGasLimit() {
        return getGasLimit(null);
    }

    public BigInteger getMaxPriorityFeePerGas(String contractFunc) {
        if (config.getMaxPriorityFee() != null) {
            return BigInteger.valueOf(config.getMaxPriorityFee());
        }

        try {
            BigInteger networkPriority = web3j.ethMaxPriorityFeePerGas().send().getMaxPriorityFeePerGas();
            // Ajout d'une marge de sécurité
            return networkPriority.multiply(PRIORITY_FEE_MULTIPLIER).divide(BigInteger.valueOf(100));
        } catch (Exception e) {
            log.warn("Impossible de récupérer maxPriorityFeePerGas, fallback 2 Gwei", e);
            return BigInteger.valueOf(2_000_000_000L);
        }
    }

    public BigInteger getMaxFeePerGas(String contractFunc) {
        if (config.getMaxFee() != null) {
            return BigInteger.valueOf(config.getMaxFee());
        }

        try {
            // Meilleure façon : récupérer le baseFee du dernier bloc
            BigInteger baseFee = web3j.ethGetBlockByNumber(DefaultBlockParameterName.LATEST, false)
                    .send()
                    .getBlock()
                    .getBaseFeePerGas();

            BigInteger priorityFee = getMaxPriorityFeePerGas(contractFunc);

            // Formule recommandée : maxFee = 2 * baseFee + priorityFee
            return baseFee.multiply(MAX_FEE_MULTIPLIER).add(priorityFee);

        } catch (Exception e) {
            log.warn("Impossible de calculer maxFeePerGas, fallback à 60 Gwei", e);
            return BigInteger.valueOf(60_000_000_000L);
        }
    }
}