/*
 * Owner: Nawaf bin Jurayyan
 * Plate must match [A-Z]{3}[0-9]{4} and type must not be null, otherwise
 * IllegalArgumentException. No plate/type setters, compare by ID.
 */
public class Driver extends Person implements IDriver {

    // TODO (Nawaf bin Jurayyan): fields vehiclePlate, vehicleType

    private String vehiclePlate;
    private VehicleType vehicleType;

    public Driver(int id, String name, String phoneNumber, String vehiclePlate, VehicleType vehicleType) {
        super(id, name, phoneNumber);
        // TODO (Nawaf bin Jurayyan)
           
        setVehiclePlate(vehiclePlate);
         setVehicleType(vehicleType);
    }
    
  
    // Plate and type are BST keys, so these setters are private and used only by the constructor
    private void setVehiclePlate(String vehiclePlate){
    if(vehiclePlate == null ||! vehiclePlate.matches("[A-Z]{3}[0-9]{4}")){
        throw new  IllegalArgumentException("Plate must contain 3 uppercase letters followed by 4 digits.");}

        this.vehiclePlate = vehiclePlate;}

    @Override
    public String getVehiclePlate() {
        // TODO (Nawaf bin Jurayyan)
          return vehiclePlate;
    }
    
    private void setVehicleType(VehicleType vehicleType) {
        if(vehicleType == null){
            throw new IllegalArgumentException("Vehicle type cannot be null");
            }
        this.vehicleType = vehicleType;      

    }

    @Override
    public VehicleType getVehicleType() {
        // TODO (Nawaf bin Jurayyan)
        return vehicleType;
    }

    @Override
    public int compareTo(IDriver other) {
        // TODO (Nawaf bin Jurayyan)
          return  Integer.compare(getId(), other.getId());
    }
    

    // TODO (Nawaf bin Jurayyan): toString()
    public String toString() {
        return "Driver ID: " + getId() + ", Name: " + getName()+ ", Phone: " + getPhoneNumber()
             + ", Plate: " + vehiclePlate + ", Vehicle type: " + vehicleType;
    }
}
