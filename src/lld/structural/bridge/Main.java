package lld.structural.bridge;

interface Channel  {
    void send(String s);
}
class Email implements Channel  {
    public void send(String s) {
        System.out.println("Email: "+s);
    }
}
abstract class Notification  {
    final Channel channel;
    Notification(Channel c) {
        channel=c;
    }
    abstract void send();
}
class Alert extends Notification  {
    Alert(Channel c) {
        super(c);
    }
    void send() {
        channel.send("Alert");
    }
}
public class Main  {
    public static void main(String[] a) {
        new Alert(new Email()).send();
    }
}
