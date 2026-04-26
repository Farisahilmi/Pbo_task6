public class Main {
    public static void main(String[] args) {

        POS pos = new POS();

        Payment p1 = new CashPayment(100);
        Payment p2 = new EWalletPayment(200, "OVO123");
        Payment p3 = new BankTransferPayment(300, "123456789");

        Notification n1 = new EmailNotification();
        Notification n2 = new SMSNotification();
        Notification n3 = new PushNotification();

        pos.checkout("TXN1", p1, n1);
        pos.checkout("TXN2", p2, n2);
        pos.checkout("TXN3", p3, n3);

        pos.showHistory();
    }
}