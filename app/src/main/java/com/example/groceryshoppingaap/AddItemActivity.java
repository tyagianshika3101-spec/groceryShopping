package com.example.groceryshoppingaap;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class AddItemActivity extends AppCompatActivity {

    EditText itemInput;
    Button addItemBtn;

    DatabaseReference databaseRef;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_item);

        itemInput = findViewById(R.id.itemInput);
        addItemBtn = findViewById(R.id.addItemBtn);



        databaseRef = FirebaseDatabase.getInstance().getReference("GroceryItems");

        addItemBtn.setOnClickListener(v -> {
            String item = itemInput.getText().toString();

            if (item.isEmpty()) {
                Toast.makeText(this, "Enter item", Toast.LENGTH_SHORT).show();
            } else {
                String id = databaseRef.push().getKey();
                databaseRef.child(id).setValue(item);

                Toast.makeText(this, "Item Added", Toast.LENGTH_SHORT).show();
                itemInput.setText("");
            }
        });
    }

}