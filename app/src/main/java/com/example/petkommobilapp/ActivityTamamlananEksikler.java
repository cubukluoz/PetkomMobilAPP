package com.example.petkommobilapp;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petkommobilapp.ADAPTER.TamamlananEksikListesiAdapter;
import com.example.petkommobilapp.DATA.STOK_EKSIK_KART;
import com.example.petkommobilapp.REPOSITORY.StokEksikRepository;

import java.util.List;

public class ActivityTamamlananEksikler extends AppCompatActivity {

    StokEksikRepository proRepo;
    private static ListView exampleRecyclerView;
    List<STOK_EKSIK_KART> _view;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tamamlanan_eksikler);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        proRepo = new StokEksikRepository();
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);
        _view = proRepo.getStokEksikKartListesi();




        TamamlananEksikListesiAdapter adaptor = new TamamlananEksikListesiAdapter(this, _view, getApplicationContext());
        exampleRecyclerView.setAdapter(adaptor);

    }
}