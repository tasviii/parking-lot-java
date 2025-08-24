abstract class Vehicle {
    private String licensePlate;
    private long entryTime;
    private long exitTime;

    public Vehicle(String licensePlate, long entryTime) {
        this.licensePlate = licensePlate;
        this.entryTime = entryTime;
    }

    public String getLicensePlate() { return licensePlate; }
    public long getEntryTime() { return entryTime; }
    public long getExitTime() { return exitTime; }
    public void setExitTime(long exitTime) { this.exitTime = exitTime; }

    public abstract int getRate();
    public abstract String getType();

    public int calculateFee() {
        if (exitTime <= entryTime) return 0;
        long duration = exitTime - entryTime;
        long hours = duration / 3600;
        if (duration % 3600 != 0) hours++; // round up
        return (int) hours * getRate();
    }
}
