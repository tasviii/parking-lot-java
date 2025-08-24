import java.util.Scanner;

class UnparkTask implements Runnable {
    private ParkingLot lot;
    private String plate;

    public UnparkTask(ParkingLot lot, String plate) {
        this.lot = lot;
        this.plate = plate;
    }

    @Override
    public void run() {
        long exitTime = System.currentTimeMillis() / 1000;
        Vehicle vehicle = lot.unparkVehicle(plate, exitTime);
        if (vehicle != null) {
            new PaymentProcessor().paymentChoice(vehicle, new Scanner(System.in));
        }
    }
}
