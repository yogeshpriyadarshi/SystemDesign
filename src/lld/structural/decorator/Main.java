package lld.structural.decorator;

interface Notifier  {
    void send(String s);
}
class Email implements Notifier  {
    public void send(String s) {
        System.out.println("Email: "+s);
    }
}
record Sms(Notifier wrapped) implements Notifier  {
    public void send(String s) {
        wrapped.send(s);
        System.out.println("SMS: "+s);
    }
}
public class Main  {
    public static void main(String[] a) {
        new Sms(new Email()).send("Paid");
    }
}
