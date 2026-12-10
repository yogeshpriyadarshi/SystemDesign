package lld.creational.abstractfactory;

interface Button  {
    void render();
}
interface Checkbox  {
    void render();
}
interface GUIFactory  {
    Button button();
    Checkbox checkbox();
}
class Windows implements GUIFactory  {
    public Button button() {
        return ()->System.out.println("Windows button");
    }
    public Checkbox checkbox() {
        return ()->System.out.println("Windows checkbox");
    }
}
class Mac implements GUIFactory  {
    public Button button() {
        return ()->System.out.println("Mac button");
    }
    public Checkbox checkbox() {
        return ()->System.out.println("Mac checkbox");
    }
}
public class Main  {
    public static void main(String[] a) {
        GUIFactory f=new Mac();
        f.button().render();
        f.checkbox().render();
    }
}
