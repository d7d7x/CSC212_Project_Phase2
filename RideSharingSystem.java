/*
 * Shared file. The owner of each method is written above it.
 *   Abdulrahman Aldawood: skeleton, 9 index fields, BST-inside-BST helpers, riders
 *   Nawaf bin Jurayyan: drivers, loading drivers and rides, ride listings, statistics
 *   Mohammed Saud Altamimi: scheduling, cancelRide + deleteRide, getSharedRideParticipants
 * This class never prints. All input and output is in Main.
 */
public class RideSharingSystem implements IRideSharingSystem {

    // TODO (Abdulrahman Aldawood): the 9 index fields exactly as in Section 2.3 of the spec
    private int nextRideId = 1;

    // TODO (Abdulrahman Aldawood): private helper to add a value to an inner BST (create it if the outer key is new)
    // TODO (Abdulrahman Aldawood): private helper to remove a value from an inner BST (remove the outer key if it becomes empty)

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
        // TODO (Abdulrahman Aldawood)
        return 0;
    }

    @Override
    public boolean addRider(IRider rider) {
        // TODO (Abdulrahman Aldawood)
        return false;
    }

    @Override
    public IRider searchRiderById(int riderId) {
        // TODO (Abdulrahman Aldawood)
        return null;
    }

    @Override
    public LinkedList<IRider> searchRidersByName(String fullName) {
        // TODO (Abdulrahman Aldawood)
        return null;
    }

    @Override
    public LinkedList<IRider> searchRidersByHomeCity(String homeCity) {
        // TODO (Abdulrahman Aldawood)
        return null;
    }

    @Override
    public LinkedList<IRider> getAllRiders() {
        // TODO (Abdulrahman Aldawood)
        return null;
    }

    @Override
    public boolean removeRider(int riderId) {
        // TODO (Abdulrahman Aldawood)
        return false;
    }

    @Override
    public LinkedList<IRide> searchRidesByRiderName(String riderName) {
        // TODO (Abdulrahman Aldawood)
        return null;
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
