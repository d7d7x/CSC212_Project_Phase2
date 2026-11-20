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
    public int schedulePrivateRide(String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, int riderId, int driverId) {
        // TODO (Mohammed Saud Altamimi)
        return 0;
    }

    @Override
    public int scheduleSharedRide(String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, int[] riderIds, int driverId) {
        // TODO (Mohammed Saud Altamimi)
        return 0;
    }

    @Override
    public boolean cancelRide(int rideId) {
        // TODO (Mohammed Saud Altamimi)
        return false;
    }

    @Override
    public LinkedList<IRider> getSharedRideParticipants(int rideId) {
        // TODO (Mohammed Saud Altamimi)
        return null;
    }
}
