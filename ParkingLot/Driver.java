package ParkingLot;

import java.util.Arrays;
import java.util.List;

public class Driver {
    public static void main(String[] args) {

        // Create parking slots for level 1
        List<ParkingSlot> slotsLevel1 = Arrays.asList(
            new ParkingSlot("L1S1", SlotSize.MEDIUM),
            new ParkingSlot("L1S2", SlotSize.SMALL),
            new ParkingSlot("L1S3", SlotSize.LARGE)
        );

        Level level1 = new Level(1, slotsLevel1);
        ParkingLot lot = ParkingLot.create(List.of(level1), new HourlyFeeCalculator());

        Vehicle car = new Car("TN09AB1234");
        lot.displayAvailability();

        Ticket ticket = lot.parkVehicle(car);
        System.out.println("Car parked, ticket id: " + ticket.getId());

        //Thread.sleep(2000); // simulate time passing

        double fee = lot.unparkVehicle(ticket.getId());
        System.out.println("Car exited, fee: " + fee);
        lot.displayAvailability();
        
    }
    
}
