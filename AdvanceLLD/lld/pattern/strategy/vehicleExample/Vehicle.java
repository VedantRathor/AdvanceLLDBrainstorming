package pattern.strategy.vehicleExample;

public abstract class Vehicle {
    private IDriveStrategy iDriveStrategy;

    public Vehicle(IDriveStrategy iDriveStrategy) {
        this.iDriveStrategy = iDriveStrategy;
    }
    public void drive() {
        iDriveStrategy.driveStrategy();
    }
}
