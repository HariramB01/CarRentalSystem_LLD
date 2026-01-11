package strategy.vehicleStrategy;

import enums.VehicleType;
import utils.Vehicle;

public class VehicleFactory {

    public Vehicle getVehicle(Vehicle vehicle) throws IllegalAccessException {
        VehicleType vehicleType = vehicle.getVehicleType();
        switch (vehicleType.getVehicleType().toLowerCase()) {
            case "car":
                return new Car(vehicle.getRegistrationNumber(), vehicle.getModel(),
                        vehicle.getVehicleType(), vehicleType.getBaseRentalPrice());
            case "compact":
                return new Compact(vehicle.getRegistrationNumber(), vehicle.getModel(),
                        vehicle.getVehicleType(), vehicleType.getBaseRentalPrice());
            case "economy":
                return new Economy(vehicle.getRegistrationNumber(), vehicle.getModel(),
                        vehicle.getVehicleType(), vehicleType.getBaseRentalPrice());
            case "luxury":
                return new Luxury(vehicle.getRegistrationNumber(), vehicle.getModel(),
                        vehicle.getVehicleType(), vehicleType.getBaseRentalPrice());
            default:
                throw new IllegalAccessException("Unsupported vehicle type: "+ vehicleType);
        }
    }

}
