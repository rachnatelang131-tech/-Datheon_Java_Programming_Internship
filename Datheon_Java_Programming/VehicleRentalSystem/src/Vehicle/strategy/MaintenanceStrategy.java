package Vehicle.strategy;

import Vehicle.model.Vehicle;

public interface MaintenanceStrategy {

    int getNextMaintenanceKm(
            Vehicle vehicle, int currentKm);
}
