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
        // TODO (Mohammed Saud Altamimi)
        return null;
    }

    @Override
    public boolean addParticipant(IRider rider) {
        // TODO (Mohammed Saud Altamimi)
        return false;
    }

    @Override
    public boolean removeParticipantById(int riderId) {
        // TODO (Mohammed Saud Altamimi)
        return false;
    }

    @Override
    public boolean isEmpty() {
        // TODO (Mohammed Saud Altamimi)
        return false;
    }

    @Override
    public boolean hasRider(int riderId) {
        // TODO (Mohammed Saud Altamimi)
        return false;
    }
}
