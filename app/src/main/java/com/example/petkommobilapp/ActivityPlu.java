package com.example.petkommobilapp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petkommobilapp.ADAPTER.PcTusReyonListesiAdapter;
import com.example.petkommobilapp.DATA.PCTUS_REYON;
import com.example.petkommobilapp.REPOSITORY.PluRepository;

import java.util.List;

public class ActivityPlu extends AppCompatActivity {

    Button btnKapat;
    static Activity activity;
    static Context context;
    private static List<PCTUS_REYON> _list;
    private static ListView exampleRecyclerView;

    PluRepository pluRepo;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plu);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        btnKapat = (Button) findViewById(R.id.btnKapat);
        activity = this;
        context = getApplicationContext();

        pluRepo = new PluRepository();

        _list = pluRepo.getPluReyonList();

        exampleRecyclerView = (ListView) findViewById(R.id.list_item);

        PcTusReyonListesiAdapter adaptor = new PcTusReyonListesiAdapter(activity, _list, context);
        exampleRecyclerView.setAdapter(adaptor);


        btnKapat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ActivityPlu.super.onBackPressed();
            }
        });


        exampleRecyclerView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                PCTUS_REYON _views = _list.get(i);
                ActivityPluUrun._pctus_reyon_recno = _views.getPctusr_recno();
                Intent intent = new Intent(ActivityPlu.this, ActivityPluUrun.class);
                startActivity(intent);
            }
        });
    }
}