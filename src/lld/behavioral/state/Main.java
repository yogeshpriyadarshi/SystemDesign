package lld.behavioral.state;

interface State  {
    void next(Payment p);
}
class Pending implements State  {
    public void next(Payment p) {
        p.state=new Paid();
    }
}
class Paid implements State  {
    public void next(Payment p) {
        System.out.println("Already paid");
    }
}
class Payment  {
    State state=new Pending();
    void advance() {
        state.next(this);
    }
}
public class Main  {
    public static void main(String[] a) {
        Payment p=new Payment();
        p.advance();
        p.advance();
    }
}
