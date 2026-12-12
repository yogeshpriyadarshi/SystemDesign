package lld.creational.factorymethod;

public class NetBankingPayment implements Payment {
    @Override
    public void pay(double  amount){
        System.out.println(" net banking payment "+amount);
    }
}
