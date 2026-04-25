package com.example.endsem;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText etName, etUser, etPass, etCpass;
    RadioGroup rgGender;
    Spinner spCuisine;
    CheckBox cbVeg, cbSpicy, cbHealthy;
    Button btnRegister;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.etName);
        etUser = findViewById(R.id.etRegUser);
        etPass = findViewById(R.id.etRegPass);
        etCpass = findViewById(R.id.etConfirmPass);

        rgGender = findViewById(R.id.rgGender);
        spCuisine = findViewById(R.id.spCuisine);

        cbVeg = findViewById(R.id.cbVeg);
        cbSpicy = findViewById(R.id.cbSpicy);
        cbHealthy = findViewById(R.id.cbHealthy);

        btnRegister = findViewById(R.id.btnFinalRegister);

        db = new DBHelper(this);

        String cuisines[] = {
                "Indian",
                "Chinese",
                "Italian",
                "Mexican",
                "Fast Food"
        };

        ArrayAdapter<String> ad = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                cuisines
        );

        spCuisine.setAdapter(ad);

        btnRegister.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String user = etUser.getText().toString().trim();
            String pass = etPass.getText().toString().trim();
            String cpass = etCpass.getText().toString().trim();

            if (name.isEmpty() || user.isEmpty() || pass.isEmpty() || cpass.isEmpty()) {
                Toast.makeText(this, "Enter all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!pass.equals(cpass)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            int id = rgGender.getCheckedRadioButtonId();

            if (id == -1) {
                Toast.makeText(this, "Select Gender", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton rb = findViewById(id);
            String gender = rb.getText().toString();

            String pref = "";
            if (cbVeg.isChecked()) pref += "Veg ";
            if (cbSpicy.isChecked()) pref += "Spicy ";
            if (cbHealthy.isChecked()) pref += "Healthy ";

            boolean inserted = db.insertUser(
                    name,
                    user,
                    pass,
                    gender,
                    spCuisine.getSelectedItem().toString(),
                    pref
            );

            if (inserted) {
                Toast.makeText(this, "Registered Successfully", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Username Already Exists", Toast.LENGTH_SHORT).show();
            }
        });
    }
}