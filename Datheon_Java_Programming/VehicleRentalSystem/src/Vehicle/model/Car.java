
package Vehicle.model;

public class Car implements Vehicle {

    @Override
    public String getModel() {
        return "Car";
    }

    @Override
    public double getDailyRate() {
        return 2000;
    }

    @Override
    public int getMaintenanceIntervalKm() {
        return 10000;
    }
}
