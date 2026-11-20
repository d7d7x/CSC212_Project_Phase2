/*
 * Owner: Abdulrahman Aldawood
 * Creates schedule = new BST<ITimeSlot, IRide>(). Keep setPhoneNumber (10 digits);
 * remove setName and getRideHistory from Phase 1.
 */
public abstract class Person implements IPerson {

    // TODO (Abdulrahman Aldawood): fields id, name, phoneNumber, schedule

    public Person(int id, String name, String phoneNumber) {
        // TODO (Abdulrahman Aldawood)
    }

    @Override
    public int getId() {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public String getPhoneNumber() {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public void setPhoneNumber(String phoneNumber) {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public IBST<ITimeSlot, IRide> getSchedule() {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }
}
