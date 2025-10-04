package airportbenefits.entity;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Outlet {
    private final String id;
    private final String airportCode;
    private final String terminalId;
    private final OutletType outletType;
    Map<String, Transaction> transactionMap;

    public Outlet(String id, String airportCode, String terminalId, OutletType outleyType) {
        this.id = id;
        this.airportCode = airportCode;
        this.terminalId = terminalId;
        this.outletType = outleyType;
        transactionMap = new ConcurrentHashMap<>();
    }

    public void addTransactionToOutlet(Transaction transaction) {
        transactionMap.put(transaction.getTransactionId(), transaction);
    }

    public String getId() {
        return id;
    }

    public String getAirportCode() {
        return airportCode;
    }

    public String getTerminalId() {
        return terminalId;
    }

    public OutletType getOutletType() {
        return outletType;
    }

    public Map<String, Transaction> getTransactionMap() {
        return transactionMap;
    }

    public void setTransactionMap(Map<String, Transaction> transactionMap) {
        this.transactionMap = transactionMap;
    }

    @Override
    public String toString() {
        return "Outlet{" +
                "id='" + id + '\'' +
                ", airportCode='" + airportCode + '\'' +
                ", terminalId='" + terminalId + '\'' +
                ", outletType=" + outletType +
                '}';
    }
}
