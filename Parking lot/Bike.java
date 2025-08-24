class Bike extends Vehicle {
    public Bike(String licensePlate, long entryTime) {
        super(licensePlate, entryTime);
    }
    public int getRate() { return 20; }
    public String getType() { return "Bike"; }
}
