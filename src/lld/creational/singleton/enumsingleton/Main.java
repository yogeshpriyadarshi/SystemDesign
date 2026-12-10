package lld.creational.singleton.enumsingleton;

enum Singleton{
    INSTANCE;
    public void show(){
        System.out.println("Enum singleton.");
    }
}


public class Main {
    public static void main(String[] args) {
        System.out.println("Enum Singleton");
        Singleton s1 = Singleton.INSTANCE;
        Singleton s2 = Singleton.INSTANCE;
        System.out.println(s1==s2);
    }
    
}
