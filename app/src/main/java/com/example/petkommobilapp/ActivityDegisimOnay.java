package com.example.petkommobilapp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.petkommobilapp.ADAPTER.FaturaListesiAdapter;
import com.example.petkommobilapp.ADAPTER.StokDegisimTalepListAdapter;
import com.example.petkommobilapp.REPOSITORY.StokDegisimRepository;
import com.example.petkommobilapp.VIEW.StokDegisimViewList;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;

import java.io.Console;
import java.util.List;

public class ActivityDegisimOnay extends AppCompatActivity {
    static StokDegisimRepository stokDegisimRepo;
    static Context context;
    static Activity activity;

    static ListView exampleRecyclerView;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_degisim_onay);


        activity = this;
        context = getApplicationContext();
        stokDegisimRepo = new StokDegisimRepository();

        exampleRecyclerView = (ListView) findViewById(R.id.list_item);

        List<StokDegisimViewList> list = stokDegisimRepo.getList();
        StokDegisimTalepListAdapter adaptor = new StokDegisimTalepListAdapter(ActivityDegisimOnay.this, list, getApplicationContext());
        try {
            exampleRecyclerView.setAdapter(adaptor);
        } catch (Exception e) {
            String error = e.getMessage();
        }


        exampleRecyclerView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                StokDegisimViewList _views = list.get(position);
                ActivityStokDegisimOnayList.setKullanici(_views.getKullanici());
                Intent intent = new Intent(ActivityDegisimOnay.this, ActivityStokDegisimOnayList.class);
                startActivity(intent);
            }
        });
    }
}