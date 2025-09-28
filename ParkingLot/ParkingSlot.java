package ParkingLot;

public class ParkingSlot {
    private final String id;
    private final SlotSize size;
    private Vehicle currentVehicle;

    public ParkingSlot(String id, SlotSize size) {
        this.id = id;
        this.size = size;
    }

    public boolean isAvailable() { return currentVehicle == null; }

    public boolean canFit(Vehicle v) {
        return switch (v.getType()) {
            case BIKE -> true;
            case CAR  -> size != SlotSize.SMALL;
            case TRUCK -> size == SlotSize.LARGE;
        };
    }

    public void park(Vehicle v) {
        if (!isAvailable() || !canFit(v))
            throw new IllegalStateException("Slot not available or wrong size");
        currentVehicle = v;
    }

    public Vehicle removeVehicle() {
        Vehicle v = currentVehicle;
        currentVehicle = null;
        return v;
    }

    public String getId() { return id; }
    public SlotSize getSize() { return size; }
}

enum SlotSize { SMALL, MEDIUM, LARGE }