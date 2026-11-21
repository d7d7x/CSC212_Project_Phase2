/*
 * Owner: Mohammed Saud Altamimi
 * Participants are kept in a BST<Integer, IRider> keyed by rider ID.
 */
public class SharedRide extends Ride implements ISharedRide {
    private final BST<Integer, IRider> participants;

    public SharedRide(int rideId, String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, IDriver driver) {
        super(rideId, pickupLocation, dropoffLocation, timeSlot, driver);
        this.participants = new BST<>();
    }

    @Override
    public LinkedList<IRider> getParticipants() {
        return participants.inOrder();
    }

    @Override
    public boolean addParticipant(IRider rider) {
        return rider != null && participants.insert(rider.getId(), rider);
    }

    @Override
    public boolean removeParticipantById(int riderId) {
        return participants.removeKey(riderId);
    }

    @Override
    public boolean isEmpty() {
        return participants.empty();
    }

    @Override
    public boolean hasRider(int riderId) {
        return participants.findKey(riderId);
    }
}
