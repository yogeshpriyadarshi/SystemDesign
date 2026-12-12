package lld.creational.simplefactory;

public class CardPayment implements Payment {
    @Override
    public void pay(double amount){
        System.out.println("Done payment via Card. "+amount);
    }
    
}
