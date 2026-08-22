package com.example.transportcostcomparator;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "TransportReports.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE reports (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "mode TEXT, type TEXT, dailyCost REAL, monthlyCost REAL, " +
                "monthlyDistance REAL, category TEXT, recommendation TEXT, reportDate TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS reports");
        onCreate(db);
    }

    public boolean insertReport(String mode, String type, double dailyCost,
                                double monthlyCost, double monthlyDistance,
                                String category, String recommendation,
                                String reportDate) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("mode", mode);
        values.put("type", type);
        values.put("dailyCost", dailyCost);
        values.put("monthlyCost", monthlyCost);
        values.put("monthlyDistance", monthlyDistance);
        values.put("category", category);
        values.put("recommendation", recommendation);
        values.put("reportDate", reportDate);

        return db.insert("reports", null, values) != -1;
    }
}
