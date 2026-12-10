package lld.creational.singleton.synchronizedlazy;

class Synchronised{
    private static Synchronised instance;
    private Synchronised(){
        System.out.println("Synchronised lazy singleton is created.");
    }
    public static synchronized Synchronised getInstance(){
        if(instance==null){
            instance = new Synchronised();
        }
        return instance;
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Synchronised Singleton via Lazy");
        Synchronised s1 = Synchronised.getInstance();
        Synchronised s2 = Synchronised.getInstance();
        System.out.println(s1==s2);
    }
    
    
}
