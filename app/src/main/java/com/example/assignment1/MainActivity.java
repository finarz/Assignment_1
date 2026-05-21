package com.example.assignment1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private EditText etWeight, etValue;
    private RadioGroup radioGroup;
    private RadioButton rbKeep;
    private Button btnCalculate, btnReset;
    private ImageView imgInfo, imgShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components
        etWeight = findViewById(R.id.etWeight);
        etValue = findViewById(R.id.etValue);
        radioGroup = findViewById(R.id.radioGroup);
        rbKeep = findViewById(R.id.rbKeep);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset = findViewById(R.id.btnReset);
        imgInfo = findViewById(R.id.imgInfo);
        imgShare = findViewById(R.id.imgShare);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateZakat();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetFields();
            }
        });

        imgInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showQuickTips();
            }
        });

        imgShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareApp();
            }
        });

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.nav_home);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_about) {
                startActivity(new Intent(this, AboutActivity.class));
                return true;
            }
            return false;
        });
    }

    private void shareApp() {
        Intent sendIntent = new Intent();
        sendIntent.setAction(Intent.ACTION_SEND);
        sendIntent.putExtra(Intent.EXTRA_TEXT, "Check out this Zakat Gold Calculator app! " + getString(R.string.github_url));
        sendIntent.setType("text/plain");

        Intent shareIntent = Intent.createChooser(sendIntent, null);
        startActivity(shareIntent);
    }

    private void showQuickTips() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.quick_tips)
                .setMessage(R.string.zakat_note)
                .setPositiveButton("Got it", null)
                .show();
    }

    private void calculateZakat() {
        String weightStr = etWeight.getText().toString().trim();
        String valueStr = etValue.getText().toString().trim();

        boolean hasError = false;

        if (weightStr.isEmpty()) {
            etWeight.setError(getString(R.string.error_weight_empty));
            hasError = true;
        }

        if (valueStr.isEmpty()) {
            etValue.setError(getString(R.string.error_value_empty));
            hasError = true;
        }

        if (hasError) {
            return;
        }

        try {
            double weight = Double.parseDouble(weightStr);
            double goldPrice = Double.parseDouble(valueStr);
            double uruf = rbKeep.isChecked() ? 85.0 : 200.0;
            String type = rbKeep.isChecked() ? "Keep" : "Wear";

            // Calculation logic
            double zakatPayableWeight = Math.max(0, weight - uruf);
            double zakatBase = zakatPayableWeight * goldPrice;
            double totalZakat = zakatBase * 0.025;

            // Start ResultActivity
            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("WEIGHT", weight);
            intent.putExtra("PRICE", goldPrice);
            intent.putExtra("TYPE", type);
            intent.putExtra("URUF", uruf);
            intent.putExtra("MINUS_URUF", zakatPayableWeight);
            intent.putExtra("PAYABLE_VALUE", zakatBase);
            intent.putExtra("TOTAL_ZAKAT", totalZakat);
            startActivity(intent);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input. Please enter numbers only.", Toast.LENGTH_SHORT).show();
        }
    }

    private void resetFields() {
        etWeight.setText("");
        etValue.setText("");
        etWeight.setError(null);
        etValue.setError(null);
        rbKeep.setChecked(true);
        etWeight.requestFocus();
    }
}