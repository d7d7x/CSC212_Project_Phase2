/*
 * Owner: Mohammed Saud Altamimi
 */
public class PrivateRide extends Ride implements IPrivateRide {

    // TODO (Mohammed Saud Altamimi): rider field

    public PrivateRide(int rideId, String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, IRider rider, IDriver driver) {
        super(rideId, pickupLocation, dropoffLocation, timeSlot, driver);
        // TODO (Mohammed Saud Altamimi)
    }

    @Override
    public IRider getRider() {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public boolean hasRider(int riderId) {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }
}
