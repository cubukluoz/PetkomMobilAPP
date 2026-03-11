package com.example.petkommobilapp;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.petkommobilapp.ADAPTER.FaturaListesiAdapter;
import com.example.petkommobilapp.ADAPTER.PiyasaListAdapter;
import com.example.petkommobilapp.REPOSITORY.PiyasaRepository;
import com.example.petkommobilapp.VIEW.FaturaKartView;
import com.example.petkommobilapp.VIEW.PiyasaListView;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class ActivityaPiyasa extends AppCompatActivity {
    DatePickerDialog datePickerDialog;
    static List<PiyasaListView> _piyasa;
    static Activity activity;
    static Context context;
    static ListView exampleRecyclerView;
    PiyasaRepository piyasaRepo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitya_piyasa);

        piyasaRepo = new PiyasaRepository();
        activity = this;
        context = getApplicationContext();
        Button btnYeni = (Button) findViewById(R.id.btnYeni);
        Button btnCariEkle = (Button) findViewById(R.id.btnCariEkle);
        Button btnEFTListesi = (Button) findViewById(R.id.btnEFTListesi);
        Button btnExcel = (Button) findViewById(R.id.btnExcelAl);

        btnEFTListesi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(ActivityaPiyasa.this, ActivityEftListesi.class);
                startActivity(intent);

            }
        });

        btnYeni.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(ActivityaPiyasa.this, ActivityPiyasaEkle.class);
                startActivity(intent);

            }
        });

        btnCariEkle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ActivityHizliTahsilat.cariAc();
                ActivityHizliTahsilat.setOzelKod("P");
                Intent intent = new Intent(ActivityaPiyasa.this, ActivityHizliTahsilat.class);
                startActivity(intent);

            }
        });

        btnExcel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityaPiyasa.this, ActivityPiyasaExcel.class);
                startActivity(intent);

            }
        });

        _piyasa = piyasaRepo.getListV2();
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);

        loadData();

        exampleRecyclerView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                PiyasaListView piyasa_ = _piyasa.get(position);
                ActivityPiyasaHareket.send(piyasa_);
                Intent intent = new Intent(activity, ActivityPiyasaHareket.class);
                startActivity(intent);
            }
        });





    }

    public static void loadData() {
        PiyasaListAdapter adaptor = new PiyasaListAdapter(activity, _piyasa, context);
        exampleRecyclerView.setAdapter(adaptor);
    }
}