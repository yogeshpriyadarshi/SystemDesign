package lld.creational.abstractfactory.product;

public class MacCheckbox implements Checkbox{
    @Override
    public void render(){
        System.out.println("Render checkbox");
    }
    
}
