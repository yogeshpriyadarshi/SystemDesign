package lld.creational.factorymethod;

public class UpiPaymentCreator extends PaymentCreator {

    @Override
    protected Payment createPayment(){
        return new UpiPayment();
    }
    
}
