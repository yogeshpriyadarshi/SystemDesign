package lld.behavioral.memento;

record Snapshot(String text) {
}
class Editor  {
    String text="";
    Snapshot save() {
        return new Snapshot(text);
    }
    void restore(Snapshot s) {
        text=s.text();
    }
}
public class Main  {
    public static void main(String[] a) {
        Editor e=new Editor();
        e.text="First";
        Snapshot s=e.save();
        e.text="Second";
        e.restore(s);
        System.out.println(e.text);
    }
}
