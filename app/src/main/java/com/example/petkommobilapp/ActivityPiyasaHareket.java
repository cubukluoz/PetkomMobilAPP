package com.example.petkommobilapp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.petkommobilapp.ADAPTER.PiyasaHareketListAdapter;
import com.example.petkommobilapp.ADAPTER.PiyasaListAdapter;
import com.example.petkommobilapp.DATA.PIYASA;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.FaturaRepository;
import com.example.petkommobilapp.REPOSITORY.PiyasaRepository;
import com.example.petkommobilapp.VIEW.PetkomCariViewList;
import com.example.petkommobilapp.VIEW.PiyasaHareketView;
import com.example.petkommobilapp.VIEW.PiyasaListView;

import java.util.List;

public class ActivityPiyasaHareket extends AppCompatActivity {

    static PiyasaListView piyasa;
    static Activity activity;
    static Context context;
    static ListView exampleRecyclerView;
    PiyasaRepository piyasaRepo;
    List<PiyasaHareketView> _hareket;
    FaturaRepository fatRepo;
    CariRepository cariRepo;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_piyasa_hareket);
        piyasaRepo = new PiyasaRepository();
        activity = this;
        context = getApplicationContext();
        cariRepo = new CariRepository();
        fatRepo = new FaturaRepository();
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);

        Button btnExcel = (Button) findViewById(R.id.btnExcel);
        Button btnPDF = (Button) findViewById(R.id.btnPDF);


        if (piyasa != null) {

            _hareket = piyasaRepo.getHareket(piyasa.getTarih());

            PiyasaHareketListAdapter adaptor = new PiyasaHareketListAdapter(activity, _hareket, context);
            exampleRecyclerView.setAdapter(adaptor);
        }


        exampleRecyclerView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                PiyasaHareketView model = _hareket.get(position);

                PetkomCariViewList result = new PetkomCariViewList();
                result.setCari_unvan1(model.getFircek_cari_unvan1());
                result.setCari_recno(Integer.valueOf(model.getFircek_cari_recno()));
                ActivityHizliTahsilat.SendData(result);
                Intent intent = new Intent(activity, ActivityHizliTahsilat.class);
                startActivity(intent);
            }
        });

        btnExcel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String value = fatRepo.getPiyasaPdf(piyasa.getTarih(), "excel");
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));
                // start activity
                activity.startActivity(intent);
            }
        });

        btnPDF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String value = fatRepo.getPiyasaPdf(piyasa.getTarih(), "pdf");
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));
                // start activity
                activity.startActivity(intent);
            }
        });

    }


    public static void send(PiyasaListView _piyasa) {
        piyasa = _piyasa;
    }
}