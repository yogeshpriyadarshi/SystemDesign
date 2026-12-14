package lld.structural.adapter;

public class ExternalPaymentGateway {
    public void MakePayment(double amount){
        System.out.println("payment is done via third party "+ amount);
    }
    
}
