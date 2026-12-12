package lld.creational.simplefactory;

public class UpiPayment implements Payment {
    @Override
    public void pay(double amount){
        System.out.println("payment is done on time via UPI "+amount);
    }
}
