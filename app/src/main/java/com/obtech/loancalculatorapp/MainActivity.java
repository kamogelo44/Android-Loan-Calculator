package com.obtech.loancalculatorapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etPrincipal, etRate, etTime;
    private TextView tvResult;
    private Button btnCalculateSimpleInterest, btnCalculateLoanRepayment, btnQuit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPrincipal = findViewById(R.id.etPrincipal);
        etRate = findViewById(R.id.etRate);
        etTime = findViewById(R.id.etTime);
        tvResult = findViewById(R.id.tvResult);
        btnCalculateSimpleInterest = findViewById(R.id.btnCalculateSimpleInterest);
        btnCalculateLoanRepayment = findViewById(R.id.btnCalculateLoanRepayment);
        btnQuit = findViewById(R.id.btnQuit);

        btnCalculateSimpleInterest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateSimpleInterest();
            }
        });

        btnCalculateLoanRepayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateLoanRepayment();
            }
        });

        btnQuit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void calculateSimpleInterest() {
        if (isInputValid()) {
            double principal = Double.parseDouble(etPrincipal.getText().toString());
            double rate = Double.parseDouble(etRate.getText().toString());
            double time = Double.parseDouble(etTime.getText().toString());

            double simpleInterest = (principal * rate * time) / 100;
            tvResult.setText("Simple Interest: R" + String.format("%.2f", simpleInterest));
        }
    }

    private void calculateLoanRepayment() {
        if (isInputValid()) {
            double principal = Double.parseDouble(etPrincipal.getText().toString());
            double rate = Double.parseDouble(etRate.getText().toString());
            double time = Double.parseDouble(etTime.getText().toString());

            double monthlyRate = rate / 12 / 100;
            double numberOfPayments = time * 12;

            double monthlyRepayment = (principal * monthlyRate) / (1 - Math.pow(1 + monthlyRate, -numberOfPayments));
            tvResult.setText("Monthly Repayment: R" + String.format("%.2f", monthlyRepayment));
        }
    }

    private boolean isInputValid() {
        if (etPrincipal.getText().toString().isEmpty() ||
                etRate.getText().toString().isEmpty() ||
                etTime.getText().toString().isEmpty()) {
            Toast.makeText(this, "You did not enter anything", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
}

