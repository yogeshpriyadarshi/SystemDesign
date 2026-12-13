package lld.creational.abstractfactory.product;

public class WindowsButton implements Button{
    @Override
    public void render(){
        System.out.println("Render button on window.");
    }
}
