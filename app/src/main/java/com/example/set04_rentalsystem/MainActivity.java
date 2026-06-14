package com.example.set04_rentalsystem;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Rental rental;
    private TextView tvReport;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rental = new Rental(5);
        tvReport = findViewById(R.id.tvReport);

        findViewById(R.id.btnPark).setOnClickListener(v -> executeParkDemo());
        findViewById(R.id.btnSort).setOnClickListener(v -> executeSortDemo());
        findViewById(R.id.btnAddCar).setOnClickListener(v -> executeAddDemo());
        findViewById(R.id.btnRemove).setOnClickListener(v -> executeRemoveDemo());

        printSystemState("Initial XML Loaded State");
    }

    private void executeParkDemo() {
        Vehicle v = rental.getVehicles().get(0);
        if (v instanceof Parkable) {
            boolean success = ((Parkable) v).park(rental.getGarages().get(0));
            printSystemState(success ? "Success: Parked ID 1 into Garage 1" : "Failed to park");
        }
    }

    private void executeSortDemo() {
        rental.sortVehicles();
        printSystemState("System Sorted (Multi-Criteria)");
    }

    private void executeAddDemo() {
        rental.addVehicle(new Car("BMW M4", 3));
        printSystemState("New Combustion Car Added");
    }

    private void executeRemoveDemo() {
        boolean success = rental.removeVehicle(2);
        printSystemState(success ? "Vehicle ID=2 Removed and Unparked" : "Failed to remove");
    }

    private void printSystemState(String operationTitle) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(operationTitle).append(" ===\n\n");
        for (Vehicle v : rental.getVehicles()) {
            sb.append(v.toString()).append("\n");
        }
        tvReport.setText(sb.toString());
    }
}