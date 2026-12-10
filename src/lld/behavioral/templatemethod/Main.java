package lld.behavioral.templatemethod;

abstract class Report  {
    final void generate() {
        fetch();
        format();
        System.out.println("Exported");
    }
    abstract void fetch();
    abstract void format();
}
class FeeReport extends Report  {
    void fetch() {
        System.out.println("Fetch fees");
    }
    void format() {
        System.out.println("Format rows");
    }
}
public class Main  {
    public static void main(String[] a) {
        new FeeReport().generate();
    }
}
