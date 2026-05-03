package com.sogel.booz.contract;

import io.reactivex.Flowable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import org.web3j.abi.EventEncoder;
import org.web3j.abi.TypeReference;
import org.web3j.abi.datatypes.Address;
import org.web3j.abi.datatypes.Bool;
import org.web3j.abi.datatypes.DynamicArray;
import org.web3j.abi.datatypes.DynamicBytes;
import org.web3j.abi.datatypes.Event;
import org.web3j.abi.datatypes.Function;
import org.web3j.abi.datatypes.Type;
import org.web3j.abi.datatypes.Utf8String;
import org.web3j.abi.datatypes.generated.Bytes32;
import org.web3j.abi.datatypes.generated.Uint256;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameter;
import org.web3j.protocol.core.RemoteCall;
import org.web3j.protocol.core.RemoteFunctionCall;
import org.web3j.protocol.core.methods.request.EthFilter;
import org.web3j.protocol.core.methods.response.BaseEventResponse;
import org.web3j.protocol.core.methods.response.Log;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.tuples.generated.Tuple2;
import org.web3j.tuples.generated.Tuple7;
import org.web3j.tx.Contract;
import org.web3j.tx.TransactionManager;
import org.web3j.tx.gas.ContractGasProvider;

/**
 * <p>Auto generated code.
 * <p><strong>Do not modify!</strong>
 * <p>Please use the <a href="https://docs.web3j.io/command_line.html">web3j command line tools</a>,
 * or the org.web3j.codegen.SolidityFunctionWrapperGenerator in the 
 * <a href="https://github.com/hyperledger-web3j/web3j/tree/main/codegen">codegen module</a> to update.
 *
 * <p>Generated with web3j version 4.12.3.
 */
