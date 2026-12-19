package Vehicle.model;

public class Truck implements Vehicle {

    @Override
    public String getModel() {
        return "Truck";
    }

    @Override
    public double getDailyRate() {
        return 5000;
    }

    @Override
    public int getMaintenanceIntervalKm() {
        return 15000;
    }
}

