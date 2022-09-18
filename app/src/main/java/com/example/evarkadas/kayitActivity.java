package com.example.evarkadas;

import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Calendar;

public class kayitActivity extends AppCompatActivity {

    public static EditText editTextAd, editTextSoyad, editTextEmail, editTextSifre, editTextSifre2, editTextDogum;
    public static Spinner spinnerCinsiyet, spinnerMeslek, spinnerSigara, spinnerAlkol, spinnerBeslenme;
    public static Button buttonKayit;
    public static Veritabani vt;

    public static ArrayList<String> cinsiyet = new ArrayList<String>();
    public static ArrayList<String> meslek = new ArrayList<String>();
    public static ArrayList<String> sigara = new ArrayList<String>();
    public static ArrayList<String> alkol = new ArrayList<String>();
    public static ArrayList<String> beslenme = new ArrayList<String>();
    public static ArrayAdapter<String> arrayAdapter, arrayAdapter2, arrayAdapter3, arrayAdapter4, arrayAdapter5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kayit);

        vt=new Veritabani(this);
        editTextAd = (EditText) findViewById(R.id.editTextAd);
        editTextSoyad = (EditText) findViewById(R.id.editTextSoyad);
        editTextEmail = (EditText) findViewById(R.id.editTextEmail);
        editTextSifre = (EditText) findViewById(R.id.editTextSifre);
        editTextSifre2 = (EditText) findViewById(R.id.editTextSifre2);
        editTextDogum = (EditText) findViewById(R.id.editTextDogum);
        spinnerCinsiyet = (Spinner) findViewById(R.id.spinnerCinsiyet);
        spinnerMeslek = (Spinner) findViewById(R.id.spinnerMeslek);
        spinnerSigara = (Spinner) findViewById(R.id.spinnerSigara);
        spinnerAlkol = (Spinner) findViewById(R.id.spinnerAlkol);
        spinnerBeslenme = (Spinner) findViewById(R.id.spinnerBeslenme);
        buttonKayit = (Button) findViewById(R.id.buttonKayit);

        cinsiyet.add("Erkek"); cinsiyet.add("Kadın");
        meslek.add("Öğrenci"); meslek.add("Öğretmen"); meslek.add("Memur");
        sigara.add("Sigara Kullanmıyorum"); sigara.add("Sigara Kullanıyorum");
        alkol.add("Alkol Kullanmıyorum"); alkol.add("Alkol Bazen Kullanıyorum"); alkol.add("Alkol Kullanıyorum");
        beslenme.add("Vegan yada Vejeteryan Değilim"); beslenme.add("Veganım"); beslenme.add("Vejeteryanım");
        arrayAdapter = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1, android.R.id.text1, cinsiyet);
        arrayAdapter2 = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1, android.R.id.text1, meslek);
        arrayAdapter3 = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1, android.R.id.text1, sigara);
        arrayAdapter4 = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1, android.R.id.text1, alkol);
        arrayAdapter5 = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1, android.R.id.text1, beslenme);
        spinnerCinsiyet.setAdapter(arrayAdapter); spinnerMeslek.setAdapter(arrayAdapter2); spinnerSigara.setAdapter(arrayAdapter3);
        spinnerAlkol.setAdapter(arrayAdapter4); spinnerBeslenme.setAdapter(arrayAdapter5);

        /*editTextDogum.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar calendar = Calendar.getInstance();
                int yil = calendar.get(Calendar.YEAR);
                int ay = calendar.get(Calendar.MONTH);
                int gun = calendar.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePicker;
                datePicker = new DatePickerDialog(getApplicationContext(), new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        editTextDogum.setText(dayOfMonth + "/" + month + "/" + year);
                    }
                }, yil, ay, gun);
                datePicker.setTitle("Tarih Seçiniz");
                datePicker.setButton(DialogInterface.BUTTON_POSITIVE, "Ayarla", datePicker);
                datePicker.setButton(DialogInterface.BUTTON_NEGATIVE, "İptal", datePicker);
                datePicker.show();
            }
        });*/

        buttonKayit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(editTextSifre.getText().toString().equals(editTextSifre2.getText().toString())&&editTextEmail.getText().toString()==null) {
                    String ad = editTextAd.getText().toString().trim();
                    String soyad = editTextSoyad.getText().toString().trim();
                    String email = editTextEmail.getText().toString().trim();
                    String sifre = editTextSifre.getText().toString().trim();
                    String dogum = editTextDogum.getText().toString().trim();
                    String cinsiyet = spinnerCinsiyet.getSelectedItem().toString();
                    String meslek = spinnerMeslek.getSelectedItem().toString();
                    String sigara = spinnerSigara.getSelectedItem().toString();
                    String alkol = spinnerAlkol.getSelectedItem().toString();
                    String beslenme = spinnerBeslenme.getSelectedItem().toString();

                    new uyelerDAO().uyeEkle(vt,ad,soyad,email,sifre,dogum,cinsiyet,sigara,alkol,meslek,beslenme);

                    startActivity(new Intent(kayitActivity.this,loginActivity.class));
                    Toast.makeText(getApplicationContext(),"Kayıt Tamamlandı",Toast.LENGTH_LONG).show();
                    finish();
                }
                else {
                    Toast.makeText(getApplicationContext(),"Bilgilerde Hata Var Gözden Geçirin!",Toast.LENGTH_LONG).show();
                }

            }
        });

    }
}
