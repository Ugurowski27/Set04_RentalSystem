package com.example.set04_rentalsystem;

public class Car extends Vehicle implements CombustionVehicle, Parkable {
    private final int supportedFuelMask;
    private double fuelAmount;
    private Garage garage;

    public Car(String name, int supportedFuelMask) {
        super(name);
        this.supportedFuelMask = supportedFuelMask;
        this.fuelAmount = 0.0;
        this.garage = null;
    }

    @Override
    public boolean refuel(int fuelMask, double liters) {
        if (liters <= 0) return false;
        if ((supportedFuelMask & fuelMask) != 0) {
            fuelAmount += liters;
            return true;
        }
        return false;
    }

    @Override
    public int getSupportedFuelMask() {
        return supportedFuelMask;
    }

    @Override
    public double getFuelAmount() {
        return fuelAmount;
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
        return "[" + getId() + "] Car: " + getName() + " | Fuel: " + fuelAmount + "L (Mask: " + supportedFuelMask + ") | Status: " + parkInfo;
    }
}