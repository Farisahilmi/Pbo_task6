public class EWalletPayment extends Payment {

    private String walletId;

    public EWalletPayment(double amount, String walletId) {
        super(amount);
        this.walletId = walletId;
    }

    @Override
    public boolean processPayment() {
        return true;
    }
}