class ParkingLot {
    private Floor bikeFloor;
    private Floor carFloor;

    public ParkingLot() {
        bikeFloor = new Floor(10, "Bike");
        carFloor = new Floor(20, "Car");
    }

    public synchronized void parkVehicle(Vehicle vehicle) {
        if (vehicle instanceof Bike) {
            bikeFloor.parkVehicle(vehicle);
        } else if (vehicle instanceof Car) {
            carFloor.parkVehicle(vehicle);
        } else {
            System.out.println("Unknown vehicle type.");
        }
    }

    public synchronized Vehicle unparkVehicle(String licensePlate, long exitTime) {
        Vehicle vehicle = bikeFloor.unparkVehicle(licensePlate, exitTime);
        if (vehicle == null) {
            vehicle = carFloor.unparkVehicle(licensePlate, exitTime);
        }
        if (vehicle == null) {
            System.out.println("\nNo vehicles currently parked with plate: " + licensePlate + "\n");
        }
        return vehicle;
    }

    public void searchVehicle(String licensePlate) {
        if (!bikeFloor.searchVehicle(licensePlate)) {
            if (!carFloor.searchVehicle(licensePlate)) {
                System.out.println("\nVehicle not found: " + licensePlate + "\n");
            }
        }
    }

    public void displayStatus() {
        bikeFloor.displayStatus();
        carFloor.displayStatus();
    }
}
