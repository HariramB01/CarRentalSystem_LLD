import utils.*;

import java.util.List;
import java.util.Optional;

public class CarRentalSystem {

    private static volatile CarRentalSystem carRentalSystemInstance;
    private UserManager userManager;
    private AccountManager accountManager;
    private RentalStoreManager rentalStoreManager;
    private ReservationManager reservationManager;
    private VehicleManager vehicleManager;
    private User user = null;

    private CarRentalSystem() {
        this.userManager = UserManager.getUserInstance();
        this.accountManager = AccountManager.getAccountManagerInstance();
        this.rentalStoreManager = RentalStoreManager.getRentalStoreManagerInstance();
        this.reservationManager = ReservationManager.getReservationManagerInstance();
        this.vehicleManager = VehicleManager.getAccountManagerInstance();
    }

    public static CarRentalSystem getInstance() {
        if (carRentalSystemInstance == null) {
            synchronized (CarRentalSystem.class) {
                if (carRentalSystemInstance == null) {
                    carRentalSystemInstance = new CarRentalSystem();
                }
            }
        }
        return carRentalSystemInstance;
    }

    // user operations
    public List<User> getAllUsers() {
        return userManager.getAllUsers();
    }

    public boolean userLogin(String userName, String password) {
        user = userManager.userLogin(userName, password);
        return user != null;
    }

    public Optional<User> addUser(User user) throws IllegalAccessException {
        return userManager.addUser(user);
    }

    public Optional<User> findUserByUserId(String email) {
        return userManager.findUserByUserId(email);
    }

    public String removeUserByUserId(String userId) throws IllegalAccessException {
        return userManager.removeUserByUserId(userId);
    }

    // rental store operations
    public List<RentalStore> getRentalStores() {
        return rentalStoreManager.getRentalStores();
    }

    public String addRentalStore(RentalStore rentalStore) throws IllegalAccessException {
        return rentalStoreManager.addRentalStore(rentalStore);
    }

    public String removeRentalStore(String storeName) throws IllegalAccessException {
        return rentalStoreManager.removeRentalStore(storeName);
    }

    public Optional<RentalStore> findRentalStoreByStoreId(String storeId) {
        return rentalStoreManager.findRentalStoreByStoreId(storeId);
    }

    public List<RentalStore> findRentalStores(String storeId, String storeName, String state, String pincode, String vehicleType) {
        return rentalStoreManager.findRentalStores(storeId, storeName, state, pincode, vehicleType);
    }

    // account operations
    public List<Account> getAccounts() {
        return accountManager.getAccounts();
    }

    public String addAccount(Account account) throws IllegalAccessException {
        return accountManager.addAccount(user.getUserId(), account);
    }

    public String removeAccount(String userId, String storeName) throws IllegalAccessException {
        return accountManager.removeAccount(userId, storeName);
    }

    public String findAccountByAccountNumber(String accountNumber) {
        return accountManager.findAccountByAccountNumber(user.getUserId(), accountNumber);
    }

    // vehicle operations
    public List<Vehicle> getVehicles() {
        return vehicleManager.getVehicles();
    }

    public String addVehicle(Vehicle Vehicle) throws IllegalAccessException {
        return vehicleManager.addVehicle(user.getUserId(), Vehicle);
    }

    public String removeVehicle(String regNo) throws IllegalAccessException {
        return vehicleManager.removeVehicle(user.getUserId(), regNo);
    }

    public String findVehicleByRegistrationNumber(String regNo) {
        return vehicleManager.findVehicleByRegistrationNumber(user.getUserId(), regNo);
    }

    // reservation operations
    public List<Reservation> getReservations() {
        return reservationManager.getReservations();
    }

    public String addReservation(Reservation Reservation) throws IllegalAccessException {
        return reservationManager.addReservation(user.getUserId(), Reservation);
    }

    public String removeReservation(String userId, String reservationNumber) throws IllegalAccessException {
        return reservationManager.removeReservation(userId, reservationNumber);
    }

    public String findReservationByReservationNumber(String reservationNumber) {
        return reservationManager.findReservationByReservationNumber(user.getUserId(), reservationNumber);
    }
}
