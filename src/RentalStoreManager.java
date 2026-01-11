import enums.VehicleType;
import utils.RentalStore;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;


public class RentalStoreManager {

    private static volatile RentalStoreManager rentalStoreManagerInstance;
    private final Map<String, RentalStore> rentalStores;
    private final AtomicInteger idCounter = new AtomicInteger(0);

    private RentalStoreManager() {
        this.rentalStores = new ConcurrentHashMap<>();
    }

    public static RentalStoreManager getRentalStoreManagerInstance() {
        if (rentalStoreManagerInstance == null) {
            synchronized (RentalStoreManager.class) {
                if (rentalStoreManagerInstance == null) {
                    rentalStoreManagerInstance = new RentalStoreManager();
                }
            }
        }
        return rentalStoreManagerInstance;
    }

    public List<RentalStore> getRentalStores() {
        return rentalStores.entrySet()
                .stream()
                .map(Map.Entry::getValue)
                .toList();
    }

    public String addRentalStore(RentalStore rentalStore) throws IllegalAccessException {
        if (rentalStore == null) {
            throw new IllegalAccessException("Rental Store cannot be null");
        }
        if (rentalStores.get(rentalStore.getStoreName()) != null) {
            return "Rental store already exists with the store and owner name";
        }
        int newStoreId = idCounter.incrementAndGet();
        rentalStore.setId(newStoreId);
        rentalStore.setStoreId(newStoreId + "" + rentalStore.getStoreName() + rentalStore.getOwnerName().substring(0, 2));
        rentalStores.put(rentalStore.getStoreId(), rentalStore);
        return "RentalStore added successfully";
    }

    public String removeRentalStore(String storeName) throws IllegalAccessException {
        if (storeName == null) {
            throw new IllegalAccessException("OwnerName or StoreName cannot be null");
        }
        if (rentalStores.get(storeName) != null) {
            return "Rental store does not exists with the provided store name";
        }
        rentalStores.remove(storeName);
        return "RentalStore removed successfully";
    }

    public Optional<RentalStore> findRentalStoreByStoreId(String storeId) {
        return rentalStores.entrySet()
                .stream()
                .filter(rentalStore -> rentalStore.getKey().equalsIgnoreCase(storeId))
                .map(Map.Entry::getValue)
                .findFirst();
    }

    public List<RentalStore> findRentalStores(
            String storeId,
            String storeName,
            String state,
            String pincode,
            String vehicleType
    ) {

        String finalStoreId = normalize(storeId);
        String finalStoreName = normalize(storeName);
        String finalState = normalize(state);
        String finalPincode = normalize(pincode);
        String finalVehicleType = normalize(vehicleType);
        return rentalStores.values()
                .stream()
                .filter(store ->
                        (finalStoreId == null || store.getStoreId().equalsIgnoreCase(finalStoreId)) &&
                                (finalStoreName == null || store.getStoreName().equalsIgnoreCase(finalStoreName)) &&
                                (finalState == null ||
                                        (store.getOwnerAddress() != null &&
                                                store.getOwnerAddress().getState().equalsIgnoreCase(finalState))) &&
                                (finalPincode == null ||
                                        (store.getOwnerAddress() != null &&
                                                store.getOwnerAddress().getPincode().equalsIgnoreCase(finalPincode))) &&
                                (finalVehicleType == null ||
                                        (store.getVehicles() != null &&
                                                store.getVehicles().stream()
                                                        .anyMatch(v ->
                                                                v.getVehicleType() != null &&
                                                                        v.getVehicleType().getVehicleType()
                                                                                .equalsIgnoreCase(finalVehicleType))))
                ).toList();
//                                (finalVehicleType == null || store.getVehicles().stream().filter(v -> v.getVehicleType().getVehicleType().equalsIgnoreCase(finalVehicleType)).toList())
    }

    private VehicleType findVehicleType(String vehicleType) {
        for (VehicleType type : VehicleType.values()) {
            if (type.getVehicleType().equalsIgnoreCase(vehicleType)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid vehicle type: " + vehicleType);
    }

    private String normalize(String value) {
        return (value == null || value.trim().isEmpty()) ? null : value.trim();
    }

}
