package com.example.petkommobilapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivityReyonTanimlamalari extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reyon_tanimlamalari);


        Button btnReyonlar = (Button) findViewById(R.id.btnReyonlar);
        Button btnGruplar = (Button) findViewById(R.id.btnGruplar);
        Button btnAltGruplar = (Button) findViewById(R.id.btnAltGrup);
        Button btnAltGruplar2 = (Button) findViewById(R.id.btnAltGrup2);

        btnReyonlar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityReyonTanimlamalari.this, ActivityReyonlar.class);
                startActivity(intent);
            }
        });

        btnGruplar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityReyonTanimlamalari.this, ActivityGrup.class);
                startActivity(intent);
            }
        });

        btnAltGruplar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityReyonTanimlamalari.this, ActivityAltGrup.class);
                startActivity(intent);
            }
        });

        btnAltGruplar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityReyonTanimlamalari.this, ActivityAltGrup2.class);
                startActivity(intent);
            }
        });

    }
}