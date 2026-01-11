import utils.RentalStore;
import utils.User;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IllegalAccessException {

        CarRentalSystem carRentalSystem = CarRentalSystem.getInstance();

        // Initialize stores
        carRentalSystem.addRentalStore(new RentalStore("S1", "CarRental1", null));
        carRentalSystem.addRentalStore(new RentalStore("S2", "CarRental2", null));
        carRentalSystem.addRentalStore(new RentalStore("S3", "CarRental3", null));

        Scanner sc = new Scanner(System.in);
        boolean userSignedIn = false;

        System.out.println("===== Welcome to HR Car Rental System =====");

        while (!userSignedIn) {
            System.out.println("\n1. Register");
            System.out.println("2. Login");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Password: ");
                    String password = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    Optional<User> user = carRentalSystem.addUser(
                            new User(name, email, password, phone)
                    );

                    if (user.isPresent()) {
                        System.out.println("✅ User registered successfully");
                    } else {
                        System.out.println("❌ User already exists");
                    }
                    break;

                case 2:
                    System.out.print("UserName: ");
                    String loginEmail = sc.nextLine();
                    System.out.print("Password: ");
                    String loginPassword = sc.nextLine();

                    userSignedIn = carRentalSystem.userLogin(loginEmail, loginPassword);
                    if (!userSignedIn) {
                        System.out.println("❌ Invalid credentials");
                    }
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }

        if (userSignedIn)
            carRentalSystem.getRentalStores()
                    .forEach(System.out::println);

        // User operations
        while (userSignedIn) {

            System.out.println("1. Filter rental stores");
            System.out.println("0. Logout");
            System.out.print("Choose option: ");

            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    System.out.print("StoreId (optional): ");
                    String storeId = sc.nextLine();
                    System.out.print("StoreName (optional): ");
                    String storeName = sc.nextLine();
                    System.out.print("State (optional): ");
                    String state = sc.nextLine();
                    System.out.print("Pincode (optional): ");
                    String pincode = sc.nextLine();
                    System.out.print("vehicleType (optional): ");
                    String vehicleType = sc.nextLine();
                    List<RentalStore> stores =
                            carRentalSystem.findRentalStores(storeId, storeName, state, pincode, vehicleType);
                    if (stores == null) System.out.println("No stores found for the selected filter");
                    stores.forEach(System.out::println);
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 0:
                    userSignedIn = false;
                    System.out.println("Logged out successfully");
                    break;

                default:
                    System.out.println("Invalid operation");
            }
        }
    }
}


/**
 *
 *
 *
 * 1. user registration
 * 2. user Login
 * 3. fetch rentalStores getAll
 * 4. then enables feature
 * 5. apply filters
 * 6. Add address of the user
 * 7. Select a rentalStore and see the available vehicles
 * 8. register vehicle
 *
 *
 *
 */

