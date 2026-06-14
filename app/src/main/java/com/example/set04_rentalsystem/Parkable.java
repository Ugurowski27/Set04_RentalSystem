package com.example.set04_rentalsystem;

public interface Parkable {
    boolean park(Garage garage);
    boolean unpark();
    boolean isParked();
    Garage getGarage();
}