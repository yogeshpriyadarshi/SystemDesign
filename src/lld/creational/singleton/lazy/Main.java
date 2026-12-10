package lld.creational.singleton.lazy;

class Lazy{
    private static Lazy instance;
    private Lazy(){
        System.out.println("Lazy initialisation Singleton is created.");
    }
    public static Lazy getInstance(){
        if(instance==null){
            instance = new Lazy();
        }
        return instance;
    }
}
public class Main {
    public static void main(String[] a){
        System.out.println("Lazy initialisation");
        Lazy l1 = Lazy.getInstance();
        Lazy l2 = Lazy.getInstance();
        System.out.println(l1==l2);
    }
    
}
