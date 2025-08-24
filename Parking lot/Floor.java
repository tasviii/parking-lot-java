class Floor {
    private ParkingSpot[] spots;
    private String type;

    public Floor(int capacity, String type) {
        this.type = type;
        spots = new ParkingSpot[capacity];
        for (int i = 0; i < capacity; i++) {
            spots[i] = new ParkingSpot();
        }
    }

    public synchronized boolean parkVehicle(Vehicle vehicle) {
        if (!vehicle.getType().equalsIgnoreCase(type)) {
            System.out.println("Wrong floor for vehicle type.");
            return false;
        }
        for (int i = 0; i < spots.length; i++) {
            if (spots[i].isEmpty()) {
                spots[i].park(vehicle);
                System.out.println("\n+-----------------------------+");
                System.out.println("|  Vehicle Parked Successfully |");
                System.out.println("+-----------------------------+");
                System.out.println("| Type        : " + vehicle.getType());
                System.out.println("| Plate       : " + vehicle.getLicensePlate());
                System.out.println("| Slot Number : " + (i + 1));
                System.out.println("| Entry Time  : " + Main.formatTime(vehicle.getEntryTime()));
                System.out.println("+-----------------------------+\n");
                return true;
            }
        }
        System.out.println("No available " + type + " spots.");
        return false;
    }

    public synchronized Vehicle unparkVehicle(String licensePlate, long exitTime) {
        for (int i = 0; i < spots.length; i++) {
            Vehicle v = spots[i].getVehicle();
            if (v != null && v.getLicensePlate().equalsIgnoreCase(licensePlate)) {
                v.setExitTime(exitTime);
                int fee = v.calculateFee();
                long duration = exitTime - v.getEntryTime();

                System.out.println("\n+-----------------------------+");
                System.out.println("| Vehicle Exit Bill           |");
                System.out.println("+-----------------------------+");
                System.out.println("| Type        : " + v.getType());
                System.out.println("| Plate       : " + v.getLicensePlate());
                System.out.println("| Slot Number : " + (i + 1));
                System.out.println("| Entry Time  : " + Main.formatTime(v.getEntryTime()));
                System.out.println("| Exit Time   : " + Main.formatTime(exitTime));
                System.out.println("| Time Elapsed: " + duration + " seconds");
                System.out.println("| Fee         : Rs. " + fee);
                System.out.println("+-----------------------------+\n");

                spots[i].unpark();
                return v;
            }
        }
        return null;
    }

    public boolean searchVehicle(String licensePlate) {
        for (int i = 0; i < spots.length; i++) {
            Vehicle v = spots[i].getVehicle();
            if (v != null && v.getLicensePlate().equalsIgnoreCase(licensePlate)) {
                System.out.println("\n+-----------------------------+");
                System.out.println("| Vehicle Found               |");
                System.out.println("+-----------------------------+");
                System.out.println("| Type        : " + v.getType());
                System.out.println("| Plate       : " + v.getLicensePlate());
                System.out.println("| Slot Number : " + (i + 1));
                System.out.println("| Entry Time  : " + Main.formatTime(v.getEntryTime()));
                System.out.println("+-----------------------------+\n");
                return true;
            }
        }
        return false;
    }

    public void displayStatus() {
        int occupied = 0;
        for (ParkingSpot spot : spots) {
            if (!spot.isEmpty()) occupied++;
        }
        int free = spots.length - occupied;

        System.out.println("\n+-----------------------------+");
        System.out.println("| " + type + " Floor Status");
        System.out.println("+-----------------------------+");
        System.out.println("| Total Spots  : " + spots.length);
        System.out.println("| Occupied     : " + occupied);
        System.out.println("| Free         : " + free);
        System.out.println("+-----------------------------+\n");
    }
}
