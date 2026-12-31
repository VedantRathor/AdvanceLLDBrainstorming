package pattern.strategy.vehicleExample;

public class SpecialDriveStrategy implements IDriveStrategy {
    @Override
    public void driveStrategy() {
        System.out.println("This is SpecialDriveStrategy");
    }
}
