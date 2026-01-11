package utils;

import enums.PaymentStatus;
import enums.ReservationStatus;

import java.time.LocalDateTime;

public class Reservation {

    private Integer id;
    private String reservationNumber;
    private User user;
    private RentalStore rentalStore;
    private Vehicle vehicle;
    private ReservationStatus reservationStatus;
    private Double price;
    private PaymentStatus status;
    private LocalDateTime createdDateTime;
    private LocalDateTime updatedDateTime;


    public Reservation(User user, RentalStore rentalStore, Vehicle vehicle, ReservationStatus reservationStatus, Double price, PaymentStatus status) {
        this.user = user;
        this.rentalStore = rentalStore;
        this.vehicle = vehicle;
        this.reservationStatus = reservationStatus;
        this.price = price;
        this.status = PaymentStatus.PENDING;
        this.createdDateTime = LocalDateTime.now();;
        this.updatedDateTime = LocalDateTime.now();;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getReservationNumber() {
        return reservationNumber;
    }

    public void setReservationNumber(String reservationNumber) {
        this.reservationNumber = reservationNumber;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public ReservationStatus getReservationStatus() {
        return reservationStatus;
    }

    public void setReservationStatus(ReservationStatus reservationStatus) {
        this.reservationStatus = reservationStatus;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedDateTime() {
        return createdDateTime;
    }

    public void setCreatedDateTime(LocalDateTime createdDateTime) {
        this.createdDateTime = createdDateTime;
    }

    public LocalDateTime getUpdatedDateTime() {
        return updatedDateTime;
    }

    public void setUpdatedDateTime(LocalDateTime updatedDateTime) {
        this.updatedDateTime = updatedDateTime;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", userId=" + user.getId() +
                ", vehicleId=" + vehicle.getId() +
                ", reservationStatus=" + reservationStatus +
                ", price=" + price +
                ", status=" + status +
                ", createdDateTime=" + createdDateTime +
                ", updatedDateTime=" + updatedDateTime +
                '}';
    }
}
