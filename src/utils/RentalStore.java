package utils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RentalStore {

    private Integer id;
    private String storeId;
    private String storeName;
    private String ownerName;
    private Address ownerAddress;
    private List<Vehicle> vehicles;
    private List<Review> reviews;
    private LocalDateTime createdDateTime;
    private LocalDateTime updatedDateTime;


    public RentalStore(String storeName, String ownerName, Address ownerAddress) {
        this.storeName = storeName;
        this.ownerName = ownerName;
        this.ownerAddress = ownerAddress;
        this.vehicles = new ArrayList<>();
        this.reviews = new ArrayList<>();
        this.createdDateTime = LocalDateTime.now();
        this.updatedDateTime = LocalDateTime.now();
    }

    public String getStoreId() {
        return storeId;
    }

    public void setStoreId(String storeId) {
        this.storeId = storeId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public Address getOwnerAddress() {
        return ownerAddress;
    }

    public void setOwnerAddress(Address ownerAddress) {
        this.ownerAddress = ownerAddress;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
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
        return "RentalStore{" +
                "id=" + id +
                ", storeId='" + storeId + '\'' +
                ", storeName='" + storeName + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", ownerAddress=" + ownerAddress +
                ", vehicles=" + vehicles +
                ", reviews=" + reviews +
                ", createdDateTime=" + createdDateTime +
                ", updatedDateTime=" + updatedDateTime +
                '}';
    }
}
