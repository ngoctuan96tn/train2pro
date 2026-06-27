public class Main {
    public static void main(String[] args) {

        PaymentContext paypal = new PaymentContext(new PaypalStrategy());
        paypal.execute();

        // VNPay
        PaymentContext vnpay = new PaymentContext(new VNPayStrategy());
        vnpay.execute();
    }
}