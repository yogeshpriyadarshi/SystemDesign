package lld.projects.librarymanagement;

class Library  {
    private final java.util.Set<String> available=new java.util.HashSet<>(),borrowed=new java.util.HashSet<>();
    void add(String id) {
        if(!borrowed.contains(id))available.add(id);
    }
    boolean borrow(String id) {
        return available.remove(id)&&borrowed.add(id);
    }
    boolean giveBack(String id) {
        return borrowed.remove(id)&&available.add(id);
    }
}
public class Main  {
    public static void main(String[] a) {
        Library l=new Library();
        l.add("B1");
        System.out.println(l.borrow("B1"));
        System.out.println(l.giveBack("B1"));
    }
}
