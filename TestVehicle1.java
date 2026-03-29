package PemlanModul1Bab5;
public class TestVehicle1 {
    public static void main(String[] args) {
        System.out.println("Creating a vehicle with a 10,000 kg maximumload.");
        Vehicle1 vehicle = new Vehicle1();
        // Vehicle1 vehicle2 = new Vehicle1(1000);
        System.out.println("Add box #1 (500kg) : " + vehicle.addBox(500));
        System.out.println("Add box #2 (500kg) : " + vehicle.addBox(500));
        System.out.println("Add box #3 (500kg) : " + vehicle.addBox(500));
        System.out.println("Add box #4 (500kg) : " + vehicle.addBox(500));
        System.out.println("Add box #5 (500kg) : " + vehicle.addBox(500));
        System.out.println("Vechile load is " + vehicle.getLoad() + "kg");
    
    }
}