package com.example.databasesql;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DataBase extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "base.db";
    public static final String DATABASE_TABLE = "Employes";
    public static final String col_1 = "ID";
    public static final String col_2 = "Nom";
    public static final String col_3 = "EMAIL";
    public static final String col_4 = "PHONE";

    public DataBase(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + DATABASE_TABLE +
                " (ID INTEGER PRIMARY KEY AUTOINCREMENT, NOM TEXT, EMAIL TEXT, PHONE TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + DATABASE_TABLE);
        onCreate(db);
    }

    public boolean insertData(String nom, String email, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(col_2, nom);
        values.put(col_3, email);
        values.put(col_4, phone);

        long result = db.insert(DATABASE_TABLE, null, values);
        return result != -1;
    }

    public Cursor getAllData() {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.rawQuery("SELECT * FROM " + DATABASE_TABLE, null);
    }

    public static Integer delete(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(DATABASE_TABLE, col_1 + "=?", new String[]{String.valueOf(id)});
    }

    public static boolean update(String id, String nom, String email, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(col_2, nom);
        values.put(col_3, email);
        values.put(col_4, phone);

        int count = db.update(DATABASE_TABLE, values, col_1 + "=?", new String[]{id});
        return count > 0;
    }
}
