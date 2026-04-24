package com.example.endsem;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ToggleButton;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class AppointmentActivity extends AppCompatActivity {

    Spinner spDoctor;
    TextView tvDate, tvTime;
    ToggleButton tgEmergency;
    EditText etSymptoms;
    Button btnDate, btnTime, btnConfirm;

    String username = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointment);

        username = getIntent().getStringExtra("username");

        spDoctor = findViewById(R.id.spDoctor);
        tvDate = findViewById(R.id.tvDate);
        tvTime = findViewById(R.id.tvTime);
        tgEmergency = findViewById(R.id.tgEmergency);
        etSymptoms = findViewById(R.id.etSymptoms);
        btnDate = findViewById(R.id.btnDate);
        btnTime = findViewById(R.id.btnTime);
        btnConfirm = findViewById(R.id.btnConfirm);

        String doctors[] = {"General", "Dentist", "Cardiologist", "Skin Specialist"};

        ArrayAdapter<String> ad = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                doctors
        );
        spDoctor.setAdapter(ad);

        btnDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();

            DatePickerDialog dp = new DatePickerDialog(
                    this,
                    (view, y, m, d) -> tvDate.setText(d + "/" + (m + 1) + "/" + y),
                    c.get(Calendar.YEAR),
                    c.get(Calendar.MONTH),
                    c.get(Calendar.DAY_OF_MONTH)
            );
            dp.show();
        });

        btnTime.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();

            TimePickerDialog tp = new TimePickerDialog(
                    this,
                    (view, h, min) -> tvTime.setText(h + ":" + min),
                    c.get(Calendar.HOUR_OF_DAY),
                    c.get(Calendar.MINUTE),
                    true
            );
            tp.show();
        });

        btnConfirm.setOnClickListener(v -> {

            DBHelper helper = new DBHelper(this);
            SQLiteDatabase db = helper.getWritableDatabase();

            ContentValues cv = new ContentValues();
            cv.put("username", username);
            cv.put("doctor_type", spDoctor.getSelectedItem().toString());
            cv.put("date", tvDate.getText().toString());
            cv.put("time", tvTime.getText().toString());
            cv.put("emergency_case", tgEmergency.isChecked() ? "Yes" : "No");
            cv.put("symptoms", etSymptoms.getText().toString());

            long id = db.insert("appointments", null, cv);

            Toast.makeText(this,
                    "Appointment Booked. ID: " + id,
                    Toast.LENGTH_LONG).show();
        });
    }
}