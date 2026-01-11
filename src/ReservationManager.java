import utils.Reservation;
import utils.User;
import utils.Vehicle;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ReservationManager {

    private static volatile ReservationManager reservationManagerInstance;

    private final Map<String, Reservation> reservations;

    private final AtomicInteger idCounter = new AtomicInteger(0);

    private UserManager userManager;

    private VehicleManager vehicleManager;

    private ReservationManager(){
        this.reservations = new ConcurrentHashMap<>();
    }

    public static ReservationManager getReservationManagerInstance(){
        if(reservationManagerInstance == null){
            synchronized (AccountManager.class){
                if(reservationManagerInstance == null){
                    reservationManagerInstance = new ReservationManager();
                }
            }
        }
        return reservationManagerInstance;
    }

    public String addReservation(String userId, Reservation reservation){
        Optional<User> user = userManager.findUserByUserId(userId);
        int newReservationId = idCounter.incrementAndGet();
        reservation.setId(newReservationId);
        String reservationNumber = reservation.getUser().getUserId().substring(0,3)+""+
                reservation.getVehicle().getRegistrationNumber().substring(0,4)+newReservationId+
                reservation.getVehicle().getModel().substring(0,2);
        reservation.setReservationNumber(reservationNumber);
        boolean reservationExists = reservations.containsKey(reservationNumber);
        if (user.isPresent() && !reservationExists) {
            vehicleManager.updateVehicle(reservation.getVehicle());
            reservations.put(reservation.getReservationNumber(), reservation);
            return "Reservation created successfully";
        }
        if (user.isEmpty()) {
            return "user not available";
        }
        return "Reservation already exists";
    }

    public List<Reservation> getReservations() {
        return reservations.entrySet().stream()
                .map(Map.Entry::getValue)
                .toList();
    }

    public String removeReservation(String userId, String reservationNumber) {
        Optional<User> user = userManager.findUserByUserId(userId);
        boolean reservationExists = reservations.containsKey(reservationNumber);
        if (user.isPresent() && !reservationExists) {
            reservations.remove(reservationNumber);
            return "Reservation removed successfully";
        }
        if (user.isEmpty()) {
            return "user not available";
        }
        return "Reservation not exists";
    }

    public String findReservationByReservationNumber(String userId, String reservationNumber) {
        Optional<User> user = userManager.findUserByUserId(userId);
        boolean reservationExists = reservations.containsKey(reservationNumber);
        if (user.isPresent() && !reservationExists) {
            return reservations.get(reservationNumber).toString();
        }
        if (user.isEmpty()) {
            return "User not available";
        }
        return "Reservation not exists";
    }

}
