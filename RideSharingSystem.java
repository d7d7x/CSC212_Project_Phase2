/*
 * Shared file. The owner of each method is written above it.
 *   Abdulrahman Aldawood: skeleton, 9 index fields, BST-inside-BST helpers, riders
 *   Nawaf bin Jurayyan: drivers, loading drivers and rides, ride listings, statistics
 *   Mohammed Saud Altamimi: scheduling, cancelRide + deleteRide, getSharedRideParticipants
 * This class never prints. All input and output is in Main.
 */
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

public class RideSharingSystem implements IRideSharingSystem {

// Riders
private IBST<Integer, IRider> ridersById = new BST<Integer, IRider>();
private IBST<String, IBST<Integer, IRider>> ridersByName = new BST<String, IBST<Integer, IRider>>();
private IBST<String, IBST<Integer, IRider>> ridersByHomeCity = new BST<String, IBST<Integer, IRider>>();

// Drivers
private IBST<Integer, IDriver> driversById = new BST<Integer, IDriver>();
private IBST<String, IDriver> driversByPlate = new BST<String, IDriver>();
private IBST<VehicleType, IBST<Integer, IDriver>> driversByVehicleType = new BST<VehicleType, IBST<Integer, IDriver>>();

// Rides
private IBST<Integer, IRide> ridesById = new BST<Integer, IRide>();
private IBST<String, IBST<Integer, IRide>> ridesByPickupLocation = new BST<String, IBST<Integer, IRide>>();
private IBST<IDateTime, IBST<Integer, IRide>> ridesByPickupTime = new BST<IDateTime, IBST<Integer, IRide>>();  

private int nextRideId = 1;

    private <K extends Comparable<K>, V> void addToInnerBST(IBST<K, IBST<Integer, V>> index, K outerKey, int id, V value) {
      if(index.findKey(outerKey)){
        index.retrieve().insert( id, value);
      }
      else{
        IBST<Integer,V> inner = new BST<Integer,V>();
        inner.insert(id, value);
        index.insert(outerKey, inner);
      }
    }

    private <K extends Comparable<K>, V> void removeFromInnerBST(IBST<K, IBST<Integer, V>> index, K outerKey, int id) {
      if(!index.findKey(outerKey))
        return;
      IBST<Integer,V> inner = index.retrieve();
      inner.removeKey(id);
      if(inner.empty())
        index.removeKey(outerKey);
    }

    // TODO (Mohammed Saud Altamimi): private void deleteRide(IRide ride) - removes a ride from every index and schedule (deliver Nov 25)
    private void deleteRide(IRide ride) {
        int rideId = ride.getRideId();
        ITimeSlot timeSlot = ride.getTimeSlot();

        ridesById.removeKey(rideId);
        removeFromInnerBST(ridesByPickupLocation, ride.getPickupLocation(), rideId);
        removeFromInnerBST(ridesByPickupTime, timeSlot.getStart(), rideId);

        ride.getDriver().getSchedule().removeKey(timeSlot);

        if (ride instanceof IPrivateRide) {
            IPrivateRide privateRide = (IPrivateRide) ride;
            privateRide.getRider().getSchedule().removeKey(timeSlot);
        } else if (ride instanceof ISharedRide) {
            ISharedRide sharedRide = (ISharedRide) ride;
            LinkedList<IRider> riders = sharedRide.getParticipants();

            if (riders.empty()) {
                return;
            }

            riders.findFirst();
            while (true) {
                IRider rider = riders.retrieve();
                rider.getSchedule().removeKey(timeSlot);

                if (riders.last()) {
                    break;
                }
                riders.findNext();
            }
        }
    }

@Override
public int loadRidersFromCSV(String ridersFilePath) {
    if (ridersFilePath == null) {
        return -1;
    }

    int loaded = 0;

    try (Scanner file = new Scanner(new File(ridersFilePath))) {
        while (file.hasNextLine()) {
            String[] fields = file.nextLine().split(",", -1);

            if (fields.length != 5) {
                continue;
            }

            try {
                int id = Integer.parseInt(fields[0].trim());
                String name = fields[1].trim();
                String email = fields[2].trim();
                String phone = fields[3].trim();
                String city = fields[4].trim();

                Rider rider = new Rider(id, name, email, phone, city);

                if (addRider(rider)) {
                    loaded++;
                }
            } catch (IllegalArgumentException e) {
                // Skip this invalid record.
            }
        }
    } catch (FileNotFoundException e) {
        return -1;
    }

    return loaded;
}

@Override
public boolean addRider(IRider rider) {
    if (rider == null) {
        return false;
    }

    int id = rider.getId();
    String name = rider.getName();
    String city = rider.getHomeCity();

    // Validate before changing any index.
    if (name == null || city == null || ridersById.findKey(id)) {
        return false;
    }

    ridersById.insert(id, rider);
    addToInnerBST(ridersByName, name, id, rider);
    addToInnerBST(ridersByHomeCity, city, id, rider);

    return true;
}

