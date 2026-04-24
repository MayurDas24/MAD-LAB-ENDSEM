package com.example.endsem;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.GridView;

import androidx.appcompat.app.AppCompatActivity;

public class ReportsActivity extends AppCompatActivity {

    GridView gridView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reports);

        gridView = findViewById(R.id.gridDept);

        String dept[] = {
                "Cardiology",
                "Dental",
                "Skin",
                "Ortho",
                "General",
                "ENT"
        };

        ArrayAdapter<String> ad = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                dept
        );

        gridView.setAdapter(ad);
    }
}