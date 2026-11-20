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
        // TODO (Mohammed Saud Altamimi)
        return null;
    }

    @Override
    public IDateTime getEnd() {
        // TODO (Mohammed Saud Altamimi)
        return null;
    }

    @Override
    public int compareTo(ITimeSlot other) {
        // TODO (Mohammed Saud Altamimi)
        return 0;
    }

    // TODO (Mohammed Saud Altamimi): toString() as "MM/DD/YYYY HH:MM - MM/DD/YYYY HH:MM"
}
