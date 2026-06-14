package com.example.set04_rentalsystem;

public interface CombustionVehicle {
    int DIESEL = 1 << 0;
    int PETROL = 1 << 1;
    int LPG    = 1 << 2;
    int CNG    = 1 << 3;

    boolean refuel(int fuelMask, double liters);
    int getSupportedFuelMask();
    double getFuelAmount();
}