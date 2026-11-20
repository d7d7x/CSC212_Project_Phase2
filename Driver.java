/*
 * Owner: Nawaf bin Jurayyan
 * Plate must match [A-Z]{3}[0-9]{4} and type must not be null, otherwise
 * IllegalArgumentException. No plate/type setters, compare by ID.
 */
public class Driver extends Person implements IDriver {

    // TODO (Nawaf bin Jurayyan): fields vehiclePlate, vehicleType

    public Driver(int id, String name, String phoneNumber, String vehiclePlate, VehicleType vehicleType) {
        super(id, name, phoneNumber);
        // TODO (Nawaf bin Jurayyan)
    }

    @Override
    public String getVehiclePlate() {
        // TODO (Nawaf bin Jurayyan)
        return null;
    }

    @Override
    public VehicleType getVehicleType() {
        // TODO (Nawaf bin Jurayyan)
        return null;
    }

    @Override
    public int compareTo(IDriver other) {
        // TODO (Nawaf bin Jurayyan)
        return 0;
    }

    // TODO (Nawaf bin Jurayyan): toString()
}
