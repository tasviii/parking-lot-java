class Car extends Vehicle {
    public Car(String licensePlate, long entryTime) {
        super(licensePlate, entryTime);
    }
    public int getRate() { return 40; }
    public String getType() { return "Car"; }
}