    @Override
    public IRider searchRiderById(int riderId) {
        if(ridersById.findKey(riderId))
            return ridersById.retrieve();
        return null;
    }

    @Override
    public LinkedList<IRider> searchRidersByName(String fullName) {
        if(ridersByName.findKey(fullName))
            return ridersByName.retrieve().inOrder();
        return new LinkedList<>(); // not null because retrun type is linkedlist not single rider
    }

    @Override
    public LinkedList<IRider> searchRidersByHomeCity(String homeCity) {
        if(ridersByHomeCity.findKey(homeCity))
            return ridersByHomeCity.retrieve().inOrder();
        return new LinkedList<>();
    }

    @Override
    public LinkedList<IRider> getAllRiders() {
        return ridersById.inOrder();
    }

    @Override
    public boolean removeRider(int riderId) {
    if (!ridersById.findKey(riderId))
        return false;
    IRider rider = ridersById.retrieve();

    // handle every ride the rider booked
    LinkedList<IRide> rides = rider.getSchedule().inOrder();
    if (!rides.empty()) {
        rides.findFirst();
        while (true) {
            IRide ride = rides.retrieve();
            if (ride instanceof IPrivateRide) {
                deleteRide(ride); // private ride can't exist without its rider
            } else if (ride instanceof ISharedRide) {
                ISharedRide shared = (ISharedRide) ride;
                shared.removeParticipantById(riderId);
                rider.getSchedule().removeKey(ride.getTimeSlot());
                if (shared.isEmpty())
                    deleteRide(ride); // no riders left
            }
            if (rides.last()) break;
            rides.findNext();
        }
    }

    // remove the rider from the rider indexes
    ridersById.removeKey(riderId);
    removeFromInnerBST(ridersByName, rider.getName(), riderId);
    removeFromInnerBST(ridersByHomeCity, rider.getHomeCity(), riderId);
    return true;
}


@Override
public LinkedList<IRide> searchRidesByRiderName(String riderName) {
    IBST<Integer, IRide> temp = new BST<Integer, IRide>();
    LinkedList<IRider> riders = searchRidersByName(riderName);

    if (riders.empty())
        return new LinkedList<IRide>();

    riders.findFirst();
    while (true) {
        // make a LinkedList of the current riders booked rides also sorted by time slot
        LinkedList<IRide> rides = riders.retrieve().getSchedule().inOrder();
        if (!rides.empty()) {
            rides.findFirst();
            while (true) {
                IRide ride = rides.retrieve();
                temp.insert(ride.getRideId(), ride); // duplicate IDs are ignored
                if (rides.last()) break;
                rides.findNext();
            }
        }
        if (riders.last()) break;
        riders.findNext();
    }
    return temp.inOrder();
}

    // ======================= Nawaf bin Jurayyan =======================
    @Override
    public int loadDriversFromCSV(String driversFilePath) {
        // TODO (Nawaf bin Jurayyan)
        if (driversFilePath == null) {
        return -1;
    }

    int loaded = 0;

    try (Scanner file = new Scanner(new File(driversFilePath))) {
        while (file.hasNextLine()) {
            String[] fields = file.nextLine().split(",", -1);

            if (fields.length != 5) {
                continue;
            }

            try {
                int id = Integer.parseInt(fields[0].trim());
                String name = fields[1].trim();
                String phone = fields[2].trim();
                String plate = fields[3].trim();
                VehicleType type =
                    VehicleType.valueOf(fields[4].trim());

                Driver driver =
                    new Driver(id, name, phone, plate, type);

                if (addDriver(driver)) {
                    loaded++;
                }
            } catch (IllegalArgumentException e) {
                // Skip an invalid record.
            }
        }
    } catch (FileNotFoundException e) {
        return -1;
    }

    return loaded;
    }

