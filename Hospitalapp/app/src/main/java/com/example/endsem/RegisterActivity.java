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
    Spinner spBlood;
    RadioGroup rgGender;
    CheckBox cbFit, cbDiet, cbYoga;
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

        spBlood = findViewById(R.id.spBlood);
        rgGender = findViewById(R.id.rgGender);

        cbFit = findViewById(R.id.cbFit);
        cbDiet = findViewById(R.id.cbDiet);
        cbYoga = findViewById(R.id.cbYoga);

        btnRegister = findViewById(R.id.btnFinalRegister);

        db = new DBHelper(this);

        String blood[] = {"A+", "A-", "B+", "B-", "O+", "O-", "AB+"};

        ArrayAdapter<String> ad = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                blood
        );

        spBlood.setAdapter(ad);

        btnRegister.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String user = etUser.getText().toString().trim();
            String pass = etPass.getText().toString().trim();
            String cpass = etCpass.getText().toString().trim();

            if (!pass.equals(cpass)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            int id = rgGender.getCheckedRadioButtonId();
            RadioButton rb = findViewById(id);
            String gender = rb.getText().toString();

            String interests = "";
            if (cbFit.isChecked()) interests += "Fitness ";
            if (cbDiet.isChecked()) interests += "Diet ";
            if (cbYoga.isChecked()) interests += "Yoga ";

            boolean inserted = db.insertPatient(
                    name,
                    user,
                    pass,
                    gender,
                    spBlood.getSelectedItem().toString(),
                    interests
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