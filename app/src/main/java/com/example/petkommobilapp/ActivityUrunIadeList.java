package com.example.petkommobilapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.petkommobilapp.ADAPTER.UrunIadeListesiAdapter;
import com.example.petkommobilapp.DATA.STOK_IADE;
import com.example.petkommobilapp.DATA.STOK_IADE_KART;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokIadeRepository;
import com.example.petkommobilapp.VIEW.Kullanicilar;

import java.util.ArrayList;
import java.util.List;

public class ActivityUrunIadeList extends AppCompatActivity {

    StokIadeRepository stokIadeRepo;

    public ActivityUrunIadeList() {
        stokIadeRepo = new StokIadeRepository();
    }

    Button btnYeni;
    ListView listView;

    @Override
    protected void onStart() {
        super.onStart();
        List<STOK_IADE_KART> list = stokIadeRepo.getlist();
        List<STOK_IADE_KART> list2 = new ArrayList<>();


        Kullanicilar _plasiyer = HelpersRepository.isLogin();

        if (_plasiyer != null) {
            if (_plasiyer.getYetki() == 2) {
                for (STOK_IADE_KART ss:
                        list) {
                    if(ss.isTamamlandi())
                        continue;

                    list2.add(ss);
                }

                UrunIadeListesiAdapter adapter = new UrunIadeListesiAdapter(ActivityUrunIadeList.this, list2);
                listView.setAdapter(adapter);
            }
        }else{
            list2.addAll(list);
            UrunIadeListesiAdapter adapter = new UrunIadeListesiAdapter(ActivityUrunIadeList.this, list2);
            listView.setAdapter(adapter);
        }





    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_urun_iade_list);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        btnYeni = (Button) findViewById(R.id.btnYeni);

        btnYeni.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityUrunIadeList.this, ActivityUrunIade.class);
                startActivity(intent);
            }
        });


        listView=(ListView) findViewById(R.id.list_item);

        List<STOK_IADE_KART> list = stokIadeRepo.getlist();
        UrunIadeListesiAdapter adapter = new UrunIadeListesiAdapter(ActivityUrunIadeList.this, list);

        listView.setAdapter(adapter);
    }
}