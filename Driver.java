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
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public VehicleType getVehicleType() {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    @Override
    public int compareTo(IDriver other) {
        throw new UnsupportedOperationException("TODO: Nawaf bin Jurayyan");
    }

    // TODO (Nawaf bin Jurayyan): toString()
}
