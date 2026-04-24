package com.example.endsem;

import android.database.Cursor;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ProfileActivity extends AppCompatActivity {

    ListView listView;
    ArrayList<String> list;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        listView = findViewById(R.id.listViewPatients);
        db = new DBHelper(this);
        list = new ArrayList<>();

        Cursor c = db.getAllPatients();

        while (c.moveToNext()) {
            String row =
                    "Name: " + c.getString(0) + "\n" +
                            "User: " + c.getString(1) + "\n" +
                            "Gender: " + c.getString(3) + "\n" +
                            "Blood: " + c.getString(4) + "\n" +
                            "Interests: " + c.getString(5);

            list.add(row);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                list
        );

        listView.setAdapter(adapter);
        registerForContextMenu(listView);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("Choose Option");
        menu.add(0, 1, 0, "View Details");
        menu.add(0, 2, 0, "Delete");
        menu.add(0, 3, 0, "Update");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {

        if (item.getItemId() == 1) {
            Toast.makeText(this, "Details Viewed", Toast.LENGTH_SHORT).show();
        } else if (item.getItemId() == 2) {
            Toast.makeText(this, "Delete Clicked", Toast.LENGTH_SHORT).show();
        } else if (item.getItemId() == 3) {
            Toast.makeText(this, "Update Clicked", Toast.LENGTH_SHORT).show();
        }

        return true;
    }
}