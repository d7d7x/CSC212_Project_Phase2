/*
 * Owner: Abdulrahman Aldawood
 * New constructor order: (id, name, email, phoneNumber, homeCity). No setters, compare by ID.
 */
public class Rider extends Person implements IRider {

    // TODO (Abdulrahman Aldawood): fields email, homeCity

    public Rider(int id, String name, String email, String phoneNumber, String homeCity) {
        super(id, name, phoneNumber);
        // TODO (Abdulrahman Aldawood)
    }

    @Override
    public String getEmail() {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public String getHomeCity() {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    @Override
    public int compareTo(IRider other) {
        throw new UnsupportedOperationException("TODO: Abdulrahman Aldawood");
    }

    // TODO (Abdulrahman Aldawood): toString()
}
