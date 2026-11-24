public abstract class Person implements IPerson {

    private int id;
    private String name;
    private String phoneNumber;
    private BST<ITimeSlot, IRide> schedule;

    public Person(int id, String name, String phoneNumber) {
        setId( id);
        setName( name);
        setPhoneNumber( phoneNumber);
        schedule = new BST<ITimeSlot, IRide>();

    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public void setPhoneNumber(String phoneNumber) {
        // [] this is for the range and {} for the len
        if(phoneNumber == null || !phoneNumber.matches("[0-9]{10}")) 
            throw new IllegalArgumentException("Phone number must be exactly 10 digits");
        this.phoneNumber = phoneNumber;
    }
    @Override
    public IBST<ITimeSlot, IRide> getSchedule() {
        return schedule;
    }
    // ID and name are BST keys, so they are private and set only by the constructor
    private void setId(int id){
        this.id = id;
    }
    private void setName(String name){
        this.name = name;
    }
}
