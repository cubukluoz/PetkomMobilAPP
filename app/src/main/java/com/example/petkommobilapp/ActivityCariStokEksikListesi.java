package com.example.petkommobilapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petkommobilapp.ADAPTER.StokCariEksikListesiAdapter;
import com.example.petkommobilapp.REPOSITORY.StokEksikRepository;
import com.example.petkommobilapp.VIEW.viewStokCariEksikListesi;

import java.util.List;

public class ActivityCariStokEksikListesi extends AppCompatActivity {

    StokEksikRepository proRepo;
    private static ListView exampleRecyclerView;
    List<viewStokCariEksikListesi> _view;


    @Override
    protected void onStart() {
        _view = proRepo.getStokCariEksikListesi();
        if (_view == null)
            super.onStart();


        if (_view.size() == 0) {

            TextView txtResult = findViewById(R.id.txtResult);
            txtResult.setVisibility(View.VISIBLE);


            super.onStart();

        }
        StokCariEksikListesiAdapter adaptor = new StokCariEksikListesiAdapter(this, _view, getApplicationContext());
        exampleRecyclerView.setAdapter(adaptor);
        super.onStart();
    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(ActivityCariStokEksikListesi.this, MainActivity.class);
        startActivity(intent);
        super.onBackPressed();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cari_stok_eksik_listesi);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        proRepo = new StokEksikRepository();
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);
        _view = proRepo.getStokCariEksikListesi();

        if (_view == null)
            return;


        if (_view.size() == 0) {

            TextView txtResult = findViewById(R.id.txtResult);
            txtResult.setVisibility(View.VISIBLE);


            return;

        }

        StokCariEksikListesiAdapter adaptor = new StokCariEksikListesiAdapter(this, _view, getApplicationContext());
        exampleRecyclerView.setAdapter(adaptor);


        exampleRecyclerView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                viewStokCariEksikListesi model = _view.get(i);


                Intent intent = new Intent(ActivityCariStokEksikListesi.this, ActivityStokEksikHareketListesi.class);
                intent.putExtra("cariKod", model.getCari_kod());
                intent.putExtra("cariUnvan", model.getCari_unvan());
                startActivity(intent);


            }
        });
    }
}