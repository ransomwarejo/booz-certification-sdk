package com.sogel.booz.config;

import com.sogel.booz.blockchain.CertificationBlockchainService;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.http.HttpService;

@Configuration
@ConfigurationProperties(prefix = "certification")
public class CertificationConfig {

    // Blockchain node
    private String nodeUrl = "https://rpc-amoy.polygon.technology";
    // Smart contract address
    private String contractAddress;

    // License key (optional, if license validation is enforced)
    private String licenseKey;

    private long chainId = -1; // -1 = récupération automatique

    // Paramètres de gaz
    private Long gasPrice;          // prix du gaz legacy (wei)
    private Long maxPriorityFee;    // pourboire max (wei)
    private Long maxFee;            // frais max par gaz (wei)
    private Long gasLimit = 4_000_000L; // limite de gaz

    public long getChainId() { return chainId; }
    public void setChainId(long chainId) { this.chainId = chainId; }

    // Getters & setters
    public String getNodeUrl() { return nodeUrl; }
    public void setNodeUrl(String nodeUrl) { this.nodeUrl = nodeUrl; }
    public String getContractAddress() { return contractAddress; }
    public void setContractAddress(String contractAddress) { this.contractAddress = contractAddress; }
    public String getLicenseKey() { return licenseKey; }
    public void setLicenseKey(String licenseKey) { this.licenseKey = licenseKey; }

    public Long getGasPrice() { return gasPrice; }
    public void setGasPrice(Long gasPrice) { this.gasPrice = gasPrice; }
    public Long getMaxPriorityFee() { return maxPriorityFee; }
    public void setMaxPriorityFee(Long maxPriorityFee) { this.maxPriorityFee = maxPriorityFee; }
    public Long getMaxFee() { return maxFee; }
    public void setMaxFee(Long maxFee) { this.maxFee = maxFee; }
    public Long getGasLimit() { return gasLimit; }
    public void setGasLimit(Long gasLimit) { this.gasLimit = gasLimit; }

    // Expose Web3j as a Spring bean
    @Bean
    public Web3j web3j() {
        return Web3j.build(new HttpService(nodeUrl));
    }


    // The configuration properties bean itself is automatically registered by @ConfigurationProperties

    // Dans CertificationConfig.java, ajoutez :
    @Bean
    public CertificationBlockchainService certificationBlockchainService(Web3j web3j, CertificationConfig config) {
        return new CertificationBlockchainService(web3j, config);
    }
}