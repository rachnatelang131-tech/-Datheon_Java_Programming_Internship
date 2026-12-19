
package Vehicle.strategy;

import Vehicle.model.Vehicle;

public class DistanceBasedMaintenanceStrategy
        implements MaintenanceStrategy {

    @Override
    public int getNextMaintenanceKm(
            Vehicle vehicle, int currentKm) {

        int interval =
                vehicle.getMaintenanceIntervalKm();

        return ((currentKm / interval) + 1) * interval;
    }
}
