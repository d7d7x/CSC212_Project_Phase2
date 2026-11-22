/*
 * Shared file. The owner of each menu option is written next to it.
 *   Abdulrahman Aldawood: menu loop, start-up loading, MM/DD/YYYY HH:MM date reader, options 1, 3, 4, 7, 12
 *   Nawaf bin Jurayyan: options 2, 6, 8, 9
 *   Mohammed Saud Altamimi: options 5, 10, 11, 0
 */
public class Main {

    public static void main(String[] args) {
        // TODO (Abdulrahman Aldawood): load riders_100.csv, drivers_30.csv, rides_40.csv in this order and print the counts
        // TODO (Abdulrahman Aldawood): menu loop and the date reader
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

            int choice = input.nextInt();
            input.nextLine(); // Consume the newline before reading text input.

            switch (choice) {
                case 1:
                    // Abdulrahman
                    break;
                case 2:
                    // Nawaf
                    break;
                case 3:
                    // Abdulrahman
                    break;
                case 4:
                    // Abdulrahman
                    break;
                case 5:{ 
                    System.out.print("1. Rider or 2. Driver? ");
                    int type = input.nextInt();

                    if (type != 1 && type != 2) {
                        input.nextLine();
                        System.out.println("Invalid option.");
                        break;
                    }

                    System.out.print("Enter the ID: ");
                    int id = input.nextInt();
                    input.nextLine();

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
                case 6:
                    // Nawaf
                    break;
                case 7:
                    // Abdulrahman
                    break;
                case 8:
                    // Nawaf
                    break;
                case 9:
                    // Nawaf
                    break;
                case 10: {
                    System.out.print("1. Private or 2. Shared? ");
                    int type = input.nextInt();
                    input.nextLine();

                    if (type != 1 && type != 2) {
                        System.out.println("Invalid option.");
                        break;
                    }

                    System.out.print("Enter the pickup location: ");
                    String pickupLocation = input.nextLine();

                    System.out.print("Enter the drop-off location: ");
                    String dropoffLocation = input.nextLine();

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
                    int driverId = input.nextInt();
                    input.nextLine();

                    int rideId;
                    if (type == 1) {
                        System.out.print("Enter the rider ID: ");
                        int riderId = input.nextInt();
                        input.nextLine();

                        rideId = system.schedulePrivateRide(
                                pickupLocation, dropoffLocation, timeSlot, riderId, driverId);
                    } else {
                        System.out.print("How many riders? ");
                        int count = input.nextInt();
                        input.nextLine();

                        if (count < 2) {
                            System.out.println("A shared ride needs at least two riders.");
                            break;
                        }

                        int[] riderIds = new int[count];
                        for (int i = 0; i < riderIds.length; i++) {
                            System.out.print("Enter rider " + (i + 1) + " ID: ");
                            riderIds[i] = input.nextInt();
                            input.nextLine();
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
                    int rideId = input.nextInt();
                    input.nextLine();

                    if (system.cancelRide(rideId)) {
                        System.out.println("Ride cancelled.");
                    } else {
                        System.out.println("Ride not found.");
                    }
                    break;
                }
                case 12:
                    // Abdulrahman
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
