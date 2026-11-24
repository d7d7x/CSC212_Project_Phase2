/*
 * Shared file. The owner of each menu option is written next to it.
 *   Abdulrahman Aldawood: menu loop, start-up loading, MM/DD/YYYY HH:MM date reader, options 1, 3, 4, 7, 12
 *   Nawaf bin Jurayyan: options 2, 6, 8, 9
 *   Mohammed Saud Altamimi: options 5, 10, 11, 0
 */
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        // Shared setup required by all menu options.
        Scanner input = new Scanner(System.in);
        IRideSharingSystem system = new RideSharingSystem();

        int ridersLoaded = system.loadRidersFromCSV("riders_100.csv");
        int driversLoaded = system.loadDriversFromCSV("drivers_30.csv");
        int ridesLoaded = system.loadRidesFromCSV("rides_40.csv");
        printLoadResult("riders_100.csv", ridersLoaded);
        printLoadResult("drivers_30.csv", driversLoaded);
        printLoadResult("rides_40.csv", ridesLoaded);
        while (true) {
            System.out.println("\n1. Show all riders");
            System.out.println("2. Search for a rider by ID and show key comparisons");
            System.out.println("3. Show riders by home city");
            System.out.println("4. Show all rides alphabetically");
            System.out.println("5. Show a schedule");
            System.out.println("6. Show index sizes and heights");
            System.out.println("7. Add a rider");
            System.out.println("8. Show rides in a pickup-time range");
            System.out.println("9. Show available drivers");
            System.out.println("10. Add a ride");
            System.out.println("11. Cancel a ride");
            System.out.println("12. Remove a rider");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            if (!input.hasNextLine()) {
                return;
            }

            int choice;
            try {
                choice = Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid option. Enter a number from 0 to 12.");
                continue;
            }

            try {
            switch (choice) {
                case 1:
                    // Abdulrahman: all riders, sorted by ID.
                    printResults(system.getAllRiders());
                    break;
                case 2: {
                    // Nawaf: search for a rider and show search comparisons.
                    System.out.print("Enter the rider ID: ");
                    try {
                        int riderId = Integer.parseInt(input.nextLine().trim());
                        IRider rider = system.searchRiderById(riderId);

                        if (rider == null) {
                            System.out.println("Rider not found.");
                        } else {
                            System.out.println(rider);
                        }

                        // An unsuccessful search still visits nodes.
                        System.out.println("Key comparisons: "
                                + system.nbKeyCompRiderById(riderId));
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid rider ID. Enter a whole number.");
                    }
                    break;
                }

                case 3: {
                    // Abdulrahman: riders who live in the city, sorted by ID.
                    System.out.print("Enter the home city: ");
                    String homeCity = input.nextLine().trim();
                    printResults(system.searchRidersByHomeCity(homeCity));
                    break;
                }
                case 4:
                    // Abdulrahman: all rides sorted by pickup location, then by ride ID.
                    printResults(system.getAllRidesAlphabetically());
                    break;
                case 5:{ 
                    System.out.print("1. Rider or 2. Driver? ");
                    int type = readInt(input);

                    if (type != 1 && type != 2) {
                        System.out.println("Invalid option.");
                        break;
                    }

                    System.out.print("Enter the ID: ");
                    int id = readInt(input);

                    IPerson person;
                    if (type == 1) {
                        person = system.searchRiderById(id);
                    } else {
                        person = system.searchDriverById(id);
                    }

                    if (person == null) {
                        System.out.println("Person not found.");
                        break;
                    }

                    LinkedList<IRide> rides = person.getSchedule().inOrder();
                    if (rides.empty()) {
                        System.out.println("No scheduled rides.");
                        break;
                    }

                    rides.findFirst();
                    while (!rides.last()) {
                        System.out.println(rides.retrieve());
                        rides.findNext();
                    }
                    System.out.println(rides.retrieve()); // Print the last ride.
                    break;
                }
                case 6: {
                    // Nawaf: statistics of the nine outer index trees.
                    // Locale.ROOT keeps the digits in English on an Arabic Windows locale
                    System.out.printf(java.util.Locale.ROOT, "%-30s %8s %8s %12s%n",
                            "Index", "Size", "Height", "Min height");

                    for (IndexName index : IndexName.values()) {
                        int size = system.indexSize(index);
                        int height = system.indexHeight(index);

                        System.out.printf(java.util.Locale.ROOT, "%-30s %8d %8d %12d%n",
                                index, size, height, minimumHeight(size));
                    }
                    break;
                }

                case 7: {
                    // Abdulrahman: add a new rider.
                    try {
                        System.out.print("Enter the rider ID: ");
                        int riderId = Integer.parseInt(input.nextLine().trim());

                        System.out.print("Enter the name: ");
                        String name = input.nextLine().trim();

                        System.out.print("Enter the email: ");
                        String email = input.nextLine().trim();

                        System.out.print("Enter the phone number (10 digits): ");
                        String phoneNumber = input.nextLine().trim();

                        System.out.print("Enter the home city: ");
                        String homeCity = input.nextLine().trim();

                        IRider rider = new Rider(riderId, name, email, phoneNumber, homeCity);
                        if (system.addRider(rider)) {
                            System.out.println("Rider added.");
                        } else {
                            System.out.println("A rider with this ID already exists.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid rider ID. Enter a whole number.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid rider: " + e.getMessage());
                    }
                    break;
                }
                case 8: {
                    // Nawaf: pickup times are included at both range boundaries.
                    try {
                        System.out.print("Enter the range start (MM/DD/YYYY HH:MM): ");
                        IDateTime from = readDateTime(input);

                        System.out.print("Enter the range end (MM/DD/YYYY HH:MM): ");
                        IDateTime to = readDateTime(input);

                        if (from.compareTo(to) > 0) {
                            System.out.println("The range start must be at or before the range end.");
                            break;
                        }

                        printResults(system.searchRidesByPickupTimeRange(from, to));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid date/time. Use MM/DD/YYYY HH:MM.");
                    }
                    break;
                }

                case 9: {
                    // Nawaf: drivers of the requested type who are free for the slot.
                    try {
                        System.out.println("Vehicle types: SEDAN, LUXURY_SEDAN, SUV, VAN");
                        System.out.print("Enter the vehicle type: ");
                        VehicleType vehicleType = VehicleType.valueOf(
                                input.nextLine().trim().toUpperCase(java.util.Locale.ROOT));

                        System.out.print("Enter the slot start (MM/DD/YYYY HH:MM): ");
                        IDateTime start = readDateTime(input);

                        System.out.print("Enter the slot end (MM/DD/YYYY HH:MM): ");
                        IDateTime end = readDateTime(input);

                        ITimeSlot timeSlot = new TimeSlot(start, end);
                        printResults(system.findAvailableDrivers(timeSlot, vehicleType));
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid vehicle type, date/time, or time slot.");
                    }
                    break;
                }

                case 10: {
                    System.out.print("1. Private or 2. Shared? ");
                    int type = readInt(input);

                    if (type != 1 && type != 2) {
                        System.out.println("Invalid option.");
                        break;
                    }

                    System.out.print("Enter the pickup location: ");
                    String pickupLocation = input.nextLine().trim();

                    System.out.print("Enter the drop-off location: ");
                    String dropoffLocation = input.nextLine().trim();

                    ITimeSlot timeSlot;
                    try {
                        System.out.print("Enter the pickup date and time (MM/DD/YYYY HH:MM): ");
                        IDateTime start = readDateTime(input);

                        System.out.print("Enter the drop-off date and time (MM/DD/YYYY HH:MM): ");
                        IDateTime end = readDateTime(input);

                        timeSlot = new TimeSlot(start, end);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid date or time slot.");
                        break;
                    }

                    System.out.print("Enter the driver ID: ");
                    int driverId = readInt(input);

                    int rideId;
                    if (type == 1) {
                        System.out.print("Enter the rider ID: ");
                        int riderId = readInt(input);

                        rideId = system.schedulePrivateRide(
                                pickupLocation, dropoffLocation, timeSlot, riderId, driverId);
                    } else {
                        System.out.print("How many riders? ");
                        int count = readInt(input);

                        if (count < 2) {
                            System.out.println("A shared ride needs at least two riders.");
                            break;
                        }

                        int[] riderIds = new int[count];
                        for (int i = 0; i < riderIds.length; i++) {
                            System.out.print("Enter rider " + (i + 1) + " ID: ");
                            riderIds[i] = readInt(input);
                        }

                        rideId = system.scheduleSharedRide(pickupLocation, dropoffLocation, timeSlot, riderIds, driverId);
                    }

                    if (rideId == -1) {
                        System.out.println("Could not add the ride.");
                    } else {
                        System.out.println("Ride added. Ride ID: " + rideId);
                    }

                    break;
                }
                case 11: {
                    System.out.print("Enter the ride ID: ");
                    int rideId = readInt(input);

                    if (system.cancelRide(rideId)) {
                        System.out.println("Ride cancelled.");
                    } else {
                        System.out.println("Ride not found.");
                    }
                    break;
                }
                case 12: {
                    // Abdulrahman: remove a rider and update their rides.
                    System.out.print("Enter the rider ID: ");
                    try {
                        int riderId = Integer.parseInt(input.nextLine().trim());
                        if (system.removeRider(riderId)) {
                            System.out.println("Rider removed.");
                        } else {
                            System.out.println("Rider not found.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid rider ID. Enter a whole number.");
                    }
                    break;
                }
                case 0:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
            } catch (NumberFormatException e) {
                // A number was expected (an ID, a count, or a menu choice)
                System.out.println("Invalid input. Enter a whole number.");
            }
        }
    }

    // Reads a whole line and turns it into an int, so bad input never breaks the Scanner
    private static int readInt(Scanner input) {
        return Integer.parseInt(input.nextLine().trim());
    }

    // Shared date reader, also used by Mohammed's option 10.
    private static IDateTime readDateTime(Scanner input) {
        String text = input.nextLine().trim();
        if (!text.matches("[0-9]{2}/[0-9]{2}/[0-9]{4} [0-9]{2}:[0-9]{2}")) {
            throw new IllegalArgumentException("Invalid date/time format");
        }

        int month = Integer.parseInt(text.substring(0, 2));
        int day = Integer.parseInt(text.substring(3, 5));
        int year = Integer.parseInt(text.substring(6, 10));
        int hour = Integer.parseInt(text.substring(11, 13));
        int minute = Integer.parseInt(text.substring(14, 16));

        IDateTime dateTime = new DateTime(year, month, day, hour, minute);
        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        boolean leapYear = year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
        int maxDay = daysInMonth[month - 1];
        if (month == 2 && leapYear) {
            maxDay++;
        }
        if (day > maxDay) {
            throw new IllegalArgumentException("Invalid calendar date");
        }
        return dateTime;
    }

    // ceil(log2(size + 1)), computed with integers to avoid rounding errors.
    private static int minimumHeight(int size) {
        int height = 0;
        while (size > 0) {
            height++;
            size /= 2;
        }
        return height;
    }

    // Prints returned data without changing their order.
    private static <T> void printResults(LinkedList<T> results) {
        if (results.empty()) {
            System.out.println("No results.");
            return;
        }
        results.findFirst();
        while (true) {
            System.out.println(results.retrieve());
            if (results.last()) {
                break;
            }
            results.findNext();
        }
    }

    private static void printLoadResult(String fileName, int loaded) {
        if (loaded == -1) {
            System.out.println("Could not open " + fileName + ".");
        } else {
            System.out.println(fileName + ": " + loaded + " records loaded.");
        }
    }
}
