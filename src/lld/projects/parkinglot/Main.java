package lld.projects.parkinglot;

class ParkingLot  {
    private final int capacity;
    private final java.util.Set<String> cars=new java.util.HashSet<>();
    ParkingLot(int c) {
        capacity=c;
    }
    boolean park(String plate) {
        return cars.size()<capacity&&cars.add(plate);
    }
    boolean exit(String plate) {
        return cars.remove(plate);
    }
}
public class Main  {
    public static void main(String[] a) {
        ParkingLot p=new ParkingLot(2);
        System.out.println(p.park("MH01"));
        System.out.println(p.exit("MH01"));
    }
}
