package lld.structural.proxy;

interface Report  {
    void read();
}
class RealReport implements Report  {
    public void read() {
        System.out.println("Report data");
    }
}
record SecureReport(Report target,boolean admin) implements Report  {
    public void read() {
        if(!admin)throw new SecurityException();
        target.read();
    }
}
public class Main  {
    public static void main(String[] a) {
        new SecureReport(new RealReport(),true).read();
    }
}
