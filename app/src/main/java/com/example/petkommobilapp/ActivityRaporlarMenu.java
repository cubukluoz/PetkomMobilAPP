package com.example.petkommobilapp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ActivityRaporlarMenu extends AppCompatActivity {
    static Activity activity;
    static Context context;

    Button btnGenelCiro,btnUrunCiro;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_raporlar_menu);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        activity = this;
        context = getApplicationContext();


        btnGenelCiro=(Button)findViewById(R.id.btnGenelRapor);
        btnUrunCiro=(Button)findViewById(R.id.btnUrunlereGoreCiro);

        btnGenelCiro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, Activity_Genel_Ciro_Raporu.class);
                startActivity(intent);
            }
        });

        btnUrunCiro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, Activity_Urun_Ciro_Raporu.class);
                startActivity(intent);
            }
        });
    }
}