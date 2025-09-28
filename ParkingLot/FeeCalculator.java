package ParkingLot;

import ParkingLot.VehicleType;
import java.time.Duration;
import java.time.LocalDateTime;

public interface FeeCalculator {
    double calculate(VehicleType type, LocalDateTime entry, LocalDateTime exit);
}

class HourlyFeeCalculator implements FeeCalculator {
    @Override
    public double calculate(VehicleType type, LocalDateTime entry, LocalDateTime exit) {
        long hours = Math.max(1, Duration.between(entry, exit).toHours());
        double rate;
        switch (type) {
            case BIKE -> rate = 10;
            case CAR -> rate = 20;
            case TRUCK -> rate = 30;
            default -> rate = 20;
        }
        return rate * hours;
    }
}

