package com.example.evarkadas;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class Veritabani extends SQLiteOpenHelper {

    public Veritabani(Context context) {
        super(context, "evarkadas", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS \"uyeler\" (\n" +
                "\t\"id\"\tINTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                "\t\"ad\"\tTEXT,\n" +
                "\t\"soyad\"\tTEXT,\n" +
                "\t\"email\"\tTEXT,\n" +
                "\t\"sifre\"\tTEXT,\n" +
                "\t\"dogum\"\tTEXT,\n" +
                "\t\"cinsiyet\"\tTEXT,\n" +
                "\t\"sigara\"\tTEXT,\n" +
                "\t\"alkol\"\tTEXT,\n" +
                "\t\"meslek\"\tTEXT,\n" +
                "\t\"beslenme\"\tTEXT\n" +
                ");");
        db.execSQL("CREATE TABLE IF NOT EXISTS \"ilanlar\" (\n" +
                "\t\"id\"\tINTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                "\t\"il\"\tTEXT,\n" +
                "\t\"ilce\"\tTEXT,\n" +
                "\t\"kira\"\tTEXT,\n" +
                "\t\"kat\"\tTEXT,\n" +
                "\t\"esya\"\tTEXT,\n" +
                "\t\"ozel_oda\"\tTEXT,\n" +
                "\t\"aranan_cinsiyet\"\tTEXT,\n" +
                "\t\"kalan_cinsiyet\"\tTEXT,\n" +
                "\t\"depozito\"\tTEXT,\n" +
                "\t\"kalan_kisi\"\tTEXT,\n" +
                "\t\"sigara\"\tTEXT,\n" +
                "\t\"detay\"\tTEXT,\n" +
                "\t\"uye_id\"\tINTEGER,\n" +
                "\tFOREIGN KEY(\"uye_id\") REFERENCES \"uyeler\"(\"id\")\n" +
                ");");
        db.execSQL("CREATE TABLE IF NOT EXISTS \"istekler\" (\n" +
                "\t\"id\"\tINTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                "\t\"uye_id\"\tINTEGER,\n" +
                "\t\"ilan_id\"\tINTEGER,\n" +
                "\t\"onay\"\tTEXT,\n" +
                "\tFOREIGN KEY(\"uye_id\") REFERENCES \"uyeler\"(\"id\"),\n" +
                "\tFOREIGN KEY(\"ilan_id\") REFERENCES \"ilanlar\"(\"id\")\n" +
                ");");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS uyeler");
        db.execSQL("DROP TABLE IF EXISTS ilanlar");
        db.execSQL("DROP TABLE IF EXISTS istekler");
        onCreate(db);
    }
}