    @Override
    public int loadRidesFromCSV(String ridesFilePath) {
        // TODO (Nawaf bin Jurayyan)
         if (ridesFilePath == null) {
        return -1;
    }

    int loaded = 0;

    try (Scanner file = new Scanner(new File(ridesFilePath))) {
        while (file.hasNextLine()) {
            String[] fields = file.nextLine().split(",", -1);

            if (fields.length != 7) {
                continue;
            }

            try {
                String type = fields[0].trim();
                String pickup = fields[1].trim();
                IDateTime start = parseCSVDateTime(fields[2]);
                IDateTime end = parseCSVDateTime(fields[3]);
                ITimeSlot slot = new TimeSlot(start, end);
                String dropoff = fields[4].trim();
                int driverId = Integer.parseInt(fields[5].trim());

                int rideId;

                if (type.equals("PRIVATE")) {
                    int riderId =
                        Integer.parseInt(fields[6].trim());

                    rideId = schedulePrivateRide(
                        pickup, dropoff, slot, riderId, driverId
                    );
                } else if (type.equals("SHARED")) {
                    String[] ids = fields[6].split(";", -1);
                    int[] riderIds = new int[ids.length];

                    for (int i = 0; i < ids.length; i++) {
                        riderIds[i] =
                            Integer.parseInt(ids[i].trim());
                    }

                    rideId = scheduleSharedRide(
                        pickup, dropoff, slot, riderIds, driverId
                    );
                } else {
                    continue;
                }

                if (rideId > 0) {
                    loaded++;
                }
            } catch (IllegalArgumentException e) {
                // Skip an invalid record or time slot.
            }
        }
    } catch (FileNotFoundException e) {
        return -1;
    }

    return loaded;
    }

   private IDateTime parseCSVDateTime(String text) {
    if (text == null) {
        throw new IllegalArgumentException("Date/time cannot be null");
    }

    String[] parts = text.trim().split("\\s+");

    if (parts.length != 2) {
        throw new IllegalArgumentException("Invalid date/time format");
    }

    String[] date = parts[0].split("/", -1);
    String[] time = parts[1].split(":", -1);

    if (date.length != 3 || time.length != 2) {
        throw new IllegalArgumentException("Invalid date/time format");
    }

    int month = Integer.parseInt(date[0]);
    int day = Integer.parseInt(date[1]);
    int year = Integer.parseInt(date[2]);
    int hour = Integer.parseInt(time[0]);
    int minute = Integer.parseInt(time[1]);

    // Checks numeric ranges, including month 1–12.
    IDateTime result = new DateTime(year, month, day, hour, minute);

    int[] daysInMonth = {
        31, 28, 31, 30, 31, 30,
        31, 31, 30, 31, 30, 31
    };

    boolean leapYear = year % 400 == 0
            || (year % 4 == 0 && year % 100 != 0);

    int maxDay = daysInMonth[month - 1];

    if (month == 2 && leapYear) {
        maxDay++;
    }

    if (day > maxDay) {
        throw new IllegalArgumentException("Invalid calendar date");
    }

    return result;
}


    @Override
    public boolean addDriver(IDriver driver) {
        // TODO (Nawaf bin Jurayyan)
         if (driver == null) {
        return false;
    }

    int id = driver.getId();
    String plate = driver.getVehiclePlate();

    // Check uniqueness before changing any index.
    if (driversById.findKey(id) ||
        driversByPlate.findKey(plate)) {
        return false;
    }

    driversById.insert(id, driver);
    driversByPlate.insert(plate, driver);

    addToInnerBST(
        driversByVehicleType,
        driver.getVehicleType(),
        id,
        driver
    );

    return true;
    }

    @Override
    public IDriver searchDriverById(int driverId) {
        // TODO (Nawaf bin Jurayyan)
        if (driversById.findKey(driverId)) {
            return driversById.retrieve();
        }
        return null;
    }

    @Override
    public LinkedList<IDriver> searchDriversByVehicleType(VehicleType vehicleType) {
        // TODO (Nawaf bin Jurayyan)
        if (driversByVehicleType.findKey(vehicleType)) {
            return driversByVehicleType.retrieve().inOrder();
        }
        return new LinkedList<IDriver>();
    }

