package com.example.evarkadas;

import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v7.widget.CardView;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.List;

public class rvAdapter extends RecyclerView.Adapter<rvAdapter.CardViewTasarimTutucu> {
    public static Context mContext;
    public static List<ilanlar> ilanlarList;

    public rvAdapter(Context mContext, List<ilanlar> ilanlarList) {
        this.mContext=mContext;
        this.ilanlarList=ilanlarList;
    }

    public class CardViewTasarimTutucu extends RecyclerView.ViewHolder{
        public CardView ilanCardView;
        public TextView textViewCKonum, textViewEvSahip, textViewCKira, textViewCDepozito, textViewCAraCins, textViewCKalCins;

        public CardViewTasarimTutucu(View view){
            super(view);
            ilanCardView=view.findViewById(R.id.ilanCardView);
            textViewCKonum=view.findViewById(R.id.textViewCKonum);
            textViewEvSahip=view.findViewById(R.id.textViewEvSahip);
            textViewCKira=view.findViewById(R.id.textViewCKira);
            textViewCDepozito=view.findViewById(R.id.textViewCDepozito);
            textViewCAraCins=view.findViewById(R.id.textViewCAraCins);
            textViewCKalCins=view.findViewById(R.id.textViewCKalCins);
        }

    }

    @NonNull
    @Override
    public CardViewTasarimTutucu onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View itemView= LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.card_tasarim,viewGroup,false);
        return new CardViewTasarimTutucu(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull CardViewTasarimTutucu cardViewTasarimTutucu, int i) {
        final ilanlar ilan=ilanlarList.get(i);
        cardViewTasarimTutucu.textViewCKonum.setText(ilan.il+" "+ilan.ilce);
        cardViewTasarimTutucu.textViewEvSahip.setText("Ev Sahibi: "+ilan.getUye().getAd()+" "+ilan.getUye().getSoyad());
        cardViewTasarimTutucu.textViewCKira.setText("Kira: "+ilan.kira);
        cardViewTasarimTutucu.textViewCDepozito.setText("Depozito: "+ilan.depozito);
        cardViewTasarimTutucu.textViewCAraCins.setText(ilan.aranan_cinsiyet);
        cardViewTasarimTutucu.textViewCKalCins.setText(ilan.kalan_cinsiyet);


        cardViewTasarimTutucu.ilanCardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(mContext,ilanDetayActivity.class);
                intent.putExtra("nesne",ilan);
                mContext.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return ilanlarList.size();
    }



}
