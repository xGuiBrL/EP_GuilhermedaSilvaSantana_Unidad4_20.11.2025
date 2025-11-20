package com.example.ep_guilhermedasilvasantana_unidad4_20112025;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "empresas.db";
    private static final int DB_VERSION = 2;

    public DBHelper(Context context){
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE empresa(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "nombre TEXT," +
                        "telefonos TEXT," +
                        "domicilio TEXT," +
                        "observaciones TEXT," +
                        "contacto TEXT," +
                        "abreviatura TEXT)"
        );

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS empresa");
        onCreate(db);
    }


    public void insertarEmpresas(Empresa e){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("nombre", e.getNombre());
        cv.put("telefonos", e.getTelefonos());
        cv.put("domicilio", e.getDomicilio());
        cv.put("observaciones", e.getObservaciones());
        cv.put("contacto", e.getContacto());
        cv.put("abreviatura", e.getAbreviatura());

        db.insert("empresa", null, cv);
    }

    public ArrayList<Empresa> obtenerEmpresas(){
        ArrayList<Empresa> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM historial ORDER BY id DESC", null);

        if(cursor.moveToFirst()){
            do {
                lista.add(new Empresa(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getString(6)
                ));
            } while (cursor.moveToNext());
        }

        return lista;
    }

    public Empresa obtenerEmpresaPorId(int id){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM mis_registros WHERE id = ?", new String[]{String.valueOf(id)});
        if(c.moveToFirst()){
            return new Empresa(
                    c.getInt(0),
                    c.getString(1),
                    c.getString(2),
                    c.getString(3),
                    c.getString(4),
                    c.getString(5),
                    c.getString(6)
            );
        }
        return null;
    }

    public void actualizarEmpresa(int id, String nombre, String telefonos, String domicilio, String observaciones, String contacto, String abreviatura){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nombre", nombre);
        cv.put("telefonos", telefonos);
        cv.put("domicilio", domicilio);
        cv.put("observaciones", observaciones);
        cv.put("contacto", contacto);
        cv.put("abreviatura", abreviatura);
        db.update("empresa", cv, "id = ?", new String[]{String.valueOf(id)});
    }

    // Eliminar
    public void eliminarEmpresa(int id){
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("empresa", "id = ?", new String[]{String.valueOf(id)});
    }

}
