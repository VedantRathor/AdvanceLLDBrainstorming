package pattern.strategy.vehicleExample;

public class PassengerVehicle extends Vehicle {
    public PassengerVehicle(IDriveStrategy iDriveStrategy) {
        super(iDriveStrategy);
    }
}
