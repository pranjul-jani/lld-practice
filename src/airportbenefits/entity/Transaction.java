package airportbenefits.entity;

public class Transaction {

    private final String transactionId;
    private final BoardingPass boardingPass;
    private final String userId;
    private final String outletId;
    private final long createdAt;

    public Transaction(String transactionId, BoardingPass boardingPass, String userId, String outletId, long createdAt) {
        this.transactionId = transactionId;
        this.boardingPass = boardingPass;
        this.userId = userId;
        this.outletId = outletId;
        this.createdAt = createdAt;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public BoardingPass getBoardingPass() {
        return boardingPass;
    }

    public String getUserId() {
        return userId;
    }

    public String getOutletId() {
        return outletId;
    }
}