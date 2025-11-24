package com.example.ep_francoavaro_20_11_2025_u4;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;
import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(@Nullable Context context) {
        super(context, "EmpresasDB", null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE empresas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "id_remoto INTEGER, " +
                "nombre TEXT, " +
                "telefonos TEXT, " +
                "domicilio TEXT, " +
                "observaciones TEXT, " +
                "contacto TEXT, " +
                "abreviatura TEXT," +
                "estado INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS empresas");
        onCreate(db);
    }

    public boolean insertarEmpresa(Empresa e) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("id_remoto", e.getId_remoto());
        values.put("nombre", e.getNombre());
        values.put("telefonos", e.getTelefonos());
        values.put("domicilio", e.getDomicilio());
        values.put("observaciones", e.getObservaciones());
        values.put("contacto", e.getContacto());
        values.put("abreviatura", e.getAbreviatura());
        values.put("estado", e.getEstado());

        long resultado = db.insert("empresas", null, values);
        return resultado != -1;
    }

    public void marcarComoSincronizado(int idLocal, int idRemoto) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("estado", 1);
        values.put("id_remoto", idRemoto);
        db.update("empresas", values, "id = ?", new String[]{String.valueOf(idLocal)});
    }

    public ArrayList<Empresa> obtenerPendientes() {
        ArrayList<Empresa> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM empresas WHERE estado = 0", null);
        if (cursor.moveToFirst()) {
            do {
                lista.add(mapearCursor(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public ArrayList<Empresa> obtenerEmpresas() {
        ArrayList<Empresa> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM empresas", null);
        if (cursor.moveToFirst()) {
            do {
                lista.add(mapearCursor(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    private Empresa mapearCursor(Cursor cursor) {
        Empresa empresa = new Empresa();
        empresa.setId(cursor.getInt(0));
        empresa.setId_remoto(cursor.getInt(1));
        empresa.setNombre(cursor.getString(2));
        empresa.setTelefonos(cursor.getString(3));
        empresa.setDomicilio(cursor.getString(4));
        empresa.setObservaciones(cursor.getString(5));
        empresa.setContacto(cursor.getString(6));
        empresa.setAbreviatura(cursor.getString(7));
        empresa.setEstado(cursor.getInt(8));
        return empresa;
    }
}