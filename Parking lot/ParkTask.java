class ParkTask implements Runnable {
    private ParkingLot lot;
    private Vehicle vehicle;

    public ParkTask(ParkingLot lot, Vehicle vehicle) {
        this.lot = lot;
        this.vehicle = vehicle;
    }

    @Override
    public void run() {
        lot.parkVehicle(vehicle);
    }
}
