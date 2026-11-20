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
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public String getPickupLocation() {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public String getDropoffLocation() {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public ITimeSlot getTimeSlot() {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public IDriver getDriver() {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public int compareTo(IRide other) {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    // TODO (Mohammed Saud Altamimi): toString()
}
