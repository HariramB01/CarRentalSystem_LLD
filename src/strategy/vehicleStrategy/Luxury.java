package strategy.vehicleStrategy;

import enums.VehicleStatus;
import enums.VehicleType;
import utils.Vehicle;

public class Luxury extends Vehicle {

    private static final double RATE_MULTIPLIER = 3.5;
    public Luxury(String registrationNumber, String model, VehicleType vehicleType, double baseRentalPrice) {
        super(registrationNumber, model, vehicleType, baseRentalPrice);
    }

    @Override
    public double calculateRentalFee(int days) {
        return getBaseRentalPrice() * days * RATE_MULTIPLIER;
    }

}
