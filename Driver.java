/*
 * owner: nawaf bin jurayyan
 * plate must match [a-z]{3}[0-9]{4} and type must not be null otherwise
 * illegalargumentexception no plate/type setters compare by id
 */
public class Driver extends Person implements IDriver {

    // fields vehicle plate and vehicle type

    private String vehiclePlate;
    private VehicleType vehicleType;

    public Driver(int id, String name, String phoneNumber, String vehiclePlate, VehicleType vehicleType) {
        super(id, name, phoneNumber);
           
        setVehiclePlate(vehiclePlate);
         setVehicleType(vehicleType);
    }
    
  
    // plate and type are bst keys so these setters are private and used only by the constructor
    private void setVehiclePlate(String vehiclePlate){
    if(vehiclePlate == null ||! vehiclePlate.matches("[A-Z]{3}[0-9]{4}")){
        throw new  IllegalArgumentException("Plate must contain 3 uppercase letters followed by 4 digits.");}

        this.vehiclePlate = vehiclePlate;}

    @Override
    public String getVehiclePlate() {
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
        return vehicleType;
    }

    @Override
    public int compareTo(IDriver other) {
          return  Integer.compare(getId(), other.getId());
    }
    

    public String toString() {
        return "Driver ID: " + getId() + ", Name: " + getName()+ ", Phone: " + getPhoneNumber()
             + ", Plate: " + vehiclePlate + ", Vehicle type: " + vehicleType;
    }
}
