/*
 * Owner: Mohammed Saud Altamimi
 */
public class TimeSlot implements ITimeSlot {

    // TODO (Mohammed Saud Altamimi): fields

    // Throws IllegalArgumentException unless start.compareTo(end) < 0.
    public TimeSlot(IDateTime start, IDateTime end) {
        // TODO (Mohammed Saud Altamimi)
    }

    @Override
    public IDateTime getStart() {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public IDateTime getEnd() {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    @Override
    public int compareTo(ITimeSlot other) {
        throw new UnsupportedOperationException("TODO: Mohammed Saud Altamimi");
    }

    // TODO (Mohammed Saud Altamimi): toString() as "MM/DD/YYYY HH:MM - MM/DD/YYYY HH:MM"
}
