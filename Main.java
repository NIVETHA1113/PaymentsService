public class Main {
    public static void main(String[] args) {

        PaymentService payment = new PaymentService();
        payment.processPayment(5000);

        RefundService refund = new RefundService();
        refund.processRefund(1000);
        refund.processRefund(-500);
        refund.processRefund(0);
    }
}