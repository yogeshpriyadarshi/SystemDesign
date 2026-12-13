package lld.creational.abstractfactory;

import lld.creational.abstractfactory.factory.GUIFactory;
import lld.creational.abstractfactory.factory.WindowsFactory;

public class Main  {
    public static void main(String[] a) {
        GUIFactory factory = new WindowsFactory();
        Application app = new Application(factory);
        app.renderUI();
    }
}
