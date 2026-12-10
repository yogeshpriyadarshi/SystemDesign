package lld.creational.factorymethod;

interface Payment  {
    void pay();
}
class Upi implements Payment  {
    public void pay() {
        System.out.println("UPI");
    }
}
abstract class Creator  {
    abstract Payment create();
    void process() {
        create().pay();
    }
}
class UpiCreator extends Creator  {
    Payment create() {
        return new Upi();
    }
}
public class Main  {
    public static void main(String[] a) {
        new UpiCreator().process();
    }
}
