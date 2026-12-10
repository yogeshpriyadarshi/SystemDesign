package lld.creational.singleton.eager;

class Eager{
    private final static Eager instance = new Eager();
    private Eager(){
        System.out.println("Created Singleton Object by using Eager Singleton");
    }
    public static Eager getInstance(){
        return instance;
    }
}

public class Main {
    public static void main(String[] a){
        System.out.println("Eager initialisation of Singleton");
        Eager e1 = Eager.getInstance();
        Eager e2 = Eager.getInstance();
        System.out.println(e1==e2);
    }
    
}
