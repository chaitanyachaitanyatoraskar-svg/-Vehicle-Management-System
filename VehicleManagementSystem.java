package com.Dec11;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;
// Custom Exception: Vehicle Not Found
class VehicleNotFoundException extends Exception {
    public VehicleNotFoundException(String message) {
        super(message);
    }
}
// Custom Exception: Duplicate Vehicle
class DuplicateVehicleException extends Exception {
    public DuplicateVehicleException(String message) {
        super(message);
    }
}
// Custom Exception: Invalid Price
class InvalidPriceException extends Exception {
    public InvalidPriceException(String message) {
        super(message);
    }
}
// Vehicle Class
class Vehicle {
    int vehicleId;
    String vehicleName;
    String brandName;
    String vehicleType;
    double vehiclePrice;
    Vehicle(int vehicleId, String vehicleName,
            String brandName, String vehicleType,
            double vehiclePrice) {
        this.vehicleId = vehicleId;
        this.vehicleName = vehicleName;
        this.brandName = brandName;
        this.vehicleType = vehicleType;
        this.vehiclePrice = vehiclePrice;
    }
    // Display Vehicle Details
    void display() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Vehicle Name: " + vehicleName);
        System.out.println("Brand Name: " + brandName);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Vehicle Price: " + vehiclePrice);
        System.out.println("------------------------");
    }
}
// Main Class
public class VehicleManagementSystem {
    static HashMap<Integer, Vehicle> vehicles =
            new HashMap<>();
    static Scanner sc = new Scanner(System.in);
    // Add Vehicle
    static void addVehicle()
            throws DuplicateVehicleException, InvalidPriceException {
        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        if (vehicles.containsKey(id)) {
            throw new DuplicateVehicleException(
                    "Vehicle ID already exists!");
        }
        System.out.print("Enter Vehicle Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Brand Name: ");
        String brand = sc.nextLine();
        System.out.print("Enter Vehicle Type: ");
        String type = sc.nextLine();
        System.out.print("Enter Vehicle Price: ");
        double price = sc.nextDouble();
        if (price <= 0) {
            throw new InvalidPriceException(
                    "Vehicle price must be greater than zero!");
        }
        Vehicle v = new Vehicle(id, name, brand, type, price);
        vehicles.put(id, v);
        System.out.println("Vehicle added successfully!");
    }
    // Display All Vehicles
    static void displayVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles available!");
            return;
        }
        for (Map.Entry<Integer, Vehicle> entry :
                vehicles.entrySet()) {
            entry.getValue().display();
        }
    }
    // Search Vehicle
    static void searchVehicle()
            throws VehicleNotFoundException {
        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();
        if (!vehicles.containsKey(id)) {
            throw new VehicleNotFoundException(
                    "Vehicle not found!");
        }
        vehicles.get(id).display();
    }
    // Update Vehicle
    static void updateVehicle()
            throws VehicleNotFoundException, InvalidPriceException {
        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        if (!vehicles.containsKey(id)) {
            throw new VehicleNotFoundException(
                    "Vehicle not found!");
        }
        Vehicle v = vehicles.get(id);
        System.out.print("Enter New Vehicle Name: ");
        v.vehicleName = sc.nextLine();
        System.out.print("Enter New Brand Name: ");
        v.brandName = sc.nextLine();
        System.out.print("Enter New Vehicle Type: ");
        v.vehicleType = sc.nextLine();
        System.out.print("Enter New Vehicle Price: ");
        double price = sc.nextDouble();
        if (price <= 0) {
            throw new InvalidPriceException(
                    "Invalid vehicle price!");
        }
        v.vehiclePrice = price;
        System.out.println("Vehicle updated successfully!");
    }
    // Delete Vehicle
    static void deleteVehicle()
            throws VehicleNotFoundException {
        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();
        if (!vehicles.containsKey(id)) {
            throw new VehicleNotFoundException(
                    "Vehicle not found!");
        }
        vehicles.remove(id);
        System.out.println("Vehicle deleted successfully!");
    }
    // Search Vehicle By Type
    static void searchByType() {
        sc.nextLine();
        System.out.print("Enter Vehicle Type: ");
        String type = sc.nextLine();
        boolean found = false;
        for (Vehicle v : vehicles.values()) {
            if (v.vehicleType.equalsIgnoreCase(type)) {
                v.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vehicles found in this type!");
        }
    }
    // Main Method
    public static void main(String[] args) {
        int choice = 0;
        do {
            try {
                System.out.println("\n===== VEHICLE MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Vehicle");
                System.out.println("2. Display All Vehicles");
                System.out.println("3. Search Vehicle");
                System.out.println("4. Update Vehicle");
                System.out.println("5. Delete Vehicle");
                System.out.println("6. Search By Vehicle Type");
                System.out.println("7. Exit");
                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        addVehicle();
                        break;
                    case 2:
                        displayVehicles();
                        break;
                    case 3:
                        searchVehicle();
                        break;
                    case 4:
                        updateVehicle();
                        break;
                    case 5:
                        deleteVehicle();
                        break;
                    case 6:
                        searchByType();
                        break;
                    case 7:
                        System.out.println("Thank You!");
                        break;
                    default:
                        System.out.println("Invalid Choice!");
                }
            } catch (VehicleNotFoundException |
                     DuplicateVehicleException |
                     InvalidPriceException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Please enter valid input!");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
        } while (choice != 7);
        sc.close();
    }
}