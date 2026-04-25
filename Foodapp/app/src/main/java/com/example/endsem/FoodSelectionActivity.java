package com.example.endsem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.GridView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FoodSelectionActivity extends AppCompatActivity {

    GridView gridFood;
    Button btnNext;

    String username = "";
    String selectedItem = "";

    String foods[] = {"Pizza", "Burger", "Pasta", "Juice"};
    int images[] = {
            R.drawable.pizza,
            R.drawable.burger,
            R.drawable.pasta,
            R.drawable.juice
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_selection);

        username = getIntent().getStringExtra("username");

        gridFood = findViewById(R.id.gridFood);
        btnNext = findViewById(R.id.btnNext);

        FoodGridAdapter adapter = new FoodGridAdapter(this, foods, images);
        gridFood.setAdapter(adapter);

        gridFood.setOnItemClickListener((parent, view, position, id) -> {
            selectedItem = foods[position];
            Toast.makeText(this,
                    selectedItem + " Selected",
                    Toast.LENGTH_SHORT).show();
        });

        btnNext.setOnClickListener(v -> {

            if (selectedItem.isEmpty()) {
                Toast.makeText(this,
                        "Select Food Item",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent i = new Intent(this, CustomizeOrderActivity.class);
            i.putExtra("username", username);
            i.putExtra("item", selectedItem);
            startActivity(i);
        });
    }
}