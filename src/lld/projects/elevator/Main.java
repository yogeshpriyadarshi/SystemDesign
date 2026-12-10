package lld.projects.elevator;

class Elevator  {
    private int floor;
    void moveTo(int target) {
        if(target<0||target>10)throw new IllegalArgumentException();
        while(floor!=target) {
            floor+=Integer.compare(target,floor);
            System.out.println(floor);
        }
    }
}
public class Main  {
    public static void main(String[] a) {
        new Elevator().moveTo(3);
    }
}
