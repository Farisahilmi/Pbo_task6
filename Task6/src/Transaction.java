public class Transaction {

    private String transactionId;
    private Payment payment;
    private TransactionStatus status;

    public Transaction(String transactionId, Payment payment, TransactionStatus status) {
        this.transactionId = transactionId;
        this.payment = payment;
        this.status = status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public TransactionStatus getStatus() {
        return status;
    }
}