package lld.creational.simplefactory;

public class Main {
    public static void main(String[] args) {
        Payment p1 = PaymentFactory.createPayment("UPI");
        p1.pay(300);
        Payment p2 = PaymentFactory.createPayment("Card");
        p2.pay(500);
    }
}
