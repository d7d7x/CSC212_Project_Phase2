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
        // TODO (Abdulrahman Aldawood)
        return null;
    }

    @Override
    public String getHomeCity() {
        // TODO (Abdulrahman Aldawood)
        return null;
    }

    @Override
    public int compareTo(IRider other) {
        // TODO (Abdulrahman Aldawood)
        return 0;
    }

    // TODO (Abdulrahman Aldawood): toString()
}
