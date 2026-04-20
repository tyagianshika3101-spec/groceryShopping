package com.example.groceryshoppingaap;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.*;

import java.util.ArrayList;

public class ViewItemsActivity extends AppCompatActivity {

    ListView itemListView;
    ArrayList<String> list;
    ArrayAdapter<String> adapter;

    DatabaseReference databaseRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_items);

        itemListView = findViewById(R.id.itemListView);



        list = new ArrayList<>();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, list);

        itemListView.setAdapter(adapter);

        databaseRef = FirebaseDatabase.getInstance().getReference("GroceryItems");

        databaseRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                list.clear();

                for (DataSnapshot data : snapshot.getChildren()) {
                    String item = data.getValue(String.class);
                    list.add(item);
                }

                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(ViewItemsActivity.this,
                        "Error loading data",
                        Toast.LENGTH_SHORT).show();
            }
        });

    }

}