package lld.behavioral.interpreter;

interface Expression  {
    int evaluate();
}
record Number(int value) implements Expression  {
    public int evaluate() {
        return value;
    }
}
record Add(Expression left,Expression right) implements Expression  {
    public int evaluate() {
        return left.evaluate()+right.evaluate();
    }
}
public class Main  {
    public static void main(String[] a) {
        System.out.println(new Add(new Number(2),new Number(3)).evaluate());
    }
}
