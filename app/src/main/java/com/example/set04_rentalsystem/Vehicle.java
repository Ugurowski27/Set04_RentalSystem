package com.example.set04_rentalsystem;

public abstract class Vehicle {
    private final int id;
    private String name;
    public static int nextId = 1;

    public Vehicle(String name) {
        this.id = nextId++;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public abstract String toString();
}