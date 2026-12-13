package lld.creational.builder;

public class Main  {
    public static void main(String[] a) {
        Student s1 = new Student.Builder(101,"Yogesh").build();
        System.out.println(s1);
        
    }
}
