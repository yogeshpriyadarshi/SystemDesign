package lld.creational.factorymethod;

public abstract class PaymentCreator {
    // Factory Methods
    protected abstract Payment createPayment();

    // Logic Methods for Payment.
    public void processPayment(double amount){
        if(!Double.isFinite(amount) || amount<0){
            throw new IllegalArgumentException("Amount must be finite and positive");
        }

        System.out.println("Payment verification ");

        Payment payment = createPayment();
        payment.pay(amount);

        System.out.println("Payment Done");
    }
    
}
