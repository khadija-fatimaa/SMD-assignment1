package com.example.ass1;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class SnackDatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME    = "cinefast_snacks.db";
    private static final int    DB_VERSION = 1;

    // Table & columns
    private static final String TABLE_SNACKS = "snacks";
    private static final String COL_ID       = "id";
    private static final String COL_NAME     = "name";
    private static final String COL_PRICE    = "price";
    private static final String COL_IMAGE    = "image"; // stores drawable resource name as String

    public SnackDatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create snacks table
        String createTable = "CREATE TABLE " + TABLE_SNACKS + " ("
                + COL_ID    + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NAME  + " TEXT NOT NULL, "
                + COL_PRICE + " REAL NOT NULL, "
                + COL_IMAGE + " TEXT NOT NULL"
                + ")";
        db.execSQL(createTable);

        // Insert initial snack data on first run
        insertInitialData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SNACKS);
        onCreate(db);
    }

    // Insert initial snacks when app runs first time
    private void insertInitialData(SQLiteDatabase db) {
        insertSnack(db, "Burger",      14.99, "food1");
        insertSnack(db, "Pizza",        9.99, "food2");
        insertSnack(db, "Pina Colada",  6.99, "food3");
        insertSnack(db, "Nachos",      15.00, "food4");
        insertSnack(db, "Popcorn",      5.99, "food5");
    }

    private void insertSnack(SQLiteDatabase db, String name, double price, String image) {
        ContentValues values = new ContentValues();
        values.put(COL_NAME,  name);
        values.put(COL_PRICE, price);
        values.put(COL_IMAGE, image);
        db.insert(TABLE_SNACKS, null, values);
    }

    // Get all snacks from database — returns list of Snack objects
    public List<Snack> getAllSnacks(Context context) {
        List<Snack> snackList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_SNACKS, null, null, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                String name  = cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PRICE));
                String image = cursor.getString(cursor.getColumnIndexOrThrow(COL_IMAGE));

                // Convert drawable name string back to resource ID
                int resId = context.getResources().getIdentifier(
                        image, "drawable", context.getPackageName());

                snackList.add(new Snack(name, price, resId));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return snackList;
    }
}
