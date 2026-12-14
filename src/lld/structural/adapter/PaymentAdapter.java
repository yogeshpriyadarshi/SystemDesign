package lld.structural.adapter;

public class PaymentAdapter implements PaymentProcessor {

    private final ExternalPaymentGateway gateway;

    

    public PaymentAdapter(ExternalPaymentGateway gateway) {
        this.gateway = gateway;
    }

    @Override
    public void pay(double amount){
        gateway.MakePayment(amount);

    }
    
    
}
