package com.example.pt7_bbdd_locals_lamadrid_valentin;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class ManegadorDades extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 1;
    private static final String DATABASE_NAME = "ParkingDB";
    private static final String TABLE_VEHICLES = "registre_parking";

    // Nombres de columnas
    private static final String KEY_ID = "id";
    private static final String KEY_NOM = "nom";
    private static final String KEY_COGNOMS = "cognoms";
    private static final String KEY_TEL = "telefon";
    private static final String KEY_MARCA = "marca";
    private static final String KEY_MODEL = "model";
    private static final String KEY_MATRICULA = "matricula";

    public ManegadorDades(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_VEHICLES + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + KEY_NOM + " TEXT, " + KEY_COGNOMS + " TEXT, "
                + KEY_TEL + " TEXT, " + KEY_MARCA + " TEXT, "
                + KEY_MODEL + " TEXT, " + KEY_MATRICULA + " TEXT UNIQUE" + ")";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_VEHICLES);
        onCreate(db);
    }

    // 1.3 Control de errores: Verificar si la matrícula ya existe
    public boolean existeMatricula(String matricula) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_VEHICLES, new String[]{KEY_ID},
                KEY_MATRICULA + "=?", new String[]{matricula}, null, null, null);
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        return exists;
    }

    public void addVehicle(Vehicle v) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_NOM, v.getNom());
        values.put(KEY_COGNOMS, v.getCognoms());
        values.put(KEY_TEL, v.getTelefon());
        values.put(KEY_MARCA, v.getMarca());
        values.put(KEY_MODEL, v.getModel());
        values.put(KEY_MATRICULA, v.getMatricula());
        db.insert(TABLE_VEHICLES, null, values);
        db.close();
    }

    public List<Vehicle> getAllVehicles() {
        List<Vehicle> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_VEHICLES, null);
        if (cursor.moveToFirst()) {
            do {
                Vehicle v = new Vehicle(cursor.getInt(0), cursor.getString(1),
                        cursor.getString(2), cursor.getString(3), cursor.getString(4),
                        cursor.getString(5), cursor.getString(6));
                lista.add(v);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public void deleteVehicle(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_VEHICLES, KEY_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    // Consulta por matrícula
    public Vehicle getVehicleByMatricula(String matricula) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_VEHICLES, null, KEY_MATRICULA + "=?",
                new String[]{matricula}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            return new Vehicle(cursor.getInt(0), cursor.getString(1),
                    cursor.getString(2), cursor.getString(3), cursor.getString(4),
                    cursor.getString(5), cursor.getString(6));
        }
        return null;
    }
}