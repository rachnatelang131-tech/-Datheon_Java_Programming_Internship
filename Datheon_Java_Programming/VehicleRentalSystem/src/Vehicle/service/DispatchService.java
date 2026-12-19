package Vehicle.service;

import Vehicle.model.Vehicle;

public class DispatchService {

    public void dispatchVehicle(
            Vehicle vehicle, String destination) {

        System.out.println("Vehicle Dispatched Successfully!");

        System.out.println("Vehicle: " + vehicle.getModel());

        System.out.println("Destination: " + destination);
    }
}
