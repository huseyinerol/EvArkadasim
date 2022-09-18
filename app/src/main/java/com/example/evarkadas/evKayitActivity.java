package com.example.evarkadas;

import android.content.Intent;
import android.content.SharedPreferences;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.Arrays;
import java.util.List;

public class evKayitActivity extends AppCompatActivity {

    public static Spinner spinnerIl, spinnerIlce, spinnerEsya, spinnerOzelOda, spinnerArananCinsiyet, spinnerKalanCinsiyet, spinnerSigaraIcme;
    public static EditText editTextKira, editTextKat, editTextDepozito, editTextKalanKisi, editTextDetay;
    public static Button buttonEvKayit;
    public static SharedPreferences sp;
    public static SharedPreferences.Editor editor;
    public int uye_id;

    public static Veritabani vt;
    public static uyeler uye;

    public static String[] il = {"Ankara", "İstanbul", "İzmir"};
    public static String[] ilce = {"Merkez", "Çankaya", "Gölbaşı"};
    public static String[] esya = {"Eşya Yok", "Eşya Var"};
    public static String[] ozelOda = {"Özel Oda Var", "Özel Oda Yok"};
    public static String[] arananCinsiyet = {"Arananılan Cinsiyet Erkek", "Arananılan Cinsiyet Kadın"};
    public static String[] kalanCinsiyet = {"Kalanların Cinsiyeti Erkek", "Kalanların Cinsiyeti Kadın"};
    public static String[] sigaraIcme = {"Sigara İçilebilir", "Sigara İçilemez"};

    public static ArrayAdapter<String> adapterIl, adapterIlce, adapterEsya, adapterOzelOda, adapterArananCinsiyet, adapterKalanCinsiyet, adapterSigaraIcme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ev_kayit);

        sp=getSharedPreferences("LoginSession",MODE_PRIVATE);
        editor=sp.edit();
        vt=new Veritabani(this);
        spinnerIl = (Spinner) findViewById(R.id.spinnerIl);
        spinnerIlce = (Spinner) findViewById(R.id.spinnerIlce);
        spinnerEsya = (Spinner) findViewById(R.id.spinnerEsya);
        spinnerOzelOda = (Spinner) findViewById(R.id.spinnerOzelOda);
        spinnerArananCinsiyet = (Spinner) findViewById(R.id.spinnerArananCinsiyet);
        spinnerKalanCinsiyet = (Spinner) findViewById(R.id.spinnerKalanCinsiyet);
        spinnerSigaraIcme = (Spinner) findViewById(R.id.spinnerSigaraIcme);
        editTextKira = (EditText) findViewById(R.id.editTextKira);
        editTextKat = (EditText) findViewById(R.id.editTextKat);
        editTextDepozito = (EditText) findViewById(R.id.editTextDepozito);
        editTextKalanKisi = (EditText) findViewById(R.id.editTextKalanKisi);
        editTextDetay = (EditText) findViewById(R.id.editTextDetay);
        buttonEvKayit=(Button) findViewById(R.id.buttonEvKayit);


        adapterIl = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, il);
        adapterIlce = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, ilce);
        adapterEsya = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, esya);
        adapterOzelOda = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, ozelOda);
        adapterArananCinsiyet = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, arananCinsiyet);
        adapterKalanCinsiyet = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, kalanCinsiyet);
        adapterSigaraIcme = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, sigaraIcme);

        spinnerIl.setAdapter(adapterIl); spinnerIlce.setAdapter(adapterIlce); spinnerEsya.setAdapter(adapterEsya); spinnerOzelOda.setAdapter(adapterOzelOda);
        spinnerArananCinsiyet.setAdapter(adapterArananCinsiyet); spinnerKalanCinsiyet.setAdapter(adapterKalanCinsiyet); spinnerSigaraIcme.setAdapter(adapterSigaraIcme);

        buttonEvKayit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(editTextKira.getText().toString()==null||editTextDepozito.getText().toString()==null) {
                    String il = spinnerIl.getSelectedItem().toString();
                    String ilce = spinnerIlce.getSelectedItem().toString();
                    String esya = spinnerEsya.getSelectedItem().toString();
                    String ozel_oda = spinnerOzelOda.getSelectedItem().toString();
                    String aranan_cinsiyet = spinnerArananCinsiyet.getSelectedItem().toString();
                    String kalan_cinsiyet = spinnerKalanCinsiyet.getSelectedItem().toString();
                    String sigara = spinnerSigaraIcme.getSelectedItem().toString();
                    String kira = editTextKira.getText().toString().trim();
                    String kat = editTextKat.getText().toString().trim();
                    String depozito = editTextDepozito.getText().toString().trim();
                    String kalan_kisi = editTextKalanKisi.getText().toString().trim();
                    String detay = editTextDetay.getText().toString().trim();
                    uye_id = sp.getInt("id", -1);

                    new ilanlarDAO().ilanEkle(vt, il, ilce, kira, kat, esya, ozel_oda, aranan_cinsiyet, kalan_cinsiyet, depozito, kalan_kisi, sigara, detay, uye_id);

                    startActivity(new Intent(evKayitActivity.this, ilanlarActivity.class));
                    Toast.makeText(getApplicationContext(), "Kayıt Tamamlandı", Toast.LENGTH_LONG).show();
                    finish();
                }
                else {
                    Toast.makeText(getApplicationContext(),"Bilgilerde Hata Var Lütfen Gözden Geçirin!",Toast.LENGTH_LONG).show();
                }
            }
        });

    }
}
