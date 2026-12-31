package vehicles;

public class VehicleDemo {
    public static void main(String[] args) {
        Bus A=new Bus(true,false);
       System.out.print("Number of Doors=" + A.getNumberOfDoors());
        A.unlockAllDoors();
        for (int i=0;i<A.getNumberOfDoors();i++)
            System.out.print("\nDoor" + i + "=" + A.getDoorState(i));
        A.lockAllDoors();
        for (int i=0;i<A.getNumberOfDoors();i++)
            System.out.print("\nDoor" + i + "=" + A.getDoorState(i));
        System.out.println();
    }
}
