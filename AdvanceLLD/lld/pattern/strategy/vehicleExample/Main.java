package pattern.strategy.vehicleExample;

public class Main {
    public static void main(String[] args) {
//        Vehicle vehicle = new PassengerVehicle(new NormalDriveStrategy());
//        vehicle.drive(); // This is NormalDriveStrategy
//
//

        Vehicle vehicle = new SportVehicle(new SpecialDriveStrategy());
        vehicle.drive(); // This is SpecialDriveStrategy
    }
}
