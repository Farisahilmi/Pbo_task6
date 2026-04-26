public class BankTransferPayment extends Payment {

    private String accountNumber;

    public BankTransferPayment(double amount, String accountNumber) {
        super(amount);
        this.accountNumber = accountNumber;
    }

    @Override
    public boolean processPayment() {
        return true;
    }
}