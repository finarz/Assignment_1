package com.example.assignment1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.Locale;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Using secondpage.xml as requested
        setContentView(R.layout.secondpage);

        Toolbar toolbar = findViewById(R.id.toolbarResult);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        // Get data from Intent
        Intent intent = getIntent();
        double weight = intent.getDoubleExtra("WEIGHT", 0);
        double goldPrice = intent.getDoubleExtra("PRICE", 0);
        String type = intent.getStringExtra("TYPE");
        double uruf = intent.getDoubleExtra("URUF", 0);
        double minusUruf = intent.getDoubleExtra("MINUS_URUF", 0);
        double payableValue = intent.getDoubleExtra("PAYABLE_VALUE", 0);
        double totalZakat = intent.getDoubleExtra("TOTAL_ZAKAT", 0);

        // Initialize Views
        TextView tvResWeight = findViewById(R.id.tvResWeight);
        TextView tvResType = findViewById(R.id.tvResType);
        TextView tvResValue = findViewById(R.id.tvResValue);
        TextView tvResMinusUruf = findViewById(R.id.tvResMinusUruf);
        TextView tvResMinusUrufDetails = findViewById(R.id.tvResMinusUrufDetails);
        TextView tvResPayable = findViewById(R.id.tvResPayable);
        TextView tvResPayableDetails = findViewById(R.id.tvResPayableDetails);
        TextView tvResTotalZakat = findViewById(R.id.tvResTotalZakat);
        TextView tvResTotalZakatDetails = findViewById(R.id.tvResTotalZakatDetails);
        Button btnNewCalculation = findViewById(R.id.btnNewCalculation);

        // Set Data
        tvResWeight.setText(String.format(Locale.getDefault(), "%.0f gram", weight));
        tvResType.setText(String.format(Locale.getDefault(), "%s (Uruf: %.0f gram)", type, uruf));
        tvResValue.setText(String.format(Locale.getDefault(), "RM %.0f", goldPrice));
        tvResMinusUruf.setText(String.format(Locale.getDefault(), "%.0f gram", minusUruf));
        tvResMinusUrufDetails.setText(String.format(Locale.getDefault(), "(%.0f - %.0f)", weight, uruf));
        tvResPayable.setText(String.format(Locale.getDefault(), "RM %,.2f", payableValue));
        tvResPayableDetails.setText(String.format(Locale.getDefault(), "(%.0f × %.0f)", minusUruf, goldPrice));
        tvResTotalZakat.setText(String.format(Locale.getDefault(), "RM %,.2f", totalZakat));
        tvResTotalZakatDetails.setText(String.format(Locale.getDefault(), "(%,.0f × 0.025)", payableValue));

        btnNewCalculation.setOnClickListener(v -> finish());

        // Handle Bottom Navigation
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation_result);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                finish(); // Go back to MainActivity
                return true;
            } else if (id == R.id.nav_about) {
                startActivity(new Intent(this, AboutActivity.class));
                return true;
            }
            return false;
        });
    }
}