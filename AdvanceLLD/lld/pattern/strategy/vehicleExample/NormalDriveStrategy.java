package pattern.strategy.vehicleExample;

public class NormalDriveStrategy implements IDriveStrategy {
    @Override
    public void driveStrategy() {
        System.out.println("This is NormalDriveStrategy");
    }
}
