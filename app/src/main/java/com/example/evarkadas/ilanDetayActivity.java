package com.example.evarkadas;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class ilanDetayActivity extends AppCompatActivity {
    public static Toolbar toolbarDetay;
    public static TextView textViewDKonum,textViewDKira,textViewDDepozito,textViewDKat,textViewDEsya,textViewDOzelOda,textViewDSigara,textViewDAraCins,textViewDKalCins,textViewDDetay;
    public static Button buttonIstek;
    public static ilanlar gelenIlan;
    public static int ev_id;
    public static SharedPreferences sp;
    public static SharedPreferences.Editor editor;
    public int uye_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ilan_detay);
        toolbarDetay=(Toolbar)findViewById(R.id.toolbarDetay);
        toolbarDetay.setTitle("EV ARKADAŞIM");
        toolbarDetay.setLogo(R.drawable.logo);
        toolbarDetay.setTitleTextColor(Color.WHITE);
        setSupportActionBar(toolbarDetay);

        sp=getSharedPreferences("LoginSession",MODE_PRIVATE);
        editor=sp.edit();
        uye_id=sp.getInt("id",-1);
        textViewDKonum = (TextView) findViewById(R.id.textViewDKonum);
        textViewDKira = (TextView) findViewById(R.id.textViewDKira);
        textViewDDepozito = (TextView) findViewById(R.id.textViewDDepozito);
        textViewDKat = (TextView) findViewById(R.id.textViewDKat);
        textViewDEsya = (TextView) findViewById(R.id.textViewDEsya);
        textViewDOzelOda = (TextView) findViewById(R.id.textViewDOzelOda);
        textViewDSigara = (TextView) findViewById(R.id.textViewDSigara);
        textViewDAraCins = (TextView) findViewById(R.id.textViewDAraCins);
        textViewDKalCins = (TextView) findViewById(R.id.textViewDKalCins);
        textViewDDetay = (TextView) findViewById(R.id.textViewDDetay);
        buttonIstek=(Button) findViewById(R.id.buttonIstek);

        gelenIlan=(ilanlar) getIntent().getSerializableExtra("nesne");
        textViewDKonum.setText(gelenIlan.getIl()+" "+gelenIlan.getIlce());
        textViewDKira.setText("Kira: "+gelenIlan.getKira());
        textViewDDepozito.setText("Depozito: "+gelenIlan.getDepozito());
        textViewDKat.setText("Evin Katı: "+gelenIlan.getKat());
        textViewDEsya.setText(gelenIlan.getEsya());
        textViewDOzelOda.setText(gelenIlan.getOzel_oda());
        textViewDSigara.setText(gelenIlan.getSigara());
        textViewDAraCins.setText("Aranılan Cinsiyet :"+gelenIlan.getAranan_cinsiyet());
        textViewDKalCins.setText("Kalanların Cinsiyeti :"+gelenIlan.getKalan_cinsiyet());
        textViewDDetay.setText("Detay :"+gelenIlan.getDetay());
        ev_id=gelenIlan.getId();

        buttonIstek.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ilanDetayActivity.this,MainActivity.class));
                Toast.makeText(getApplicationContext(),"İstek Gönderildi",Toast.LENGTH_LONG).show();
            }
        });

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar_menu, menu);
        if (uye_id!=-1){
            menu.findItem(R.id.action_oturum).setVisible(false);
            menu.findItem(R.id.action_evKayit).setVisible(true);
            menu.findItem(R.id.action_cikis).setVisible(true);
        }
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()){
            case R.id.action_home:
                startActivity(new Intent(ilanDetayActivity.this,MainActivity.class));
                return true;
            case R.id.action_ilanlar:
                startActivity(new Intent(ilanDetayActivity.this,ilanlarActivity.class));
                return true;
            case R.id.action_oturum:
                startActivity(new Intent(ilanDetayActivity.this,loginActivity.class));
                return true;
            case R.id.action_evKayit:
                startActivity(new Intent(ilanDetayActivity.this, evKayitActivity.class));
                return true;
            case R.id.action_cikis:
                editor.remove("id");
                editor.commit();
                startActivity(new Intent(ilanDetayActivity.this, MainActivity.class));
                finish();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
}
