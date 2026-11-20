/*
 * Owner: Mohammed Saud Altamimi
 * Participants are kept in a BST<Integer, IRider> keyed by rider ID.
 */
public class SharedRide extends Ride implements ISharedRide {

    // TODO (Mohammed Saud Altamimi): participants BST

    public SharedRide(int rideId, String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, IDriver driver) {
        super(rideId, pickupLocation, dropoffLocation, timeSlot, driver);
        // TODO (Mohammed Saud Altamimi)
    }

    @Override
    public LinkedList<IRider> getParticipants() {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public boolean addParticipant(IRider rider) {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public boolean removeParticipantById(int riderId) {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public boolean hasRider(int riderId) {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }
}
