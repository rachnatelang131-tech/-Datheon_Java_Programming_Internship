
package Vehicle.strategy;

import Vehicle.model.Vehicle;

public interface RentalRateStrategy {

    double calculateRate(Vehicle vehicle, int days);
}
