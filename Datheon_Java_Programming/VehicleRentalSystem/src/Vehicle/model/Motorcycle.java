package Vehicle.model;

public class Motorcycle implements Vehicle {

    @Override
    public String getModel() {
        return "Motorcycle";
    }

    @Override
    public double getDailyRate() {
        return 800;
    }

    @Override
    public int getMaintenanceIntervalKm() {
        return 5000;
    }
}

