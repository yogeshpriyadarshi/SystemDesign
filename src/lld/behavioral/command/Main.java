package lld.behavioral.command;

interface Command  {
    void execute();
    void undo();
}
class Light  {
    boolean on;
}
record SwitchOn(Light light) implements Command  {
    public void execute() {
        light.on=true;
    }
    public void undo() {
        light.on=false;
    }
}
public class Main  {
    public static void main(String[] a) {
        Light l=new Light();
        Command c=new SwitchOn(l);
        c.execute();
        System.out.println(l.on);
        c.undo();
        System.out.println(l.on);
    }
}
