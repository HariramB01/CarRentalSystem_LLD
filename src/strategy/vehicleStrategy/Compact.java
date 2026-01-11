package strategy.vehicleStrategy;

import enums.VehicleStatus;
import enums.VehicleType;
import utils.Vehicle;

public class Compact extends Vehicle {

    private static final double RATE_MULTIPLIER = 2;
    public Compact(String registrationNumber, String model, VehicleType vehicleType, double baseRentalPrice) {
        super(registrationNumber, model, vehicleType, baseRentalPrice);
    }

    @Override
    public double calculateRentalFee(int days) {
        return getBaseRentalPrice() * days * RATE_MULTIPLIER;
    }

}
