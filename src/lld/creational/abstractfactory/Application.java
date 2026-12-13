package lld.creational.abstractfactory;

import lld.creational.abstractfactory.factory.*;
import lld.creational.abstractfactory.product.*;

public class Application {
    private final Button button;
    private final Checkbox checkbox;

    public Application(GUIFactory factory){
        button = factory.createButton();
        checkbox = factory.createCheckbox();
    }

    public void renderUI(){
        button.render();
        checkbox.render();
    }
    
}
