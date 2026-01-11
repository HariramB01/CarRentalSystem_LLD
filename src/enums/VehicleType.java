package enums;

public enum VehicleType {

    ECONOMY("economy", 10.0),
    COMPACT("compact", 15.0),
    SEDAN("sedan", 15.0),
    SUV("suv", 20.0),
    LUXURY("luxury", 25.0),
    VAN("van", 30.0),
    TRUCK("truck", 35.0);

    private String vehicleType;
    private double baseRentalPrice;

    VehicleType(String vehicleType, double baseRentalPrice) {
        this.vehicleType = vehicleType;
        this.baseRentalPrice = baseRentalPrice;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getBaseRentalPrice() {
        return baseRentalPrice;
    }
}
