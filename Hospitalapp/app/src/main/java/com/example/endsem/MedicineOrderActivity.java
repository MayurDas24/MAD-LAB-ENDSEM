package com.example.endsem;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MedicineOrderActivity extends AppCompatActivity {

    CheckBox cbPara, cbVit, cbSyrup, cbAid;
    EditText etQty;
    RadioGroup rgDelivery;
    SeekBar seekSpeed;
    TextView tvSpeed;
    Button btnOrder;

    String username = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medicine_order);

        username = getIntent().getStringExtra("username");

        cbPara = findViewById(R.id.cbPara);
        cbVit = findViewById(R.id.cbVit);
        cbSyrup = findViewById(R.id.cbSyrup);
        cbAid = findViewById(R.id.cbAid);

        etQty = findViewById(R.id.etQty);
        rgDelivery = findViewById(R.id.rgDelivery);

        seekSpeed = findViewById(R.id.seekSpeed);
        tvSpeed = findViewById(R.id.tvSpeed);

        btnOrder = findViewById(R.id.btnPlaceOrder);

        seekSpeed.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean b) {
                tvSpeed.setText("Delivery Speed: " + progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        btnOrder.setOnClickListener(v -> {

            String q = etQty.getText().toString().trim();

            if (q.isEmpty()) {
                Toast.makeText(this, "Enter Quantity", Toast.LENGTH_SHORT).show();
                return;
            }

            int qty = Integer.parseInt(q);
            int total = 0;
            String meds = "";

            if (cbPara.isChecked()) {
                meds += "Paracetamol ";
                total += 20 * qty;
            }

            if (cbVit.isChecked()) {
                meds += "Vitamin C ";
                total += 30 * qty;
            }

            if (cbSyrup.isChecked()) {
                meds += "Cough Syrup ";
                total += 80 * qty;
            }

            if (cbAid.isChecked()) {
                meds += "First Aid Kit ";
                total += 120 * qty;
            }

            int id = rgDelivery.getCheckedRadioButtonId();
            RadioButton rb = findViewById(id);
            String delivery = rb.getText().toString();

            DBHelper helper = new DBHelper(this);
            SQLiteDatabase db = helper.getWritableDatabase();

            ContentValues cv = new ContentValues();
            cv.put("username", username);
            cv.put("medicines", meds);
            cv.put("quantity", q);
            cv.put("delivery_type", delivery);
            cv.put("speed", String.valueOf(seekSpeed.getProgress()));
            cv.put("total", String.valueOf(total));

            db.insert("medicine_orders", null, cv);

            Toast.makeText(this,
                    "Order Placed. Bill = " + total,
                    Toast.LENGTH_LONG).show();
        });
    }
}