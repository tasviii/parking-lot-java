class ParkingSpot {
    private Vehicle vehicle;

    public boolean isEmpty() { return vehicle == null; }
    public void park(Vehicle vehicle) { this.vehicle = vehicle; }
    public void unpark() { this.vehicle = null; }
    public Vehicle getVehicle() { return vehicle; }
}
