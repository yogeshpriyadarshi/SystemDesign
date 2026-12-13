package lld.creational.abstractfactory.factory;

import lld.creational.abstractfactory.product.*;

public interface GUIFactory {
     Button createButton();
     Checkbox createCheckbox();
}
