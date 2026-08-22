package com.example.transportcostcomparator;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class ResultsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results);

        TextView mode = findViewById(R.id.resultMode);
        TextView type = findViewById(R.id.resultTransportType);
        TextView daily = findViewById(R.id.resultDailyCost);
        TextView monthly = findViewById(R.id.resultMonthlyCost);
        TextView distance = findViewById(R.id.resultMonthlyDistance);
        TextView category = findViewById(R.id.resultCategory);
        TextView recommendation = findViewById(R.id.resultRecommendation);

        mode.setText(getIntent().getStringExtra("mode"));
        type.setText(getIntent().getStringExtra("type"));
        daily.setText(String.format(Locale.getDefault(), "R%.2f",
                getIntent().getDoubleExtra("dailyCost", 0)));
        monthly.setText(String.format(Locale.getDefault(), "R%.2f",
                getIntent().getDoubleExtra("monthlyCost", 0)));
        distance.setText(String.format(Locale.getDefault(), "%.2f km",
                getIntent().getDoubleExtra("monthlyDistance", 0)));
        category.setText(getIntent().getStringExtra("category"));
        recommendation.setText(getIntent().getStringExtra("recommendation"));

        findViewById(R.id.calculateAgainButton).setOnClickListener(v -> finish());
        findViewById(R.id.resultsExitButton).setOnClickListener(v -> finishAffinity());
    }
}
