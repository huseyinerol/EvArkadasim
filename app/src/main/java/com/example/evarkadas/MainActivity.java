package com.example.evarkadas;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    public static Toolbar toolbar;
    public static Spinner spinnerSehirAra;
    public static Button buttonSehirAra;
    public static SharedPreferences sp;
    public static SharedPreferences.Editor editor;
    public int uye_id;

    public static String[] sehirler = {"Ankara", "İstanbul", "İzmir"};
    public static ArrayAdapter<String> adapterSehir;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        toolbar = (Toolbar)findViewById(R.id.toolbar);
        toolbar.setTitle("EV ARKADAŞIM");
        toolbar.setLogo(R.drawable.logo);
        toolbar.setTitleTextColor(Color.WHITE);
        setSupportActionBar(toolbar);

        sp=getSharedPreferences("LoginSession",MODE_PRIVATE);
        editor=sp.edit();
        uye_id=sp.getInt("id",-1);


        buttonSehirAra=(Button) findViewById(R.id.buttonSehirAra);
        spinnerSehirAra=(Spinner) findViewById(R.id.spinnerSehirAra);
        adapterSehir = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_spinner_dropdown_item, sehirler);
        spinnerSehirAra.setAdapter(adapterSehir);
        buttonSehirAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sehir=String.valueOf(spinnerSehirAra.getSelectedItem());
                Log.e("Seçilen şehir",sehir);
                Intent intent=new Intent(MainActivity.this,ilanlarActivity.class);
                intent.putExtra("nesne",sehir);
                startActivity(intent);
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


            switch (item.getItemId()) {
                case R.id.action_home:
                    Toast.makeText(getApplicationContext(), "Anasayfada Bulunuyorsunuz", Toast.LENGTH_SHORT).show();
                    return true;
                case R.id.action_ilanlar:
                    startActivity(new Intent(MainActivity.this, ilanlarActivity.class));
                    return true;
                case R.id.action_oturum:
                    startActivity(new Intent(MainActivity.this, loginActivity.class));
                    return true;
                case R.id.action_evKayit:
                    startActivity(new Intent(MainActivity.this, evKayitActivity.class));
                    return true;
                case R.id.action_cikis:
                    editor.remove("id");
                    editor.commit();
                    startActivity(new Intent(MainActivity.this, loginActivity.class));
                    finish();
                    return true;
                default:
                    return super.onOptionsItemSelected(item);
            }
        }

}
