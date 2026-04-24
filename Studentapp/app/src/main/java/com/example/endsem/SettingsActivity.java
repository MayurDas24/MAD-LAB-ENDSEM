package com.example.endsem;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    Switch switchNotify;
    Button btnSave, btnPopup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        switchNotify = findViewById(R.id.switchNotify);
        btnSave = findViewById(R.id.btnSave);
        btnPopup = findViewById(R.id.btnPopup);

        SharedPreferences sp = getSharedPreferences("hospital_settings", MODE_PRIVATE);

        btnSave.setOnClickListener(v -> {
            SharedPreferences.Editor ed = sp.edit();
            ed.putBoolean("notify", switchNotify.isChecked());
            ed.apply();

            Toast.makeText(this, "Settings Saved", Toast.LENGTH_SHORT).show();
        });

        btnPopup.setOnClickListener(v -> {

            PopupMenu pop = new PopupMenu(this, btnPopup);

            pop.getMenu().add("Help");
            pop.getMenu().add("Contact Us");
            pop.getMenu().add("Email Support");
            pop.getMenu().add("Exit");

            pop.setOnMenuItemClickListener(item -> {

                String title = item.getTitle().toString();

                if (title.equals("Email Support")) {
                    Intent i = new Intent(Intent.ACTION_SENDTO);
                    i.setData(Uri.parse("mailto:support@hospital.com"));
                    startActivity(i);
                } else {
                    Toast.makeText(this, title, Toast.LENGTH_SHORT).show();
                }

                return true;
            });

            pop.show();
        });
    }
}