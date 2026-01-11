package utils;

import enums.VehicleStatus;
import enums.VehicleType;

public abstract class Vehicle {

    private Integer id;
    private String registrationNumber;
    private String model;
    private VehicleType vehicleType;
    private VehicleStatus vehicleStatus;
    private double baseRentalPrice;

    public Vehicle(String registrationNumber, String model, VehicleType vehicleType, double baseRentalPrice) {
        this.registrationNumber = registrationNumber;
        this.model = model;
        this.vehicleType = vehicleType;
        this.vehicleStatus = VehicleStatus.AVAILABLE;
        this.baseRentalPrice = baseRentalPrice;
    }

    public abstract double calculateRentalFee(int days);

    public Integer getId() {
        return id;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getModel() {
        return model;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public VehicleStatus getVehicleStatus() {
        return vehicleStatus;
    }

    public void setVehicleStatus(VehicleStatus vehicleStatus) {
        this.vehicleStatus = vehicleStatus;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public void setBaseRentalPrice(double baseRentalPrice) {
        this.baseRentalPrice = baseRentalPrice;
    }

    public double getBaseRentalPrice() {
        return baseRentalPrice;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "id=" + id +
                ", registrationNumber='" + registrationNumber + '\'' +
                ", model='" + model + '\'' +
                ", vehicleType=" + vehicleType +
                ", vehicleStatus=" + vehicleStatus +
                ", baseRentalPrice=" + baseRentalPrice +
                '}';
    }
}
