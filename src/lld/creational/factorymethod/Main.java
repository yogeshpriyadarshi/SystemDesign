package lld.creational.factorymethod;

public class Main  {
    public static void main(String[] a){
        PaymentCreator creator = new UpiPaymentCreator();
        creator.processPayment(300);
    }
}
