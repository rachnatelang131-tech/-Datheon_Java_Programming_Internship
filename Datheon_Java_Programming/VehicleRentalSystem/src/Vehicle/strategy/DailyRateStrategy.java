
package Vehicle.strategy;

import Vehicle.model.Vehicle;

public class DailyRateStrategy
        implements RentalRateStrategy {

    @Override
    public double calculateRate(Vehicle vehicle, int days) {

        return vehicle.getDailyRate() * days;
    }
}
