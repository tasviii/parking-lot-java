import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Main {
    public static String formatTime(long epochSeconds) {
        Date date = new Date(epochSeconds * 1000);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(date);
    }

    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Welcome to My Parking Space!");
            System.out.println("\n--- Parking Lot Menu ---");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Leave Vehicle");
            System.out.println("3. Show Status");
            System.out.println("4. Search Vehicle");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter vehicle type (Car/Bike): ");
                    String type = scanner.nextLine().trim();
                    System.out.print("Enter license plate: ");
                    String plate = scanner.nextLine();
                    long entryTime = System.currentTimeMillis() / 1000;

                    Vehicle vehicle;
                    if (type.equalsIgnoreCase("Car")) {
                        vehicle = new Car(plate, entryTime);
                    } else if (type.equalsIgnoreCase("Bike")) {
                        vehicle = new Bike(plate, entryTime);
                    } else {
                        System.out.println("Invalid vehicle type.");
                        break;
                    }

                    Thread parkThread = new Thread(new ParkTask(lot, vehicle));
                    parkThread.start();
                    break;

                case 2:
                    System.out.print("Enter license plate to remove: ");
                    String removePlate = scanner.nextLine();
                    Thread unparkThread = new Thread(new UnparkTask(lot, removePlate));
                    unparkThread.start();
                    break;

                case 3:
                    System.out.println("\n--- Parking Lot Status ---");
                    lot.displayStatus();
                    break;

                case 4:
                    System.out.print("Enter license plate to search: ");
                    String searchPlate = scanner.nextLine();
                    lot.searchVehicle(searchPlate);
                    break;

                case 0:
                    System.out.println("Thank you for choosing my parking space!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        scanner.close();
    }
}