@SuppressWarnings("rawtypes")
public class DocumentCertification extends Contract {
    public static final String BINARY = "0x6080604052348015600f57600080fd5b50610d5f8061001f6000396000f3fe608060405234801561001057600080fd5b50600436106100885760003560e01c806338a7543e1161005b57806338a7543e1461013b5780635a3accdb1461015c5780636f4581dc1461019757806372e69752146101aa57600080fd5b8063070f8f5a1461008d57806309298408146100cb578063116bc55d146101005780632b2805db14610115575b600080fd5b6100b861009b3660046108b8565b805160208183018101805160018252928201919093012091525481565b6040519081526020015b60405180910390f35b6100f06100d93660046108f5565b600090815260208190526040902060020154151590565b60405190151581526020016100c2565b61011361010e36600461090e565b6101ca565b005b6101286101233660046108f5565b61043d565b6040516100c297969594939291906109f6565b61014e610149366004610a50565b610593565b6040516100c2929190610a79565b6100b861016a366004610a9d565b81516020818401810180516002825292820194820194909420919093529091526000908152604090205481565b6101136101a53660046108b8565b61063a565b6101bd6101b83660046108b8565b61071f565b6040516100c29190610ae2565b3360009081526003602052604090206001015460ff166102225760405162461bcd60e51b815260206004820152600e60248201526d139bdd081c9959da5cdd195c995960921b60448201526064015b60405180910390fd5b6000858152602081905260409020600201541561026f5760405162461bcd60e51b815260206004820152600b60248201526a486173682065786973747360a81b6044820152606401610219565b600182111561034357600060028460405161028a9190610b25565b90815260405190819003602001902060006102a6600186610b57565b81526020810191909152604001600020549050806102fd5760405162461bcd60e51b8152602060048201526014602482015273507265762076657273696f6e206d697373696e6760601b6044820152606401610219565b8181146103415760405162461bcd60e51b81526020600482015260126024820152710a0e4caec40d0c2e6d040dad2e6dac2e8c6d60731b6044820152606401610219565b505b6000858152602081905260409020858155600181016103628682610bf9565b50426002820155600381016103778582610bf9565b5060048101839055600581018290556006810180546001600160a01b0319163317905560405186906002906103ad908790610b25565b90815260408051918290036020908101832060008881529152209190915583906001906103db908790610b25565b908152602001604051809103902081905550336001600160a01b0316867f2769d7733cbf1fc5a82ffff03361e1fa115b9d1e51e0431704f1da3ccb7a90bd8686864260405161042d9493929190610cb8565b60405180910390a3505050505050565b6000602081905290815260409020805460018201805491929161045f90610b70565b80601f016020809104026020016040519081016040528092919081815260200182805461048b90610b70565b80156104d85780601f106104ad576101008083540402835291602001916104d8565b820191906000526020600020905b8154815290600101906020018083116104bb57829003601f168201915b5050505050908060020154908060030180546104f390610b70565b80601f016020809104026020016040519081016040528092919081815260200182805461051f90610b70565b801561056c5780601f106105415761010080835404028352916020019161056c565b820191906000526020600020905b81548152906001019060200180831161054f57829003601f168201915b5050505060048301546005840154600690940154929390929091506001600160a01b031687565b6003602052600090815260409020805481906105ae90610b70565b80601f01602080910402602001604051908101604052809291908181526020018280546105da90610b70565b80156106275780601f106105fc57610100808354040283529160200191610627565b820191906000526020600020905b81548152906001019060200180831161060a57829003601f168201915b5050506001909301549192505060ff1682565b3360009081526003602052604090206001015460ff16156106925760405162461bcd60e51b8152602060048201526012602482015271105b1c9958591e481c9959da5cdd195c995960721b6044820152606401610219565b6040805180820182528281526001602080830191909152336000908152600390915291909120815181906106c69082610bf9565b50602091909101516001909101805460ff191691151591909117905560405133907fc0e782e5ce31b3a8ed34a04353667fa795030402831742c8a4b938c2c96ef03390610714908490610ce7565b60405180910390a250565b606060006001836040516107339190610b25565b908152602001604051809103902054905060008167ffffffffffffffff81111561075f5761075f610801565b604051908082528060200260200182016040528015610788578160200160208202803683370190505b50905060015b8281116107f9576002856040516107a59190610b25565b908152604080516020928190038301902060008481529252902054826107cc600184610b57565b815181106107dc576107dc610cfa565b6020908102919091010152806107f181610d10565b91505061078e565b509392505050565b634e487b7160e01b600052604160045260246000fd5b60008067ffffffffffffffff84111561083257610832610801565b50604051601f19601f85018116603f0116810181811067ffffffffffffffff8211171561086157610861610801565b60405283815290508082840185101561087957600080fd5b83836020830137600060208583010152509392505050565b600082601f8301126108a257600080fd5b6108b183833560208501610817565b9392505050565b6000602082840312156108ca57600080fd5b813567ffffffffffffffff8111156108e157600080fd5b6108ed84828501610891565b949350505050565b60006020828403121561090757600080fd5b5035919050565b600080600080600060a0868803121561092657600080fd5b85359450602086013567ffffffffffffffff81111561094457600080fd5b8601601f8101881361095557600080fd5b61096488823560208401610817565b945050604086013567ffffffffffffffff81111561098157600080fd5b61098d88828901610891565b9598949750949560608101359550608001359392505050565b60005b838110156109c15781810151838201526020016109a9565b50506000910152565b600081518084526109e28160208601602086016109a6565b601f01601f19169290920160200192915050565b87815260e060208201526000610a0f60e08301896109ca565b8760408401528281036060840152610a2781886109ca565b6080840196909652505060a08101929092526001600160a01b031660c090910152949350505050565b600060208284031215610a6257600080fd5b81356001600160a01b03811681146108b157600080fd5b604081526000610a8c60408301856109ca565b905082151560208301529392505050565b60008060408385031215610ab057600080fd5b823567ffffffffffffffff811115610ac757600080fd5b610ad385828601610891565b95602094909401359450505050565b602080825282518282018190526000918401906040840190835b81811015610b1a578351835260209384019390920191600101610afc565b509095945050505050565b60008251610b378184602087016109a6565b9190910192915050565b634e487b7160e01b600052601160045260246000fd5b81810381811115610b6a57610b6a610b41565b92915050565b600181811c90821680610b8457607f821691505b602082108103610ba457634e487b7160e01b600052602260045260246000fd5b50919050565b601f821115610bf457806000526020600020601f840160051c81016020851015610bd15750805b601f840160051c820191505b81811015610bf15760008155600101610bdd565b50505b505050565b815167ffffffffffffffff811115610c1357610c13610801565b610c2781610c218454610b70565b84610baa565b6020601f821160018114610c5b5760008315610c435750848201515b600019600385901b1c1916600184901b178455610bf1565b600084815260208120601f198516915b82811015610c8b5787850151825560209485019460019092019101610c6b565b5084821015610ca95786840151600019600387901b60f8161c191681555b50505050600190811b01905550565b608081526000610ccb60808301876109ca565b6020830195909552506040810192909252606090910152919050565b6020815260006108b160208301846109ca565b634e487b7160e01b600052603260045260246000fd5b600060018201610d2257610d22610b41565b506001019056fea264697066735822122050e331b395da47221ff4f94f54c0f6d93b6e0a58db69ebdc698f814b4c7709d764736f6c634300081b0033";

