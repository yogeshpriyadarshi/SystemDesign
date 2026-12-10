package lld.behavioral.strategy;

interface Fine  {
    long calculate(long amount,int days);
}
class FixedFine implements Fine  {
    public long calculate(long amount,int days) {
        return 10L*days;
    }
}
record FeeService(Fine fine) {
    long total(long amount,int days) {
        return amount+fine.calculate(amount,days);
    }
}
public class Main  {
    public static void main(String[] a) {
        System.out.println(new FeeService(new FixedFine()).total(1000,5));
    }
}
