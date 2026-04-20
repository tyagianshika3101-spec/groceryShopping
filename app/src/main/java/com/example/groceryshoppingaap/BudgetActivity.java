package com.example.groceryshoppingaap;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class BudgetActivity extends AppCompatActivity {

    EditText budgetInput;
    Button setBudgetBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_budget);

        budgetInput = findViewById(R.id.budgetInput);
        setBudgetBtn = findViewById(R.id.setBudgetBtn);


        setBudgetBtn.setOnClickListener(v -> {
            String budget = budgetInput.getText().toString();

            if (budget.isEmpty()) {
                Toast.makeText(this, "Enter budget", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Budget set: ₹" + budget, Toast.LENGTH_LONG).show();
            }
        });
    }

}