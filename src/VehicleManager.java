import enums.VehicleStatus;
import utils.User;
import utils.Vehicle;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class VehicleManager {

    private static volatile VehicleManager vehicleManagerInstance;

    private UserManager userManager;

    private final Map<String, Vehicle> vehicles;

    private VehicleManager(){
        this.vehicles = new ConcurrentHashMap<>();
    }

    public static VehicleManager getAccountManagerInstance(){
        if(vehicleManagerInstance == null){
            synchronized (AccountManager.class){
                if(vehicleManagerInstance == null){
                    vehicleManagerInstance = new VehicleManager();
                }
            }
        }
        return vehicleManagerInstance;
    }

    public String addVehicle(String userId, Vehicle vehicle){
        Optional<User> user = userManager.findUserByUserId(userId);
        boolean vehicleExists = vehicles.containsKey(vehicle.getRegistrationNumber());
        if (user.isPresent() && !vehicleExists) {
            vehicles.put(vehicle.getRegistrationNumber(), vehicle);
            return "Vehicle added successfully";
        }
        if (user.isEmpty()) {
            return "user not available";
        }
        return "Vehicle already exists";
    }

    public List<Vehicle> getVehicles() {
        return vehicles.entrySet().stream()
                .map(Map.Entry::getValue)
                .toList();
    }

    public String removeVehicle(String userId, String regNo) {
        Optional<User> user = userManager.findUserByUserId(userId);
        boolean accountExists = vehicles.containsKey(regNo);
        if (user.isPresent() && !accountExists) {
            vehicles.remove(regNo);
            return "Vehicle removed successfully";
        }
        if (user.isEmpty()) {
            return "user not available";
        }
        return "Vehicle not exists";
    }

    public String findVehicleByRegistrationNumber(String userId, String regNo) {
        Optional<User> user = userManager.findUserByUserId(userId);
        boolean accountExists = vehicles.containsKey(regNo);
        if (user.isPresent() && !accountExists) {
            return vehicles.get(regNo).toString();
        }
        if (user.isEmpty()) {
            return "user not available";
        }
        return "Vehicle not exists";
    }

    public void updateVehicle(Vehicle vehicle) {
        Vehicle vehicle1 = vehicles.get(vehicle.getRegistrationNumber());

        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle not found: " + vehicle.getRegistrationNumber());
        }

        vehicle1.setVehicleStatus(VehicleStatus.RENTED);
    }

}
