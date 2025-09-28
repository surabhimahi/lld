package ParkingLot;

import java.util.*;

public class ParkingLot {
    private static ParkingLot INSTANCE;
    private final List<Level> levels;
    private final Map<String, Ticket> activeTickets = new HashMap<>();
    private final FeeCalculator feeCalculator;

    private ParkingLot(List<Level> levels, FeeCalculator calculator) {
        this.levels = levels;
        this.feeCalculator = calculator;
    }

    public static ParkingLot create(List<Level> levels, FeeCalculator calc) {
        if (INSTANCE == null) {
            INSTANCE = new ParkingLot(levels, calc);
        }
        return INSTANCE;
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        for (Level level : levels) {
            Optional<ParkingSlot> slotOpt = level.findAvailableSlot(vehicle);
            if (slotOpt.isPresent()) {
                ParkingSlot slot = slotOpt.get();
                slot.park(vehicle);
                Ticket t = new Ticket(UUID.randomUUID().toString(), vehicle, slot);
                activeTickets.put(t.getId(), t);
                return t;
            }
        }
        throw new IllegalStateException("No available slot for vehicle " + vehicle.getPlateNumber());
    }

    public double unparkVehicle(String ticketId) {
        Ticket t = activeTickets.remove(ticketId);
        if (t == null) throw new IllegalArgumentException("Invalid ticket");
        t.getSlot().removeVehicle();
        double fee = feeCalculator.calculate(t.getVehicle().getType(),
                                            t.getEntryTime(),
                                            java.time.LocalDateTime.now());
        t.close(fee);
        return fee;
    }

    public void displayAvailability() {
        levels.forEach(l -> System.out.println(l.getAvailabilitySummary()));
    }
}

