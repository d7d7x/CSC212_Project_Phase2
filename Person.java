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
        // TODO (Abdulrahman Aldawood)
        return 0;
    }

    @Override
    public String getName() {
        // TODO (Abdulrahman Aldawood)
        return null;
    }

    @Override
    public String getPhoneNumber() {
        // TODO (Abdulrahman Aldawood)
        return null;
    }

    @Override
    public void setPhoneNumber(String phoneNumber) {
        // TODO (Abdulrahman Aldawood)
    }

    @Override
    public IBST<ITimeSlot, IRide> getSchedule() {
        // TODO (Abdulrahman Aldawood)
        return null;
    }
}
