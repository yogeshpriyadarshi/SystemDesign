package lld.structural.adapter;

interface Payment  {
    void pay(int amount);
}
class LegacyGateway  {
    void charge(int paise) {
        System.out.println(paise);
    }
}
record Adapter(LegacyGateway gateway) implements Payment  {
    public void pay(int amount) {
        gateway.charge(Math.multiplyExact(amount,100));
    }
}
public class Main  {
    public static void main(String[] a) {
        Payment p=new Adapter(new LegacyGateway());
        p.pay(100);
    }
}
