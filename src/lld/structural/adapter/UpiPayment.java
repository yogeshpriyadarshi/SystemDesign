package lld.structural.adapter;

public class UpiPayment implements PaymentProcessor {
    @Override
    public void pay(double amount){
        System.out.println("System pay "+ amount);
    }
    
}