    private static String librariesLinkedBinary;

    public static final String FUNC_CERTIFYDOCUMENT = "certifyDocument";

    public static final String FUNC_DOCUMENTS = "documents";

    public static final String FUNC_GETDOCUMENTHISTORY = "getDocumentHistory";

    public static final String FUNC_ISAUTHENTIC = "isAuthentic";

    public static final String FUNC_ISSUERS = "issuers";

    public static final String FUNC_LATESTVERSION = "latestVersion";

    public static final String FUNC_REGISTERISSUER = "registerIssuer";

    public static final String FUNC_VERSIONHASH = "versionHash";

    public static final Event DOCUMENTCERTIFIED_EVENT = new Event("DocumentCertified", 
            Arrays.<TypeReference<?>>asList(new TypeReference<Bytes32>(true) {}, new TypeReference<Utf8String>() {}, new TypeReference<Uint256>() {}, new TypeReference<Bytes32>() {}, new TypeReference<Address>(true) {}, new TypeReference<Uint256>() {}));
    ;

    public static final Event ISSUERREGISTERED_EVENT = new Event("IssuerRegistered", 
            Arrays.<TypeReference<?>>asList(new TypeReference<Address>(true) {}, new TypeReference<Utf8String>() {}));
    ;

    @Deprecated
    protected DocumentCertification(String contractAddress, Web3j web3j, Credentials credentials,
            BigInteger gasPrice, BigInteger gasLimit) {
        super(BINARY, contractAddress, web3j, credentials, gasPrice, gasLimit);
    }

    protected DocumentCertification(String contractAddress, Web3j web3j, Credentials credentials,
            ContractGasProvider contractGasProvider) {
        super(BINARY, contractAddress, web3j, credentials, contractGasProvider);
    }

    @Deprecated
    protected DocumentCertification(String contractAddress, Web3j web3j,
            TransactionManager transactionManager, BigInteger gasPrice, BigInteger gasLimit) {
        super(BINARY, contractAddress, web3j, transactionManager, gasPrice, gasLimit);
    }

    protected DocumentCertification(String contractAddress, Web3j web3j,
            TransactionManager transactionManager, ContractGasProvider contractGasProvider) {
        super(BINARY, contractAddress, web3j, transactionManager, contractGasProvider);
    }

    public static List<DocumentCertifiedEventResponse> getDocumentCertifiedEvents(
            TransactionReceipt transactionReceipt) {
        List<Contract.EventValuesWithLog> valueList = staticExtractEventParametersWithLog(DOCUMENTCERTIFIED_EVENT, transactionReceipt);
        ArrayList<DocumentCertifiedEventResponse> responses = new ArrayList<DocumentCertifiedEventResponse>(valueList.size());
        for (Contract.EventValuesWithLog eventValues : valueList) {
            DocumentCertifiedEventResponse typedResponse = new DocumentCertifiedEventResponse();
            typedResponse.log = eventValues.getLog();
            typedResponse.docHash = (byte[]) eventValues.getIndexedValues().get(0).getValue();
            typedResponse.issuer = (String) eventValues.getIndexedValues().get(1).getValue();
            typedResponse.documentId = (String) eventValues.getNonIndexedValues().get(0).getValue();
            typedResponse.version = (BigInteger) eventValues.getNonIndexedValues().get(1).getValue();
            typedResponse.previousHash = (byte[]) eventValues.getNonIndexedValues().get(2).getValue();
            typedResponse.timestamp = (BigInteger) eventValues.getNonIndexedValues().get(3).getValue();
            responses.add(typedResponse);
        }
        return responses;
    }

