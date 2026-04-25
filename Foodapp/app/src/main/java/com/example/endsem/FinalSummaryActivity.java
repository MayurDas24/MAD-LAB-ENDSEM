package com.example.endsem;

import android.app.DatePickerDialog;
import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Calendar;

public class FinalSummaryActivity extends AppCompatActivity {

    TextView tvDate;
    Spinner spPeople;
    Button btnBook, btnPopup;
    ListView listOrders;
    Switch switchNotify;

    ArrayList<String> list;
    String username = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_final_summary);

        username = getIntent().getStringExtra("username");

        tvDate = findViewById(R.id.tvDate);
        spPeople = findViewById(R.id.spPeople);
        btnBook = findViewById(R.id.btnBook);
        btnPopup = findViewById(R.id.btnPopup);
        listOrders = findViewById(R.id.listOrders);
        switchNotify = findViewById(R.id.switchNotify);

        String people[] = {"1", "2", "3", "4", "5", "6"};
        ArrayAdapter<String> ad = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                people
        );
        spPeople.setAdapter(ad);

        tvDate.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();

            DatePickerDialog dp = new DatePickerDialog(
                    this,
                    (view, y, m, d) ->
                            tvDate.setText(d + "/" + (m + 1) + "/" + y),
                    c.get(Calendar.YEAR),
                    c.get(Calendar.MONTH),
                    c.get(Calendar.DAY_OF_MONTH)
            );
            dp.show();
        });

        btnBook.setOnClickListener(v -> {

            DBHelper helper = new DBHelper(this);
            SQLiteDatabase db = helper.getWritableDatabase();

            ContentValues cv = new ContentValues();
            cv.put("username", username);
            cv.put("date", tvDate.getText().toString());
            cv.put("people", spPeople.getSelectedItem().toString());

            db.insert("bookings", null, cv);

            Toast.makeText(this,
                    "Table Booked Successfully",
                    Toast.LENGTH_SHORT).show();
        });

        list = new ArrayList<>();

        Cursor c = new DBHelper(this).getAllOrders();

        while (c.moveToNext()) {
            String row =
                    "Item: " + c.getString(2) + "\n" +
                            "Qty: " + c.getString(3) + "\n" +
                            "Payment: " + c.getString(4) + "\n" +
                            "Total: " + c.getString(7);

            list.add(row);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                list
        );

        listOrders.setAdapter(adapter);
        registerForContextMenu(listOrders);

        SharedPreferences sp = getSharedPreferences("food_settings", MODE_PRIVATE);

        switchNotify.setOnCheckedChangeListener((buttonView, isChecked) -> {
            SharedPreferences.Editor ed = sp.edit();
            ed.putBoolean("notify", isChecked);
            ed.apply();
        });

        btnPopup.setOnClickListener(v -> {

            PopupMenu pop = new PopupMenu(this, btnPopup);

            pop.getMenu().add("Help");
            pop.getMenu().add("Contact");
            pop.getMenu().add("Visit Website");
            pop.getMenu().add("Exit");

            pop.setOnMenuItemClickListener(item -> {

                String title = item.getTitle().toString();

                if (title.equals("Visit Website")) {
                    Intent i = new Intent(Intent.ACTION_VIEW);
                    i.setData(android.net.Uri.parse("https://www.google.com"));
                    startActivity(i);
                } else {
                    Toast.makeText(this, title, Toast.LENGTH_SHORT).show();
                }

                return true;
            });

            pop.show();
        });
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("Choose Option");
        menu.add(0, 1, 0, "View");
        menu.add(0, 2, 0, "Delete");
        menu.add(0, 3, 0, "Reorder");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {

        if (item.getItemId() == 1) {
            Toast.makeText(this, "Viewing Order", Toast.LENGTH_SHORT).show();
        } else if (item.getItemId() == 2) {
            Toast.makeText(this, "Delete Clicked", Toast.LENGTH_SHORT).show();
        } else if (item.getItemId() == 3) {
            Toast.makeText(this, "Reorder Clicked", Toast.LENGTH_SHORT).show();
        }

        return true;
    }
}