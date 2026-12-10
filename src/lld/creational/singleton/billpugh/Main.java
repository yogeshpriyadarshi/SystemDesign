package lld.creational.singleton.billpugh;

class BillPugh{
    private BillPugh(){
        System.out.println();
    }
    private static class Holder{
        private static final BillPugh instance = new BillPugh();
    }
    public static BillPugh getInstance(){
        return Holder.instance;
    }
} 

public class Main {
    public static void main(String[] args) {
        System.out.println("bill pugh is class based singleton implemented.");
        BillPugh b1 = BillPugh.getInstance();
        BillPugh b2 = BillPugh.getInstance();
        System.out.print(b1==b2);
    }
    
}