    public static DocumentCertifiedEventResponse getDocumentCertifiedEventFromLog(Log log) {
        Contract.EventValuesWithLog eventValues = staticExtractEventParametersWithLog(DOCUMENTCERTIFIED_EVENT, log);
        DocumentCertifiedEventResponse typedResponse = new DocumentCertifiedEventResponse();
        typedResponse.log = log;
        typedResponse.docHash = (byte[]) eventValues.getIndexedValues().get(0).getValue();
        typedResponse.issuer = (String) eventValues.getIndexedValues().get(1).getValue();
        typedResponse.documentId = (String) eventValues.getNonIndexedValues().get(0).getValue();
        typedResponse.version = (BigInteger) eventValues.getNonIndexedValues().get(1).getValue();
        typedResponse.previousHash = (byte[]) eventValues.getNonIndexedValues().get(2).getValue();
        typedResponse.timestamp = (BigInteger) eventValues.getNonIndexedValues().get(3).getValue();
        return typedResponse;
    }

    public Flowable<DocumentCertifiedEventResponse> documentCertifiedEventFlowable(
            EthFilter filter) {
        return web3j.ethLogFlowable(filter).map(log -> getDocumentCertifiedEventFromLog(log));
    }

    public Flowable<DocumentCertifiedEventResponse> documentCertifiedEventFlowable(
            DefaultBlockParameter startBlock, DefaultBlockParameter endBlock) {
        EthFilter filter = new EthFilter(startBlock, endBlock, getContractAddress());
        filter.addSingleTopic(EventEncoder.encode(DOCUMENTCERTIFIED_EVENT));
        return documentCertifiedEventFlowable(filter);
    }

    public static List<IssuerRegisteredEventResponse> getIssuerRegisteredEvents(
            TransactionReceipt transactionReceipt) {
        List<Contract.EventValuesWithLog> valueList = staticExtractEventParametersWithLog(ISSUERREGISTERED_EVENT, transactionReceipt);
        ArrayList<IssuerRegisteredEventResponse> responses = new ArrayList<IssuerRegisteredEventResponse>(valueList.size());
        for (Contract.EventValuesWithLog eventValues : valueList) {
            IssuerRegisteredEventResponse typedResponse = new IssuerRegisteredEventResponse();
            typedResponse.log = eventValues.getLog();
            typedResponse.issuer = (String) eventValues.getIndexedValues().get(0).getValue();
            typedResponse.name = (String) eventValues.getNonIndexedValues().get(0).getValue();
            responses.add(typedResponse);
        }
        return responses;
    }

    public static IssuerRegisteredEventResponse getIssuerRegisteredEventFromLog(Log log) {
        Contract.EventValuesWithLog eventValues = staticExtractEventParametersWithLog(ISSUERREGISTERED_EVENT, log);
        IssuerRegisteredEventResponse typedResponse = new IssuerRegisteredEventResponse();
        typedResponse.log = log;
        typedResponse.issuer = (String) eventValues.getIndexedValues().get(0).getValue();
        typedResponse.name = (String) eventValues.getNonIndexedValues().get(0).getValue();
        return typedResponse;
    }

    public Flowable<IssuerRegisteredEventResponse> issuerRegisteredEventFlowable(EthFilter filter) {
        return web3j.ethLogFlowable(filter).map(log -> getIssuerRegisteredEventFromLog(log));
    }

    public Flowable<IssuerRegisteredEventResponse> issuerRegisteredEventFlowable(
            DefaultBlockParameter startBlock, DefaultBlockParameter endBlock) {
        EthFilter filter = new EthFilter(startBlock, endBlock, getContractAddress());
        filter.addSingleTopic(EventEncoder.encode(ISSUERREGISTERED_EVENT));
        return issuerRegisteredEventFlowable(filter);
    }

