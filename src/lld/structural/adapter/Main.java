package lld.structural.adapter;

interface PaymentProcessor{
    void pay(double amount);
}

class UpiPayment implements PaymentProcessor{
    @Override
    public void pay(double amount){
        System.out.println("System is pay amount"+amount);
    }
}


public class Main  {
    public static void main(String[] a) {

        UpiPayment payment = new UpiPayment();
        payment.pay(500);
        
    }
}
