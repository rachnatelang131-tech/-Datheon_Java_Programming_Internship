
package Vehicle.app;

import Vehicle.model.Vehicle;
import Vehicle.factory.VehicleFactory;
import Vehicle.strategy.*;
import Vehicle.service.*;

public class Main {

    public static void main(String[] args) {

        // STEP 1: Create vehicles using Factory

        Vehicle car =
                VehicleFactory.createVehicle("car");

        Vehicle truck =
                VehicleFactory.createVehicle("truck");

        Vehicle bike =
                VehicleFactory.createVehicle("motorcycle");


        // STEP 2: Calculate rental charges

        RentalRateStrategy rateStrategy =
                new DailyRateStrategy();

        RentalService rental =
                new RentalService(rateStrategy);

        System.out.println("===== VEHICLE RENTAL =====");

        rental.calculateRental(car, 3);

        System.out.println();

        rental.calculateRental(truck, 2);

        System.out.println();

        rental.calculateRental(bike, 5);


        // STEP 3: Calculate maintenance

        MaintenanceStrategy maintenance =
                new DistanceBasedMaintenanceStrategy();

        System.out.println("\n===== MAINTENANCE =====");

        System.out.println("Car next service at: "
                + maintenance.getNextMaintenanceKm(car, 8500)
                + " KM");

        System.out.println("Truck next service at: "
                + maintenance.getNextMaintenanceKm(truck, 12000)
                + " KM");

        System.out.println("Bike next service at: "
                + maintenance.getNextMaintenanceKm(bike, 3000)
                + " KM");


        // STEP 4: Dispatch vehicles

        DispatchService dispatch =
                new DispatchService();

        System.out.println("\n===== VEHICLE DISPATCH =====");

        dispatch.dispatchVehicle(car, "Pune");

        System.out.println();

        dispatch.dispatchVehicle(truck, "Mumbai");
    }
}
