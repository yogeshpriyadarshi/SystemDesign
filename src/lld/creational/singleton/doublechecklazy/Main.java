package lld.creational.singleton.doublechecklazy;

class DoubleCheckLazy{
    private static volatile DoubleCheckLazy instance;
    private DoubleCheckLazy(){
        System.out.println("Double check Singleton created.");
    }
    public static DoubleCheckLazy getInstance(){
        if(instance==null){
            synchronized (DoubleCheckLazy.class) {
                if(instance==null){
                    instance = new DoubleCheckLazy();
                } 
            }
        }
        return instance;
    }
}


public class Main {
    public static void main(String[] args) {
        System.out.println("Double check lazy singleton");
        DoubleCheckLazy d1 = DoubleCheckLazy.getInstance();
        DoubleCheckLazy d2 = DoubleCheckLazy.getInstance();
        System.out.println(d1==d2);
    }
    
}
