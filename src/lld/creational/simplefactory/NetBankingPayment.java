package lld.creational.simplefactory;

public class NetBankingPayment implements  Payment {
    @Override
    public void pay(double amount){
        System.out.println("payment done via netbanking "+amount);
    }
}
