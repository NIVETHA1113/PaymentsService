public class RefundService {

    public void processRefund(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid refund amount");
        } else {
            System.out.println("Refund processed successfully: " + amount);
        }
    }
}