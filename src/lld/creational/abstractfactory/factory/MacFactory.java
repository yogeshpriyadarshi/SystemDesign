package lld.creational.abstractfactory.factory;

import lld.creational.abstractfactory.product.*;

public class MacFactory implements GUIFactory {
    @Override
    public Button createButton(){
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox(){
        return new MacCheckbox();
    }
    
}
