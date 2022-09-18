package com.example.evarkadas;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.widget.Toast;

import java.util.ArrayList;

public class uyelerDAO {
    public ArrayList<uyeler> tumUyeler(Veritabani vt){
        ArrayList<uyeler> uyelerArrayList =new ArrayList<>();
        SQLiteDatabase db=vt.getWritableDatabase();
        Cursor c =db.rawQuery("SELECT * FROM uyeler",null);
        while (c.moveToNext()){
            uyeler uye=new uyeler(c.getInt(c.getColumnIndex("id")),c.getString(c.getColumnIndex("ad")),c.getString(c.getColumnIndex("soyad")),
                    c.getString(c.getColumnIndex("email")),c.getString(c.getColumnIndex("sifre")),c.getString(c.getColumnIndex("dogum")),
                    c.getString(c.getColumnIndex("cinsiyet")),c.getString(c.getColumnIndex("sigara")),c.getString(c.getColumnIndex("alkol")),
                    c.getString(c.getColumnIndex("meslek")),c.getString(c.getColumnIndex("beslenme")));
            uyelerArrayList.add(uye);
        }
        db.close();
        return uyelerArrayList;
    }

    public void uyeEkle(Veritabani vt, String ad, String soyad, String email, String sifre, String dogum, String cinsiyet, String sigara, String alkol, String meslek, String beslenme){
        SQLiteDatabase db=vt.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("ad",ad);
        values.put("soyad",soyad);
        values.put("email",email);
        values.put("sifre",sifre);
        values.put("dogum",dogum);
        values.put("cinsiyet",cinsiyet);
        values.put("sigara",sigara);
        values.put("alkol",alkol);
        values.put("meslek",meslek);
        values.put("beslenme",beslenme);
        db.insert("uyeler",null,values);
        db.close();
    }

    public uyeler uyeCek(Veritabani vt, String email, String sifre){
        uyeler kisi=new uyeler();
        SQLiteDatabase db = vt.getWritableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM uyeler WHERE email ='"+email+"' AND sifre='"+sifre+"'",null);
        while (c.moveToNext()){
             uyeler u=new uyeler(c.getInt(c.getColumnIndex("id")),c.getString(c.getColumnIndex("ad")),c.getString(c.getColumnIndex("soyad")),
                    c.getString(c.getColumnIndex("email")),c.getString(c.getColumnIndex("sifre")),c.getString(c.getColumnIndex("dogum")),
                    c.getString(c.getColumnIndex("cinsiyet")),c.getString(c.getColumnIndex("sigara")),c.getString(c.getColumnIndex("alkol")),
                    c.getString(c.getColumnIndex("meslek")),c.getString(c.getColumnIndex("beslenme")));
             kisi=u;
        }
        db.close();
        return kisi;
    }
}
