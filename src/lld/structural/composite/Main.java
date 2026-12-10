package lld.structural.composite;

interface Item  {
    int size();
}
record File(int size) implements Item  {
}
class Folder implements Item  {
    java.util.List<Item> children=new java.util.ArrayList<>();
    public int size() {
        return children.stream().mapToInt(Item::size).sum();
    }
}
public class Main  {
    public static void main(String[] a) {
        Folder f=new Folder();
        f.children.add(new File(10));
        f.children.add(new File(20));
        System.out.println(f.size());
    }
}