    @Override
    public LinkedList<IDriver> getAllDrivers() {
        // TODO (Nawaf bin Jurayyan)
        if (driversById.empty()) {
            return new LinkedList<IDriver>();
        }
        return driversById.inOrder(); 

        
    }

    @Override
    public boolean removeDriver(int driverId) {
        // TODO (Nawaf bin Jurayyan)
        if (!driversById.findKey(driverId)) 
            return false;
     IDriver driver = driversById.retrieve();
    LinkedList<IRide> rides = driver.getSchedule().inOrder();

     
    if (!rides.empty()) {
        rides.findFirst();

        while (true) {
            deleteRide(rides.retrieve());

            if (rides.last()) {
                break;
            }

            rides.findNext();
        }
    }

    driversById.removeKey(driverId);
    driversByPlate.removeKey(driver.getVehiclePlate());

    removeFromInnerBST(
        driversByVehicleType,
        driver.getVehicleType(),
        driverId
    );

    return true;
}
    @Override
    public LinkedList<IDriver> findAvailableDrivers(ITimeSlot timeSlot, VehicleType vehicleType) {
        // TODO (Nawaf bin Jurayyan)
        LinkedList<IDriver> availableDrivers = new LinkedList<>();

        if (driversByVehicleType.findKey(vehicleType)) {
            LinkedList<IDriver> drivers = driversByVehicleType.retrieve().inOrder();

            if (!drivers.empty()) {
                drivers.findFirst();

                while (true) {
                    IDriver driver = drivers.retrieve();

                    if (!driver.getSchedule().findKey(timeSlot)) {
                        availableDrivers.insert(driver);
                    }

                    if (drivers.last()) {
                        break;
                    }

                    drivers.findNext();
        }
        }
        }
        return availableDrivers;
    }

    @Override
    public LinkedList<IRide> searchRidesByPickupLocation(String pickupLocation) {
        // TODO (Nawaf bin Jurayyan)
        if (ridesByPickupLocation.findKey(pickupLocation)) {
            return ridesByPickupLocation.retrieve().inOrder();
        }
        return new LinkedList<IRide>();
    }

    @Override
public LinkedList<IRide> getAllRidesAlphabetically() {
    return collectRides(ridesByPickupLocation.inOrder());
}

    @Override
public LinkedList<IRide> searchRidesByPickupTimeRange(
        IDateTime from, IDateTime to) {

    return collectRides(
        ridesByPickupTime.rangeSearch(from, to)
    );
}

private LinkedList<IRide> collectRides(
        LinkedList<IBST<Integer, IRide>> groups) {

    LinkedList<IRide> result = new LinkedList<>();

    if (groups.empty()) {
        return result;
    }

    groups.findFirst();

    while (true) {
        // Get this group's rides, sorted by ride ID.
        LinkedList<IRide> rides = groups.retrieve().inOrder();

        if (!rides.empty()) {
            rides.findFirst();

            while (true) {
                result.insert(rides.retrieve());

                if (rides.last()) {
                    break;
                }

                rides.findNext();
            }
        }

        if (groups.last()) {
            break;
        }

        groups.findNext();
    }

    return result;
}

    @Override
    public int nbKeyCompRiderById(int riderId) {
        // TODO (Nawaf bin Jurayyan)
      
    return ridersById.nbKeyComp(riderId);
}

    @Override
    public int indexSize(IndexName index) {
    switch (index) {
        case RIDERS_BY_ID:
            return ridersById.size();
        case RIDERS_BY_NAME:
            return ridersByName.size();
        case RIDERS_BY_HOME_CITY:
            return ridersByHomeCity.size();
        case DRIVERS_BY_ID:
            return driversById.size();
        case DRIVERS_BY_PLATE:
            return driversByPlate.size();
        case DRIVERS_BY_VEHICLE_TYPE:
            return driversByVehicleType.size();
        case RIDES_BY_ID:
            return ridesById.size();
        case RIDES_BY_PICKUP_LOCATION:
            return ridesByPickupLocation.size();
        case RIDES_BY_PICKUP_TIME:
            return ridesByPickupTime.size();
        default:
            throw new IllegalArgumentException("Invalid index name");
    }
}

@Override
public int indexHeight(IndexName index) {
    switch (index) {
        case RIDERS_BY_ID:
            return ridersById.height();
        case RIDERS_BY_NAME:
            return ridersByName.height();
        case RIDERS_BY_HOME_CITY:
            return ridersByHomeCity.height();
        case DRIVERS_BY_ID:
            return driversById.height();
        case DRIVERS_BY_PLATE:
            return driversByPlate.height();
        case DRIVERS_BY_VEHICLE_TYPE:
            return driversByVehicleType.height();
        case RIDES_BY_ID:
            return ridesById.height();
        case RIDES_BY_PICKUP_LOCATION:
            return ridesByPickupLocation.height();
        case RIDES_BY_PICKUP_TIME:
            return ridesByPickupTime.height();
        default:
            throw new IllegalArgumentException("Invalid index name");
    }
}

