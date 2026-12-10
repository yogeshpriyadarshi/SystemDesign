package lld.projects.vendingmachine;

class Machine  {
    private int stock=2,credit;
    void insert(int amount) {
        if(amount<=0)throw new IllegalArgumentException();
        credit+=amount;
    }
    int buy() {
        if(stock==0||credit<20)throw new IllegalStateException();
        stock--;
        int change=credit-20;
        credit=0;
        return change;
    }
}
public class Main  {
    public static void main(String[] a) {
        Machine m=new Machine();
        m.insert(30);
        System.out.println(m.buy());
    }
}
