package com.example.evarkadas;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

public class ilanlarDAO {
    public ArrayList<ilanlar> tumIlanlar(Veritabani vt){
        ArrayList<ilanlar> ilanlarArrayList =new ArrayList<>();
        SQLiteDatabase db=vt.getWritableDatabase();
        Cursor c =db.rawQuery("SELECT * FROM ilanlar, uyeler WHERE ilanlar.uye_id=uyeler.id",null);
        while (c.moveToNext()){
            uyeler uye=new uyeler(c.getInt(c.getColumnIndex("id")),c.getString(c.getColumnIndex("ad")),c.getString(c.getColumnIndex("soyad")),
                    c.getString(c.getColumnIndex("email")),c.getString(c.getColumnIndex("sifre")),c.getString(c.getColumnIndex("dogum")),
                    c.getString(c.getColumnIndex("cinsiyet")),c.getString(c.getColumnIndex("sigara")),c.getString(c.getColumnIndex("alkol")),
                    c.getString(c.getColumnIndex("meslek")),c.getString(c.getColumnIndex("beslenme")));
            ilanlar ilan=new ilanlar(c.getInt(c.getColumnIndex("id")),uye,c.getString(c.getColumnIndex("il")),
                    c.getString(c.getColumnIndex("ilce")),c.getString(c.getColumnIndex("kira")),c.getString(c.getColumnIndex("kat")),
                    c.getString(c.getColumnIndex("esya")),c.getString(c.getColumnIndex("ozel_oda")),c.getString(c.getColumnIndex("aranan_cinsiyet")),
                    c.getString(c.getColumnIndex("kalan_cinsiyet")),c.getString(c.getColumnIndex("depozito")),c.getString(c.getColumnIndex("kalan_kisi")),
                    c.getString(c.getColumnIndex("sigara")),c.getString(c.getColumnIndex("detay")));
            ilanlarArrayList.add(ilan);
        }
        return ilanlarArrayList;
    }

    public void ilanEkle(Veritabani vt, String il, String ilce, String kira, String kat, String esya, String ozel_oda, String aranan_cinsiyet, String kalan_cinsiyet,
                         String depozito, String kalan_kisi, String sigara, String detay, int uye_id){

        SQLiteDatabase db=vt.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("il",il);
        values.put("ilce",ilce);
        values.put("kira",kira);
        values.put("kat",kat);
        values.put("esya",esya);
        values.put("ozel_oda",ozel_oda);
        values.put("aranan_cinsiyet",aranan_cinsiyet);
        values.put("kalan_cinsiyet",kalan_cinsiyet);
        values.put("depozito",depozito);
        values.put("kalan_kisi",kalan_kisi);
        values.put("sigara",sigara);
        values.put("detay",detay);
        values.put("uye_id",uye_id);
        db.insert("ilanlar",null,values);
        db.close();
    }

    public ArrayList<ilanlar> arananIlanlar(Veritabani vt, String sehir){
        ArrayList<ilanlar> ilanlarArrayList =new ArrayList<>();
        SQLiteDatabase db=vt.getWritableDatabase();
        Cursor c =db.rawQuery("SELECT * FROM ilanlar, uyeler WHERE ilanlar.uye_id=uyeler.id AND il like'%"+sehir+"%' ",null);
        while (c.moveToNext()){
            uyeler uye=new uyeler(c.getInt(c.getColumnIndex("id")),c.getString(c.getColumnIndex("ad")),c.getString(c.getColumnIndex("soyad")),
                    c.getString(c.getColumnIndex("email")),c.getString(c.getColumnIndex("sifre")),c.getString(c.getColumnIndex("dogum")),
                    c.getString(c.getColumnIndex("cinsiyet")),c.getString(c.getColumnIndex("sigara")),c.getString(c.getColumnIndex("alkol")),
                    c.getString(c.getColumnIndex("meslek")),c.getString(c.getColumnIndex("beslenme")));
            ilanlar ilan=new ilanlar(c.getInt(c.getColumnIndex("id")),uye,c.getString(c.getColumnIndex("il")),
                    c.getString(c.getColumnIndex("ilce")),c.getString(c.getColumnIndex("kira")),c.getString(c.getColumnIndex("kat")),
                    c.getString(c.getColumnIndex("esya")),c.getString(c.getColumnIndex("ozel_oda")),c.getString(c.getColumnIndex("aranan_cinsiyet")),
                    c.getString(c.getColumnIndex("kalan_cinsiyet")),c.getString(c.getColumnIndex("depozito")),c.getString(c.getColumnIndex("kalan_kisi")),
                    c.getString(c.getColumnIndex("sigara")),c.getString(c.getColumnIndex("detay")));
            ilanlarArrayList.add(ilan);
        }
        return ilanlarArrayList;
    }
}
