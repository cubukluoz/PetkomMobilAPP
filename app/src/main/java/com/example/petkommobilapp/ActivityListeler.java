package com.example.petkommobilapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class ActivityListeler extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listeler);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        CardView btnEnvanterListesi = (CardView) findViewById(R.id.btnEnvanterListesi);
        CardView btnCariHesapBakiye = (CardView) findViewById(R.id.btnCariHesapBakiyeListe);
        CardView btnFaturaListesi = (CardView) findViewById(R.id.btnFaturaListesi);
        CardView btnAlacakTakip = (CardView) findViewById(R.id.btnCariTahsilatlar);
        CardView btnCari = (CardView) findViewById(R.id.btnCariler);
        CardView btnHizliTahsilat = (CardView) findViewById(R.id.btnHizliTahsilat);
        CardView btnPiyasa = (CardView) findViewById(R.id.btnPiyasa);


        btnEnvanterListesi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ActivityListeler.this, ActivityStokEksikEnvanter.class);
                startActivity(intent);
            }
        });

        btnCariHesapBakiye.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ActivityListeler.this, ActivityCariHesapBakiyeListesi.class);
                //Intent intent = new Intent(ActivityListeler.this, ActivityPetkomCariList.class);
                startActivity(intent);
            }
        });

        btnFaturaListesi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ActivityListeler.this, ActivityFaturaListesi.class);
                startActivity(intent);
            }
        });

        btnAlacakTakip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ActivityListeler.this, ActivityPetkomCariList.class);
                startActivity(intent);
            }
        });

        btnCari.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ActivityListeler.this, ActivityCari.class);
                startActivity(intent);
            }
        });

        btnHizliTahsilat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ActivityListeler.this, ActivityHizliTahsilat.class);
                startActivity(intent);
            }
        });

        btnPiyasa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ActivityListeler.this, ActivityaPiyasa.class);
                startActivity(intent);
            }
        });

    }
}