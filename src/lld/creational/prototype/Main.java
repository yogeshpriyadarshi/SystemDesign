package lld.creational.prototype;

record Document(String title, java.util.List<String> pages) {
    Document copy() {
        return new Document(title,new java.util.ArrayList<>(pages));
    }
}
public class Main  {
    public static void main(String[] a) {
        Document d=new Document("Report",new java.util.ArrayList<>());
        Document c=d.copy();
        c.pages().add("Page");
        System.out.println(d.pages().size()+" "+c.pages().size());
    }
}
