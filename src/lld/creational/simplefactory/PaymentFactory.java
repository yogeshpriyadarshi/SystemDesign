package lld.creational.simplefactory;

public class PaymentFactory {

    public static Payment createPayment(String type){
        return switch(type){
            case "UPI" -> new UpiPayment();
            case "Card" -> new CardPayment();
            case "NetBanking" -> new NetBankingPayment();
            default -> throw  new IllegalArgumentException("Invalid type");
        };
    }
    
}
