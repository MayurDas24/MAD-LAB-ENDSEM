package com.example.endsem;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context) {
        super(context, "FoodDB", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE users(" +
                "name TEXT," +
                "username TEXT PRIMARY KEY," +
                "password TEXT," +
                "gender TEXT," +
                "cuisine TEXT," +
                "preferences TEXT)");

        db.execSQL("CREATE TABLE orders(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "username TEXT," +
                "item TEXT," +
                "quantity TEXT," +
                "payment TEXT," +
                "spice TEXT," +
                "time TEXT," +
                "total TEXT)");

        db.execSQL("CREATE TABLE bookings(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "username TEXT," +
                "date TEXT," +
                "people TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    }

    public boolean insertUser(String name, String username, String password,
                              String gender, String cuisine, String pref) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("name", name);
        cv.put("username", username);
        cv.put("password", password);
        cv.put("gender", gender);
        cv.put("cuisine", cuisine);
        cv.put("preferences", pref);

        long result = db.insert("users", null, cv);
        return result != -1;
    }

    public boolean checkLogin(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT * FROM users WHERE username=? AND password=?",
                new String[]{username, password});

        return c.moveToFirst();
    }

    public Cursor getAllOrders() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM orders", null);
    }
}