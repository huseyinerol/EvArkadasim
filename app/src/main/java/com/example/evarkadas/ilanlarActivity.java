package com.example.evarkadas;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import java.util.ArrayList;

public class ilanlarActivity extends AppCompatActivity {
    public static Toolbar toolbarIlanlar;
    public static RecyclerView rv;
    public static ArrayList<ilanlar> ilanlarList;
    public static rvAdapter adapter;
    public static ilanlar ilan;
    public static uyeler uye;
    public static Veritabani vt;
    public static SharedPreferences sp;
    public static SharedPreferences.Editor editor;
    public int uye_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ilanlar);

        toolbarIlanlar = (Toolbar)findViewById(R.id.toolbarIlanlar);
        toolbarIlanlar.setTitle("EV ARKADAŞIM");
        toolbarIlanlar.setLogo(R.drawable.logo);
        toolbarIlanlar.setTitleTextColor(Color.WHITE);
        setSupportActionBar(toolbarIlanlar);

        rv=(RecyclerView) findViewById(R.id.rv);
        rv.setHasFixedSize(true);
        rv.setLayoutManager(new LinearLayoutManager(this));

        sp=getSharedPreferences("LoginSession",MODE_PRIVATE);
        editor=sp.edit();
        uye_id=sp.getInt("id",-1);
        vt=new Veritabani(this);

        String sehir=(String) getIntent().getSerializableExtra("nesne");
        if (sehir!=null){
            ilanlarList=new ilanlarDAO().arananIlanlar(vt,sehir);
            adapter=new rvAdapter(this,ilanlarList);
            rv.setAdapter(adapter);
        }
        else{
            ilanlarList=new ilanlarDAO().tumIlanlar(vt);
            adapter=new rvAdapter(this,ilanlarList);
            rv.setAdapter(adapter);
        }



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
                startActivity(new Intent(ilanlarActivity.this,MainActivity.class));
                return true;
            case R.id.action_ilanlar:
                Toast.makeText(getApplicationContext(),"İlanlar Sayfasında Bulunuyorsunuz",Toast.LENGTH_SHORT).show();
                return true;
            case R.id.action_oturum:
                startActivity(new Intent(ilanlarActivity.this,loginActivity.class));
                return true;
            case R.id.action_evKayit:
                startActivity(new Intent(ilanlarActivity.this, evKayitActivity.class));
                return true;
            case R.id.action_cikis:
                editor.remove("id");
                editor.commit();
                startActivity(new Intent(ilanlarActivity.this, MainActivity.class));
                finish();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
}
