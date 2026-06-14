package com.example.set04_rentalsystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class Rental {
    private final ArrayList<Vehicle> vehicles;
    private final ArrayList<Garage> garages;

    public Rental(int garageCount) {
        this.vehicles = new ArrayList<>();
        this.garages = new ArrayList<>();
        for (int i = 1; i <= garageCount; i++) {
            garages.add(new Garage(i));
        }
        loadMockXmlData();
    }

    private void loadMockXmlData() {
        vehicles.add(new Car("Honda Civic", 3));
        vehicles.add(new Motorboat("Super motorboat", 1));
        vehicles.add(new Car("Mercedes CLK", 5));
        vehicles.add(new Bicycle("Giant"));
        vehicles.add(new Scooter("Cool scooter"));
    }

    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }

    public ArrayList<Garage> getGarages() {
        return garages;
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public boolean removeVehicle(int id) {
        for (Vehicle v : vehicles) {
            if (v.getId() == id) {
                if (v instanceof Parkable) {
                    ((Parkable) v).unpark();
                }
                vehicles.remove(v);
                return true;
            }
        }
        return false;
    }

    public void sortVehicles() {
        Collections.sort(vehicles, new Comparator<Vehicle>() {
            @Override
            public int compare(Vehicle v1, Vehicle v2) {
                boolean p1 = v1 instanceof Parkable && ((Parkable) v1).isParked();
                boolean p2 = v2 instanceof Parkable && ((Parkable) v2).isParked();
                if (p1 != p2) return p1 ? -1 : 1;

                int type1 = getVehicleTypeCode(v1);
                int type2 = getVehicleTypeCode(v2);
                if (type1 != type2) return Integer.compare(type1, type2);

                int nameComp = v1.getName().compareTo(v2.getName());
                if (nameComp != 0) return nameComp;

                int f1 = v1 instanceof CombustionVehicle ? ((CombustionVehicle) v1).getSupportedFuelMask() : 0;
                int f2 = v2 instanceof CombustionVehicle ? ((CombustionVehicle) v2).getSupportedFuelMask() : 0;
                if (f1 != f2) return Integer.compare(f1, f2);

                double a1 = v1 instanceof CombustionVehicle ? ((CombustionVehicle) v1).getFuelAmount() : 0.0;
                double a2 = v2 instanceof CombustionVehicle ? ((CombustionVehicle) v2).getFuelAmount() : 0.0;
                return Double.compare(a1, a2);
            }

            private int getVehicleTypeCode(Vehicle v) {
                if (v instanceof Car) return 1;
                if (v instanceof Motorboat) return 2;
                if (v instanceof Bicycle) return 3;
                if (v instanceof Scooter) return 4;
                return 5;
            }
        });
    }
}