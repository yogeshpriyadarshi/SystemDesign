package lld.creational.abstractfactory.product;

public class MacButton implements Button{
    @Override
    public void render(){
        System.out.println("Button rener on mac os");
    }
}
