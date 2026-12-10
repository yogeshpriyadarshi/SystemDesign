package lld.behavioral.observer;

interface Listener  {
    void update(String event);
}
class Payment  {
    private final java.util.List<Listener> listeners=new java.util.ArrayList<>();
    void subscribe(Listener l) {
        listeners.add(l);
    }
    void pay() {
        listeners.forEach(l->l.update("Paid"));
    }
}
public class Main  {
    public static void main(String[] a) {
        Payment p=new Payment();
        p.subscribe(System.out::println);
        p.pay();
    }
}
