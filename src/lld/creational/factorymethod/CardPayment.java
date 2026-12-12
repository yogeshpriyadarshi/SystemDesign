package lld.creational.factorymethod;

public class CardPayment implements Payment {
    @Override
    public void pay(double amount){
        System.out.println("Payment is done "+amount);
    }
    
}