    // ======================= Mohammed Saud Altamimi =======================
        @Override
        public int schedulePrivateRide(String pickupLocation, String dropoffLocation,   ITimeSlot timeSlot, int riderId, int driverId) {
            // null keys cannot go into the indexes, so reject them before changing anything
            if (timeSlot == null || pickupLocation == null || dropoffLocation == null) {
            return -1;
        }

        IRider rider = searchRiderById(riderId);
        IDriver driver = searchDriverById(driverId);

        if (rider == null || driver == null) {
            return -1;
        }

        if (rider.getSchedule().findKey(timeSlot) || driver.getSchedule().findKey(timeSlot)) {
            return -1;
        }

        int rideId = nextRideId++;
        IRide ride = new PrivateRide(rideId, pickupLocation, dropoffLocation, timeSlot, rider, driver);

        ridesById.insert(rideId, ride);
        addToInnerBST(ridesByPickupLocation, pickupLocation, rideId, ride);
        addToInnerBST(ridesByPickupTime, timeSlot.getStart(), rideId, ride);

        rider.getSchedule().insert(timeSlot, ride);
        driver.getSchedule().insert(timeSlot, ride);

        return rideId;
    }

    @Override
    public int scheduleSharedRide(String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, int[] riderIds, int driverId) {
        // TODO (Mohammed Saud Altamimi)
        if (timeSlot == null || pickupLocation == null || dropoffLocation == null
                || riderIds == null || riderIds.length < 2) {
            return -1;
        }

        IDriver driver = searchDriverById(driverId);
        if (driver == null || driver.getSchedule().findKey(timeSlot)) {
            return -1;
        }

        BST<Integer, Integer> seenIds = new BST<>();

        for (int i = 0; i < riderIds.length; i++) {
            int riderId = riderIds[i];
            IRider rider = searchRiderById(riderId);

            if (rider == null || rider.getSchedule().findKey(timeSlot)) {
                return -1;
            }
            if (!seenIds.insert(riderId, riderId)) {
                return -1;
            }
        }

        int rideId = nextRideId++;
        SharedRide ride = new SharedRide( rideId, pickupLocation, dropoffLocation, timeSlot, driver);

        for (int i = 0; i < riderIds.length; i++) {
            IRider rider = searchRiderById(riderIds[i]);
            ride.addParticipant(rider);
            rider.getSchedule().insert(timeSlot, ride);
        }

        driver.getSchedule().insert(timeSlot, ride);
        ridesById.insert(rideId, ride);
        addToInnerBST(ridesByPickupLocation, pickupLocation, rideId, ride);
        addToInnerBST(ridesByPickupTime, timeSlot.getStart(), rideId, ride);

        return rideId;
    }

    @Override
    public boolean cancelRide(int rideId) {
        // TODO (Mohammed Saud Altamimi)
        if(!ridesById.findKey(rideId))
            return false;

        IRide ride=ridesById.retrieve();
        deleteRide(ride);
        return true;

    }

    @Override
    public LinkedList<IRider> getSharedRideParticipants(int rideId) {
        // TODO (Mohammed Saud Altamimi)
        LinkedList<IRider> l=new LinkedList<>();
        
        if(!ridesById.findKey(rideId))
            return l;

        IRide ride=ridesById.retrieve();
        if(ride instanceof ISharedRide){
            ISharedRide sharedRide = (ISharedRide) ride;
            return sharedRide.getParticipants();
        }
        return l;
    }
}
