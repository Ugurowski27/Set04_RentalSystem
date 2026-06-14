package com.example.set04_rentalsystem;

public class Bicycle extends Vehicle implements Parkable {
    private Garage garage;

    public Bicycle(String name) {
        super(name);
        this.garage = null;
    }

    @Override
    public boolean park(Garage targetGarage) {
        if (targetGarage == null || !targetGarage.isEmpty() || isParked()) return false;
        this.garage = targetGarage;
        targetGarage.setParkedVehicle(this);
        return true;
    }

    @Override
    public boolean unpark() {
        if (!isParked()) return false;
        garage.setParkedVehicle(null);
        this.garage = null;
        return true;
    }

    @Override
    public boolean isParked() {
        return garage != null;
    }

    @Override
    public Garage getGarage() {
        return garage;
    }

    @Override
    public String toString() {
        String parkInfo = isParked() ? "Parked in Garage " + garage.getNumber() : "Not Parked";
        return "[" + getId() + "] Bicycle: " + getName() + " | Status: " + parkInfo;
    }
}