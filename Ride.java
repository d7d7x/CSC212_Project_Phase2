/*
 * Owner: Mohammed Saud Altamimi
 * All fields final, no setters, compare by ride ID, toString includes the ride ID.
 */
public abstract class Ride implements IRide {

    // TODO (Mohammed Saud Altamimi): final fields rideId, pickupLocation, dropoffLocation, timeSlot, driver

    public Ride(int rideId, String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, IDriver driver) {
        // TODO (Mohammed Saud Altamimi)
    }

    @Override
    public int getRideId() {
        // TODO (Mohammed Saud Altamimi)
        return 0;
    }

    @Override
    public String getPickupLocation() {
        // TODO (Mohammed Saud Altamimi)
        return null;
    }

    @Override
    public String getDropoffLocation() {
        // TODO (Mohammed Saud Altamimi)
        return null;
    }

    @Override
    public ITimeSlot getTimeSlot() {
        // TODO (Mohammed Saud Altamimi)
        return null;
    }

    @Override
    public IDriver getDriver() {
        // TODO (Mohammed Saud Altamimi)
        return null;
    }

    @Override
    public int compareTo(IRide other) {
        // TODO (Mohammed Saud Altamimi)
        return 0;
    }

    // TODO (Mohammed Saud Altamimi): toString()
}
