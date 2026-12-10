package lld.structural.flyweight;

record Style(String font) {
}
class Styles  {
    private final java.util.Map<String,Style> cache=new java.util.HashMap<>();
    Style get(String f) {
        return cache.computeIfAbsent(f,Style::new);
    }
}
record Letter(char value,Style style) {
}
public class Main  {
    public static void main(String[] a) {
        Styles s=new Styles();
        Letter x=new Letter('A',s.get("Arial")),y=new Letter('B',s.get("Arial"));
        System.out.println(x.style()==y.style());
    }
}