    public RemoteFunctionCall<TransactionReceipt> certifyDocument(byte[] _docHash,
            byte[] _signature, String _documentId, BigInteger _version, byte[] _previousHash) {
        final Function function = new Function(
                FUNC_CERTIFYDOCUMENT, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.generated.Bytes32(_docHash), 
                new org.web3j.abi.datatypes.DynamicBytes(_signature), 
                new org.web3j.abi.datatypes.Utf8String(_documentId), 
                new org.web3j.abi.datatypes.generated.Uint256(_version), 
                new org.web3j.abi.datatypes.generated.Bytes32(_previousHash)), 
                Collections.<TypeReference<?>>emptyList());
        return executeRemoteCallTransaction(function);
    }

    public RemoteFunctionCall<Tuple7<byte[], byte[], BigInteger, String, BigInteger, byte[], String>> documents(
            byte[] param0) {
        final Function function = new Function(FUNC_DOCUMENTS, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.generated.Bytes32(param0)), 
                Arrays.<TypeReference<?>>asList(new TypeReference<Bytes32>() {}, new TypeReference<DynamicBytes>() {}, new TypeReference<Uint256>() {}, new TypeReference<Utf8String>() {}, new TypeReference<Uint256>() {}, new TypeReference<Bytes32>() {}, new TypeReference<Address>() {}));
        return new RemoteFunctionCall<Tuple7<byte[], byte[], BigInteger, String, BigInteger, byte[], String>>(function,
                new Callable<Tuple7<byte[], byte[], BigInteger, String, BigInteger, byte[], String>>() {
                    @Override
                    public Tuple7<byte[], byte[], BigInteger, String, BigInteger, byte[], String> call(
                            ) throws Exception {
                        List<Type> results = executeCallMultipleValueReturn(function);
                        return new Tuple7<byte[], byte[], BigInteger, String, BigInteger, byte[], String>(
                                (byte[]) results.get(0).getValue(), 
                                (byte[]) results.get(1).getValue(), 
                                (BigInteger) results.get(2).getValue(), 
                                (String) results.get(3).getValue(), 
                                (BigInteger) results.get(4).getValue(), 
                                (byte[]) results.get(5).getValue(), 
                                (String) results.get(6).getValue());
                    }
                });
    }

    public RemoteFunctionCall<List> getDocumentHistory(String _documentId) {
        final Function function = new Function(FUNC_GETDOCUMENTHISTORY, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.Utf8String(_documentId)), 
                Arrays.<TypeReference<?>>asList(new TypeReference<DynamicArray<Bytes32>>() {}));
        return new RemoteFunctionCall<List>(function,
                new Callable<List>() {
                    @Override
                    @SuppressWarnings("unchecked")
                    public List call() throws Exception {
                        List<Type> result = (List<Type>) executeCallSingleValueReturn(function, List.class);
                        return convertToNative(result);
                    }
                });
    }

    public RemoteFunctionCall<Boolean> isAuthentic(byte[] _docHash) {
        final Function function = new Function(FUNC_ISAUTHENTIC, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.generated.Bytes32(_docHash)), 
                Arrays.<TypeReference<?>>asList(new TypeReference<Bool>() {}));
        return executeRemoteCallSingleValueReturn(function, Boolean.class);
    }

    public RemoteFunctionCall<Tuple2<String, Boolean>> issuers(String param0) {
        final Function function = new Function(FUNC_ISSUERS, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.Address(160, param0)), 
                Arrays.<TypeReference<?>>asList(new TypeReference<Utf8String>() {}, new TypeReference<Bool>() {}));
        return new RemoteFunctionCall<Tuple2<String, Boolean>>(function,
                new Callable<Tuple2<String, Boolean>>() {
                    @Override
                    public Tuple2<String, Boolean> call() throws Exception {
                        List<Type> results = executeCallMultipleValueReturn(function);
                        return new Tuple2<String, Boolean>(
                                (String) results.get(0).getValue(), 
                                (Boolean) results.get(1).getValue());
                    }
                });
    }

    public RemoteFunctionCall<BigInteger> latestVersion(String param0) {
        final Function function = new Function(FUNC_LATESTVERSION, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.Utf8String(param0)), 
                Arrays.<TypeReference<?>>asList(new TypeReference<Uint256>() {}));
        return executeRemoteCallSingleValueReturn(function, BigInteger.class);
    }

    public RemoteFunctionCall<TransactionReceipt> registerIssuer(String _name) {
        final Function function = new Function(
                FUNC_REGISTERISSUER, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.Utf8String(_name)), 
                Collections.<TypeReference<?>>emptyList());
        return executeRemoteCallTransaction(function);
    }

    public RemoteFunctionCall<byte[]> versionHash(String param0, BigInteger param1) {
        final Function function = new Function(FUNC_VERSIONHASH, 
                Arrays.<Type>asList(new org.web3j.abi.datatypes.Utf8String(param0), 
                new org.web3j.abi.datatypes.generated.Uint256(param1)), 
                Arrays.<TypeReference<?>>asList(new TypeReference<Bytes32>() {}));
        return executeRemoteCallSingleValueReturn(function, byte[].class);
    }

    @Deprecated
    public static DocumentCertification load(String contractAddress, Web3j web3j,
            Credentials credentials, BigInteger gasPrice, BigInteger gasLimit) {
        return new DocumentCertification(contractAddress, web3j, credentials, gasPrice, gasLimit);
    }

    @Deprecated
    public static DocumentCertification load(String contractAddress, Web3j web3j,
            TransactionManager transactionManager, BigInteger gasPrice, BigInteger gasLimit) {
        return new DocumentCertification(contractAddress, web3j, transactionManager, gasPrice, gasLimit);
    }

    public static DocumentCertification load(String contractAddress, Web3j web3j,
            Credentials credentials, ContractGasProvider contractGasProvider) {
        return new DocumentCertification(contractAddress, web3j, credentials, contractGasProvider);
    }

    public static DocumentCertification load(String contractAddress, Web3j web3j,
            TransactionManager transactionManager, ContractGasProvider contractGasProvider) {
        return new DocumentCertification(contractAddress, web3j, transactionManager, contractGasProvider);
    }

    public static RemoteCall<DocumentCertification> deploy(Web3j web3j, Credentials credentials,
            ContractGasProvider contractGasProvider) {
        return deployRemoteCall(DocumentCertification.class, web3j, credentials, contractGasProvider, getDeploymentBinary(), "");
    }

    @Deprecated
    public static RemoteCall<DocumentCertification> deploy(Web3j web3j, Credentials credentials,
            BigInteger gasPrice, BigInteger gasLimit) {
        return deployRemoteCall(DocumentCertification.class, web3j, credentials, gasPrice, gasLimit, getDeploymentBinary(), "");
    }

    public static RemoteCall<DocumentCertification> deploy(Web3j web3j,
            TransactionManager transactionManager, ContractGasProvider contractGasProvider) {
        return deployRemoteCall(DocumentCertification.class, web3j, transactionManager, contractGasProvider, getDeploymentBinary(), "");
    }

    @Deprecated
    public static RemoteCall<DocumentCertification> deploy(Web3j web3j,
            TransactionManager transactionManager, BigInteger gasPrice, BigInteger gasLimit) {
        return deployRemoteCall(DocumentCertification.class, web3j, transactionManager, gasPrice, gasLimit, getDeploymentBinary(), "");
    }

    public static void linkLibraries(List<Contract.LinkReference> references) {
        librariesLinkedBinary = linkBinaryWithReferences(BINARY, references);
    }

    private static String getDeploymentBinary() {
        if (librariesLinkedBinary != null) {
            return librariesLinkedBinary;
        } else {
            return BINARY;
        }
    }

    public static class DocumentCertifiedEventResponse extends BaseEventResponse {
        public byte[] docHash;

        public String issuer;

        public String documentId;

        public BigInteger version;

        public byte[] previousHash;

        public BigInteger timestamp;
    }

    public static class IssuerRegisteredEventResponse extends BaseEventResponse {
        public String issuer;

        public String name;
    }
}
