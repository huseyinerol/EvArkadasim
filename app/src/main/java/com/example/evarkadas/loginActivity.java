package com.example.evarkadas;

import android.content.Intent;
import android.content.SharedPreferences;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class loginActivity extends AppCompatActivity {

    public static EditText txtKullanici;
    public static EditText txtSifre;
    public static Button btnGiris, buttonKayitOl;
    public static SharedPreferences sp;
    public static SharedPreferences.Editor editor;
    public int uye_id;
    public String email,sifre;
    public static uyeler uye;
    public static ArrayList<uyeler> uyelerArrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        txtKullanici=(EditText) findViewById(R.id.txtKullanici);
        txtSifre=(EditText) findViewById(R.id.txtSifre);
        btnGiris=(Button) findViewById(R.id.btnGiris);
        buttonKayitOl=(Button)findViewById(R.id.buttonKayitOl);

        sp=getSharedPreferences("LoginSession",MODE_PRIVATE);
        editor=sp.edit();

        uye_id=sp.getInt("id",-1);
        final Veritabani vt=new Veritabani(this);

        if(uye_id!=-1){
            startActivity(new Intent(loginActivity.this,MainActivity.class));
        }

        btnGiris.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                email=txtKullanici.getText().toString().trim();
                sifre=txtSifre.getText().toString().trim();
                uye=new uyelerDAO().uyeCek(vt,email,sifre);

                if(email.equals(uye.getEmail()) && sifre.equals(uye.getSifre())){
                    editor.putInt("id",uye.getUye_id());
                    editor.commit();

                    Intent intent=new Intent(loginActivity.this,MainActivity.class);
                    startActivity(intent);
                    finish();
                }
                else{
                  Toast.makeText(getApplicationContext(),"Kullanıcı Adı veya Şifre Yanlış",Toast.LENGTH_LONG).show();
                }
            }
        });
        buttonKayitOl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(loginActivity.this,kayitActivity.class));
            }
        });
    }
}
