package lld.creational.abstractfactory.factory;

import lld.creational.abstractfactory.product.*;

public class WindowsFactory implements GUIFactory {
    @Override
    public Button createButton(){
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox(){
        return new WindowsCheckbox();
    }
    
}
