/*
 * Shared file. The owner of each method is written above it.
 *   Abdulrahman Aldawood: skeleton, 9 index fields, BST-inside-BST helpers, riders
 *   Nawaf bin Jurayyan: drivers, loading drivers and rides, ride listings, statistics
 *   Mohammed Saud Altamimi: scheduling, cancelRide + deleteRide, getSharedRideParticipants
 * This class never prints. All input and output is in Main.
 */

import java.io.*;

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

    // ======================= Abdulrahman Aldawood =======================
@Override
public int loadRidersFromCSV(String ridersFilePath) {
    BufferedReader br;
    try {
        br = new BufferedReader(new FileReader(ridersFilePath));
    } catch (Exception e) {
        return -1;
    }

    int count = 0;
    try {
        String line = br.readLine();
        while (line != null) {
            try {
                String[] p = line.split(",");
                int id = Integer.parseInt(p[0].trim());
                String name = p[1].trim(); // "  Ali  ".trim() become "Ali"
                String email = p[2].trim();
                String phone = p[3].trim();
                String city = p[4].trim();

                if (addRider(new Rider(id, name, email, phone, city)))
                    count++;
            } catch (Exception e) {
            }
            line = br.readLine();
        }
        br.close();
    } catch (Exception e) {
    }
    return count;
}

@Override
public boolean addRider(IRider rider) {
    if (rider == null || ridersById.findKey(rider.getId()))
        return false;
    ridersById.insert(rider.getId(), rider);
    addToInnerBST(ridersByName, rider.getName(), rider.getId(), rider);
    addToInnerBST(ridersByHomeCity, rider.getHomeCity(), rider.getId(), rider);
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
        // TODO (Abdulrahman Aldawood)
        return false;
    }

@Override
public LinkedList<IRide> searchRidesByRiderName(String riderName) {
    IBST<Integer, IRide> temp = new BST<Integer, IRide>();
    LinkedList<IRider> riders = searchRidersByName(riderName);

    if (riders.empty())
        return new LinkedList<IRide>();

    riders.findFirst();
    while (true) {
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
        return 0;
    }

    @Override
    public int loadRidesFromCSV(String ridesFilePath) {
        // TODO (Nawaf bin Jurayyan)
        return 0;
    }

    @Override
    public boolean addDriver(IDriver driver) {
        // TODO (Nawaf bin Jurayyan)
        return false;
    }

    @Override
    public IDriver searchDriverById(int driverId) {
        // TODO (Nawaf bin Jurayyan)
        return null;
    }

    @Override
    public LinkedList<IDriver> searchDriversByVehicleType(VehicleType vehicleType) {
        // TODO (Nawaf bin Jurayyan)
        return null;
    }

    @Override
    public LinkedList<IDriver> getAllDrivers() {
        // TODO (Nawaf bin Jurayyan)
        return null;
    }

    @Override
    public boolean removeDriver(int driverId) {
        // TODO (Nawaf bin Jurayyan)
        return false;
    }

    @Override
    public LinkedList<IDriver> findAvailableDrivers(ITimeSlot timeSlot, VehicleType vehicleType) {
        // TODO (Nawaf bin Jurayyan)
        return null;
    }

    @Override
    public LinkedList<IRide> searchRidesByPickupLocation(String pickupLocation) {
        // TODO (Nawaf bin Jurayyan)
        return null;
    }

    @Override
    public LinkedList<IRide> getAllRidesAlphabetically() {
        // TODO (Nawaf bin Jurayyan)
        return null;
    }

    @Override
    public LinkedList<IRide> searchRidesByPickupTimeRange(IDateTime from, IDateTime to) {
        // TODO (Nawaf bin Jurayyan)
        return null;
    }

    @Override
    public int nbKeyCompRiderById(int riderId) {
        // TODO (Nawaf bin Jurayyan)
        return 0;
    }

    @Override
    public int indexSize(IndexName index) {
        // TODO (Nawaf bin Jurayyan)
        return 0;
    }

    @Override
    public int indexHeight(IndexName index) {
        // TODO (Nawaf bin Jurayyan)
        return 0;
    }

    // ======================= Mohammed Saud Altamimi =======================
        @Override
        public int schedulePrivateRide(String pickupLocation, String dropoffLocation,   ITimeSlot timeSlot, int riderId, int driverId) {
            if (timeSlot == null) {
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
        if (timeSlot == null || riderIds == null || riderIds.length < 2) {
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
