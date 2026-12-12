package lld.creational.factorymethod;

public class UpiPayment implements Payment {
    @Override
    public void pay(double  amount){
        System.out.println("payment done by "+amount);
    }  
}
