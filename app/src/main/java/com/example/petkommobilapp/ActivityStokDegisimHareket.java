package com.example.petkommobilapp;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.petkommobilapp.ADAPTER.StokDegisimHareketListAdapter;
import com.example.petkommobilapp.ADAPTER.StokDegisimOnayListAdapter;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokDegisimRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.StokDegisimOnayViewList;

import java.util.List;

public class ActivityStokDegisimHareket extends AppCompatActivity {


    static StokDegisimRepository stokDegisimRepo;
    static Context context;
    static Activity activity;
    static StokRepository stokRepo;
    static ListView exampleRecyclerView;
    static List<StokDegisimOnayViewList> list;
    static String kullanici;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_stok_degisim_hareket);

        activity = this;
        context = getApplicationContext();
        stokDegisimRepo = new StokDegisimRepository();
        stokRepo = new StokRepository();
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);

        Kullanicilar kullaniciModel = HelpersRepository.isLogin();
        kullanici = kullaniciModel.getAdSoyad();

        list = stokDegisimRepo.getOnayList(kullanici);
        StokDegisimHareketListAdapter adaptor = new StokDegisimHareketListAdapter(ActivityStokDegisimHareket.this, list, getApplicationContext(), false, false);
        exampleRecyclerView.setAdapter(adaptor);


    }
}