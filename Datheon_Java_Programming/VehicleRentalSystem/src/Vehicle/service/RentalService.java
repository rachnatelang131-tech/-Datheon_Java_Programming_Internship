
package Vehicle.service;

import Vehicle.model.Vehicle;
import Vehicle.strategy.RentalRateStrategy;

public class RentalService {

    private RentalRateStrategy strategy;

    public RentalService(RentalRateStrategy strategy) {
        this.strategy = strategy;
    }

    public void calculateRental(Vehicle vehicle, int days) {

        double amount =
                strategy.calculateRate(vehicle, days);

        System.out.println("Vehicle: " + vehicle.getModel());

        System.out.println("Rental Days: " + days);

        System.out.println("Total Rental Amount: Rs. " + amount);
    }
}
