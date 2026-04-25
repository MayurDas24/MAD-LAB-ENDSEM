package com.example.endsem;

import android.app.TimePickerDialog;
import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class CustomizeOrderActivity extends AppCompatActivity {

    TextView tvItem, tvSpice, tvTime;
    EditText etQty;
    RadioGroup rgPayment;
    SeekBar seekSpice;
    Button btnTime, btnOrder;

    String username = "", item = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customize_order);

        username = getIntent().getStringExtra("username");
        item = getIntent().getStringExtra("item");

        tvItem = findViewById(R.id.tvItem);
        tvSpice = findViewById(R.id.tvSpice);
        tvTime = findViewById(R.id.tvTime);

        etQty = findViewById(R.id.etQty);
        rgPayment = findViewById(R.id.rgPayment);
        seekSpice = findViewById(R.id.seekSpice);

        btnTime = findViewById(R.id.btnTime);
        btnOrder = findViewById(R.id.btnOrder);

        tvItem.setText("Selected Item: " + item);

        seekSpice.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean b) {
                tvSpice.setText("Spice Level: " + progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        btnTime.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();

            TimePickerDialog tp = new TimePickerDialog(
                    this,
                    (view, hour, minute) ->
                            tvTime.setText("Delivery Time: " + hour + ":" + minute),
                    c.get(Calendar.HOUR_OF_DAY),
                    c.get(Calendar.MINUTE),
                    true
            );
            tp.show();
        });

        btnOrder.setOnClickListener(v -> {

            String q = etQty.getText().toString().trim();

            if (q.isEmpty()) {
                Toast.makeText(this, "Enter Quantity", Toast.LENGTH_SHORT).show();
                return;
            }

            int payId = rgPayment.getCheckedRadioButtonId();

            if (payId == -1) {
                Toast.makeText(this, "Select Payment Mode", Toast.LENGTH_SHORT).show();
                return;
            }

            int qty = Integer.parseInt(q);
            int price = 0;

            if (item.equals("Pizza")) price = 150;
            else if (item.equals("Burger")) price = 100;
            else if (item.equals("Pasta")) price = 120;
            else if (item.equals("Juice")) price = 80;

            int total = qty * price;

            RadioButton rb = findViewById(payId);
            String payment = rb.getText().toString();

            DBHelper helper = new DBHelper(this);
            SQLiteDatabase db = helper.getWritableDatabase();

            ContentValues cv = new ContentValues();
            cv.put("username", username);
            cv.put("item", item);
            cv.put("quantity", q);
            cv.put("payment", payment);
            cv.put("spice", String.valueOf(seekSpice.getProgress()));
            cv.put("time", tvTime.getText().toString());
            cv.put("total", String.valueOf(total));

            db.insert("orders", null, cv);

            Toast.makeText(this,
                    "Order Placed! Bill = " + total,
                    Toast.LENGTH_LONG).show();

            Intent i = new Intent(this, FinalSummaryActivity.class);
            i.putExtra("username", username);
            startActivity(i);
        });
    }
}