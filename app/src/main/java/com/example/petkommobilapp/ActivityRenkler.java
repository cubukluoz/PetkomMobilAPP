package com.example.petkommobilapp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


import com.example.petkommobilapp.ADAPTER.RenkListesiAdapter;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.DATA.RENKLER;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.RenkOperations;

import java.util.ArrayList;
import java.util.List;

public class ActivityRenkler extends AppCompatActivity {
    static Activity activity;

    public static String ARG_PARAM3;
    static Context context;
    RenkOperations renkOp;
    Button btnGeri, btnYeniRenk;
    CariRepository cariRepo;
    ListView exampleRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_renkler);
        cariRepo = new CariRepository();
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        activity = this;
        context = getApplicationContext();
        renkOp = new RenkOperations();
        final AutoCompleteTextView customerAutoTV = findViewById(R.id.customerTextView);
        btnGeri = (Button) findViewById(R.id.btnKapat);
        btnYeniRenk = (Button) findViewById(R.id.btnYeniRenk);

        ArrayList<String> customerList = getCustomerList();

        //Create adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(activity, android.R.layout.simple_spinner_item, customerList);

        //Set adapter
        customerAutoTV.setAdapter(adapter);


        btnGeri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!HelpersRepository.isEmptyString(ARG_PARAM3)) {
                    finish();
                }
                ActivityRenkler.super.onBackPressed();
            }
        });

        btnYeniRenk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ActivityRenkler.this, ActivityYeniRenk.class);
                startActivity(intent);
            }
        });

        customerAutoTV.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (HelpersRepository.isEmptyString(customerAutoTV.getText().toString()))
                    return;

                String[] split = customerAutoTV.getText().toString().split("~");
                getRenkListesiSetAdapter(split[0]);
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

    }

    private ArrayList<String> getCustomerList() {
        ArrayList<String> customers = new ArrayList<>();

        List<CARI_HESAPLAR> _cariList = cariRepo.getCariListesiByCariUnvan("", "");
        if (_cariList == null)
            return customers;

        for (CARI_HESAPLAR cc :
                _cariList) {
            customers.add(cc.getCari_recno() + "~" + cc.getCari_unvan1().trim());
        }

        return customers;
    }

    private void getRenkListesiSetAdapter(String cari_id) {
        List<RENKLER> renkList = renkOp.getCariRenkListesi(cari_id);
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);
        if (renkList == null) {
            Toast.makeText(activity, "Renk bilgisi çekilemedi!", Toast.LENGTH_SHORT).show();
            return;
        }
        RenkListesiAdapter adaptor = new RenkListesiAdapter(activity, renkList, context);
        exampleRecyclerView.setAdapter(adaptor);
    }
}