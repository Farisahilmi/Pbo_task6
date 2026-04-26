import java.util.ArrayList;

public class POS {

    private ArrayList<Transaction> history = new ArrayList<>();

    public void checkout(String id, Payment payment, Notification notification) {

        try {
            boolean success = payment.processPayment();

            TransactionStatus status =
                    success ? TransactionStatus.SUCCESS : TransactionStatus.FAILED;

            Transaction t = new Transaction(id, payment, status);
            history.add(t);

            notification.send("Transaction " + id + " is " + status);

        } catch (Exception e) {
            System.out.println("Payment error: " + e.getMessage());
        }
    }

    public void showHistory() {
        for (Transaction t : history) {
            System.out.println("ID: " + t.getTransactionId() + " | Status: " + t.getStatus());
        }
    }
}