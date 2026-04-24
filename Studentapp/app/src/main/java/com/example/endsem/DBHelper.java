package com.example.endsem;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context) {
        super(context, "HospitalDB", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE patients(" +
                "name TEXT," +
                "username TEXT PRIMARY KEY," +
                "password TEXT," +
                "gender TEXT," +
                "blood_group TEXT," +
                "interests TEXT)");

        db.execSQL("CREATE TABLE appointments(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "username TEXT," +
                "doctor_type TEXT," +
                "date TEXT," +
                "time TEXT," +
                "emergency_case TEXT," +
                "symptoms TEXT)");

        db.execSQL("CREATE TABLE medicine_orders(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "username TEXT," +
                "medicines TEXT," +
                "quantity TEXT," +
                "delivery_type TEXT," +
                "speed TEXT," +
                "total TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    }

    public boolean insertPatient(String name, String username, String password,
                                 String gender, String blood, String interests) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("name", name);
        cv.put("username", username);
        cv.put("password", password);
        cv.put("gender", gender);
        cv.put("blood_group", blood);
        cv.put("interests", interests);

        long result = db.insert("patients", null, cv);
        return result != -1;
    }

    public boolean checkLogin(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT * FROM patients WHERE username=? AND password=?",
                new String[]{username, password});

        return c.moveToFirst();
    }

    public Cursor getAllPatients() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM patients", null);
    }
}