package com.example.endsem;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    Button btnAppointment, btnMedicine, btnProfile, btnReports, btnSettings, btnLogout;
    String username = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        username = getIntent().getStringExtra("username");

        btnAppointment = findViewById(R.id.btnAppointment);
        btnMedicine = findViewById(R.id.btnMedicine);
        btnProfile = findViewById(R.id.btnProfile);
        btnReports = findViewById(R.id.btnReports);
        btnSettings = findViewById(R.id.btnSettings);
        btnLogout = findViewById(R.id.btnLogout);

        btnAppointment.setOnClickListener(v -> {
            Intent i = new Intent(this, AppointmentActivity.class);
            i.putExtra("username", username);
            startActivity(i);
        });

        btnMedicine.setOnClickListener(v -> {
            Intent i = new Intent(this, MedicineOrderActivity.class);
            i.putExtra("username", username);
            startActivity(i);
        });

        btnProfile.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));

        btnReports.setOnClickListener(v ->
                startActivity(new Intent(this, ReportsActivity.class)));

        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));

        btnLogout.setOnClickListener(v -> finish());
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add("About Hospital");
        menu.add("Visit Website");
        menu.add("Reset");
        menu.add("View Records");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        String title = item.getTitle().toString();

        if (title.equals("Visit Website")) {
            Intent i = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.google.com"));
            startActivity(i);
        } else {
            Toast.makeText(this, title, Toast.LENGTH_SHORT).show();
        }

        return true;
    }
}