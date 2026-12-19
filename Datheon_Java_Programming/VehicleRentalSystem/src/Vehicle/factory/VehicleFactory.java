
package Vehicle.factory;

import Vehicle.model.*;

public class VehicleFactory {

    public static Vehicle createVehicle(String type) {

        if (type.equalsIgnoreCase("car")) {
            return new Car();
        }

        else if (type.equalsIgnoreCase("truck")) {
            return new Truck();
        }

        else if (type.equalsIgnoreCase("motorcycle")) {
            return new Motorcycle();
        }

        else {
            throw new IllegalArgumentException(
                    "Invalid vehicle type!");
        }
    }
}
