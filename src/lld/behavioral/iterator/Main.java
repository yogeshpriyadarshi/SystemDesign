package lld.behavioral.iterator;

class Course implements Iterable<String>  {
    private final java.util.List<String> chapters=java.util.List.of("Java","Spring");
    public java.util.Iterator<String> iterator() {
        return chapters.iterator();
    }
}
public class Main  {
    public static void main(String[] a) {
        for(String s:new Course())System.out.println(s);
    }
}
