package lld.structural.facade;

class Gateway  {
    void charge() {
        System.out.println("Charged");
    }
}
class Receipt  {
    void generate() {
        System.out.println("Receipt");
    }
}
class FeeFacade  {
    private final Gateway g=new Gateway();
    private final Receipt r=new Receipt();
    void pay() {
        g.charge();
        r.generate();
    }
}
public class Main  {
    public static void main(String[] a) {
        new FeeFacade().pay();
    }
}
