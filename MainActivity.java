package com.example.transportcostcomparator;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.startCalculationButton).setOnClickListener(
                v -> startActivity(new Intent(this, InputActivity.class)));

        findViewById(R.id.exitButton).setOnClickListener(v -> finishAffinity());
    }
}
