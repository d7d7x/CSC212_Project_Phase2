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
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public boolean addRider(IRider rider) {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public IRider searchRiderById(int riderId) {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public LinkedList<IRider> searchRidersByName(String fullName) {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public LinkedList<IRider> searchRidersByHomeCity(String homeCity) {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public LinkedList<IRider> getAllRiders() {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public boolean removeRider(int riderId) {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public LinkedList<IRide> searchRidesByRiderName(String riderName) {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    // ======================= Nawaf bin Jurayyan =======================
    @Override
    public int loadDriversFromCSV(String driversFilePath) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public int loadRidesFromCSV(String ridesFilePath) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public boolean addDriver(IDriver driver) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public IDriver searchDriverById(int driverId) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public LinkedList<IDriver> searchDriversByVehicleType(VehicleType vehicleType) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public LinkedList<IDriver> getAllDrivers() {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public boolean removeDriver(int driverId) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public LinkedList<IDriver> findAvailableDrivers(ITimeSlot timeSlot, VehicleType vehicleType) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public LinkedList<IRide> searchRidesByPickupLocation(String pickupLocation) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public LinkedList<IRide> getAllRidesAlphabetically() {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public LinkedList<IRide> searchRidesByPickupTimeRange(IDateTime from, IDateTime to) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public int nbKeyCompRiderById(int riderId) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public int indexSize(IndexName index) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public int indexHeight(IndexName index) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    // ======================= Mohammed Saud Altamimi =======================
    @Override
    public int schedulePrivateRide(String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, int riderId, int driverId) {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public int scheduleSharedRide(String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, int[] riderIds, int driverId) {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public boolean cancelRide(int rideId) {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public LinkedList<IRider> getSharedRideParticipants(int rideId) {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }
}
