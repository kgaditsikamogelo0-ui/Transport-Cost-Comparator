package com.example.transportcostcomparator;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class InputActivity extends AppCompatActivity {

    private EditText modeInput, distanceInput, costInput;
    private Spinner transportType;
    private TextView dateText;
    private int travelDays = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input);

        modeInput = findViewById(R.id.modeInput);
        distanceInput = findViewById(R.id.distanceInput);
        costInput = findViewById(R.id.costInput);
        transportType = findViewById(R.id.transportType);
        dateText = findViewById(R.id.dateText);

        String[] types = {"Private Vehicle", "Taxi", "Bus", "Train", "Motorcycle"};
        transportType.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, types));

        findViewById(R.id.dateButton).setOnClickListener(v -> chooseDate());
        findViewById(R.id.calculateButton).setOnClickListener(v -> calculate());
        findViewById(R.id.clearButton).setOnClickListener(v -> clearFields());
    }

    private void chooseDate() {
        Calendar now = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this, (view, year, month, day) -> {
            Calendar selected = Calendar.getInstance();
            selected.set(year, month, day);
            Calendar start = Calendar.getInstance();
            start.set(Calendar.DAY_OF_MONTH, 1);

            long difference = selected.getTimeInMillis() - start.getTimeInMillis();
            travelDays = Math.max(1, (int)(Math.abs(difference) / (1000L * 60 * 60 * 24)) + 1);

            dateText.setText(new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                    .format(selected.getTime()) + " (" + travelDays + " days)");
        }, now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }

    private void calculate() {
        String mode = modeInput.getText().toString().trim();
        String distanceText = distanceInput.getText().toString().trim();
        String costText = costInput.getText().toString().trim();

        if (mode.isEmpty() || distanceText.isEmpty() || costText.isEmpty() || travelDays <= 0) {
            Toast.makeText(this, "Please complete all fields.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double distance = Double.parseDouble(distanceText);
            double costPerKm = Double.parseDouble(costText);

            if (distance <= 0 || costPerKm < 0) {
                Toast.makeText(this, "Enter valid positive values.", Toast.LENGTH_SHORT).show();
                return;
            }

            double daily = TransportCalculator.dailyCost(distance, costPerKm);
            double monthly = TransportCalculator.monthlyCost(daily, travelDays);
            double monthlyDistance = TransportCalculator.monthlyDistance(distance, travelDays);
            String type = transportType.getSelectedItem().toString();
            String category = Recommendation.getCategory(monthly);
            String recommendation = Recommendation.getRecommendation(monthly);

            DatabaseHelper db = new DatabaseHelper(this);
            db.insertReport(mode, type, daily, monthly, monthlyDistance,
                    category, recommendation, dateText.getText().toString());

            Intent intent = new Intent(this, ResultsActivity.class);
            intent.putExtra("mode", mode);
            intent.putExtra("type", type);
            intent.putExtra("dailyCost", daily);
            intent.putExtra("monthlyCost", monthly);
            intent.putExtra("monthlyDistance", monthlyDistance);
            intent.putExtra("category", category);
            intent.putExtra("recommendation", recommendation);
            startActivity(intent);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearFields() {
        modeInput.setText("");
        distanceInput.setText("");
        costInput.setText("");
        dateText.setText("No date selected");
        travelDays = 0;
        transportType.setSelection(0);
    }
}
