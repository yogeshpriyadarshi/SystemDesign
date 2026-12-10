package lld.creational.singleton;

// Eager initialization
// It is simple, thread-safe and does not require explicit synchronization. 
// However, the instance is created during class initialization 
// even if the application never subsequently calls getInstance().
class EagerSingleton{
    private static final EagerSingleton instance = new EagerSingleton();

    private EagerSingleton(){
        System.out.println("Eager initialization");
    }
    public static EagerSingleton getInstance(){
        return instance;
    }
}

// Lazy Initialisation Singleton

class LazyInitialisation{
    private static LazyInitialisation instance;
    private LazyInitialisation(){
        System.out.println("Lazy Intitialisation");
    }
    // it is not thread safe
    public static  LazyInitialisation getInstance(){
        if(instance==null){
            instance = new LazyInitialisation();
        }
        return instance;
    }
}

class SynchronisedLazyInitialisation{
    private static SynchronisedLazyInitialisation instance;
    private SynchronisedLazyInitialisation(){
        System.out.println("Synchronised created.");
    }

    public static synchronized SynchronisedLazyInitialisation getInstance(){
        if(instance==null){
            instance = new SynchronisedLazyInitialisation();
        }
        return instance;
    }
}

class DoubleChecked{
    private static  volatile  DoubleChecked instance;

    private DoubleChecked(){
        System.out.println("instance created");
    }

    public static DoubleChecked getInstance(){
        if(instance==null){
            synchronized (DoubleChecked.class) {
                if(instance==null){
                    instance = new DoubleChecked();
                }
            }
        }
        return instance;
    }

}




enum Config  {
    INSTANCE;
    String url() {
        return "localhost";
    }
}
public class Main  {
    public static void main(String[] a) {
       // System.out.println(Config.INSTANCE.url());

        EagerSingleton es1 = EagerSingleton.getInstance();
        EagerSingleton es2 = EagerSingleton.getInstance();

        System.out.println(es1==es2);
    }
}
