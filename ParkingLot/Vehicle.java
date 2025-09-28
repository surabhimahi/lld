package ParkingLot;

public abstract class Vehicle {
    private final String plateNumber;
    public Vehicle(String plateNumber) { this.plateNumber = plateNumber; }
    public String getPlateNumber() { return plateNumber; }
    public abstract VehicleType getType();
}

enum VehicleType { CAR, BIKE, TRUCK }

class Car extends Vehicle {
    public Car(String plate) { super(plate); }
    @Override public VehicleType getType() { return VehicleType.CAR; }
}

class Bike extends Vehicle {
    public Bike(String plate) { super(plate); }
    @Override public VehicleType getType() { return VehicleType.BIKE; }
}

class Truck extends Vehicle {
    public Truck(String plate) { super(plate); }
    @Override public VehicleType getType() { return VehicleType.TRUCK; }
}

