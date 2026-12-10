package lld.behavioral.visitor;

interface Item  {
    void accept(Visitor v);
}
interface Visitor  {
    void visit(Book b);
    void visit(Fee f);
}
record Book(int price) implements Item  {
    public void accept(Visitor v) {
        v.visit(this);
    }
}
record Fee(int amount) implements Item  {
    public void accept(Visitor v) {
        v.visit(this);
    }
}
class Total implements Visitor  {
    int sum;
    public void visit(Book b) {
        sum+=b.price();
    }
    public void visit(Fee f) {
        sum+=f.amount();
    }
}
public class Main  {
    public static void main(String[] a) {
        Total t=new Total();
        new Book(50).accept(t);
        new Fee(100).accept(t);
        System.out.println(t.sum);
    }
}
