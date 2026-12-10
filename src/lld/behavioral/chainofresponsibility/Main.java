package lld.behavioral.chainofresponsibility;

class Approver  {
    final int limit;
    final Approver next;
    Approver(int l,Approver n) {
        limit=l;
        next=n;
    }
    void approve(int amount) {
        if(amount<=limit)System.out.println("Approved by "+limit);
        else if(next!=null)next.approve(amount);
        else System.out.println("Rejected");
    }
}
public class Main  {
    public static void main(String[] a) {
        new Approver(100,new Approver(1000,null)).approve(500);
    }
}
