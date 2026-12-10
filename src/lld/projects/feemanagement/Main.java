package lld.projects.feemanagement;

class Account  {
    private final long assigned;
    private long paid;
    Account(long a) {
        if(a<0)throw new IllegalArgumentException();
        assigned=a;
    }
    long balance() {
        return assigned-paid;
    }
    void pay(long amount) {
        if(amount<=0||amount>balance())throw new IllegalArgumentException();
        paid+=amount;
    }
}
public class Main  {
    public static void main(String[] a) {
        Account x=new Account(10000);
        x.pay(4000);
        System.out.println(x.balance());
    }
}
