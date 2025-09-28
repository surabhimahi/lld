package ParkingLot;


import java.util.*;

public class Level {
    private final int levelNumber;
    private final List<ParkingSlot> slots;

    public Level(int levelNumber, List<ParkingSlot> slots) {
        this.levelNumber = levelNumber;
        this.slots = slots;
    }

    public Optional<ParkingSlot> findAvailableSlot(Vehicle v) {
        return slots.stream()
                    .filter(s -> s.isAvailable() && s.canFit(v))
                    .findFirst();
    }

    public String getAvailabilitySummary() {
        long free = slots.stream().filter(ParkingSlot::isAvailable).count();
        return "Level " + levelNumber + ": " + free + "/" + slots.size() + " slots free";
    }
}
