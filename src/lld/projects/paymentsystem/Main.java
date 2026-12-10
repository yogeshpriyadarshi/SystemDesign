package lld.projects.paymentsystem;

interface Gateway  {
    String charge(long paise);
}
class DemoGateway implements Gateway  {
    public String charge(long paise) {
        return java.util.UUID.randomUUID().toString();
    }
}
record Receipt(String id,long paise) {
}
record PaymentService(Gateway gateway) {
    Receipt pay(long paise) {
        if(paise<=0)throw new IllegalArgumentException();
        return new Receipt(gateway.charge(paise),paise);
    }
}
public class Main  {
    public static void main(String[] a) {
        System.out.println(new PaymentService(new DemoGateway()).pay(10000));
    }
}
