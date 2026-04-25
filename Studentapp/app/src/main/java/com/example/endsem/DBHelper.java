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

        db.execSQL("CREATE TABLE students(" +
                "name TEXT," +
                "username TEXT PRIMARY KEY," +
                "password TEXT," +
                "gender TEXT," +
                "branch TEXT," +
                "skills TEXT)");

        db.execSQL("CREATE TABLE marks(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "username TEXT," +
                "subject TEXT," +
                "internal_marks TEXT," +
                "external_marks TEXT," +
                "revaluation TEXT)");

        db.execSQL("CREATE TABLE attendance(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "username TEXT," +
                "subjects TEXT," +
                "total_classes TEXT," +
                "attended_classes TEXT," +
                "alert_level TEXT)");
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