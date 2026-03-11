package com.example.petkommobilapp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.DATA.RENKLER;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.RenkOperations;
import com.example.petkommobilapp.VIEW.Api2Result;
import java.util.ArrayList;
import java.util.List;


public class ActivityYeniRenk extends AppCompatActivity {
    static Activity activity;
    static Context context;
    CariRepository cariRepo;
    RenkOperations renkOp;
    Button btnRenk, btnKaydet;
    EditText txtRenkKod, txtRenkAdi;
    int mDefaultColor;
    String hexColor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_yeni_renk);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        activity = this;
        context = getApplicationContext();
        cariRepo = new CariRepository();
        renkOp = new RenkOperations();
        mDefaultColor = 0;
        btnRenk = (Button) findViewById(R.id.btnRenk);
        btnKaydet = (Button) findViewById(R.id.btnKaydet);
        txtRenkKod = (EditText) findViewById(R.id.txtRenkKod);
        txtRenkAdi = (EditText) findViewById(R.id.txtRenkAdi);
        final AutoCompleteTextView customerAutoTV = findViewById(R.id.customerTextView);
        ArrayList<String> customerList = getCustomerList();

        //Create adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(activity, android.R.layout.simple_spinner_item, customerList);

        //Set adapter
        customerAutoTV.setAdapter(adapter);

        btnRenk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


            }
        });

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (HelpersRepository.isEmptyString(txtRenkAdi.getText().toString())) {
                    Toast.makeText(ActivityYeniRenk.this, "Renk adı giriniz", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (HelpersRepository.isEmptyString(customerAutoTV.getText().toString())) {
                    Toast.makeText(ActivityYeniRenk.this, "Cari seçiniz", Toast.LENGTH_SHORT).show();
                    return;
                }

                RENKLER renk = new RENKLER();
                renk.setRenk(txtRenkAdi.getText().toString());
                renk.setRenk_rgb(hexColor);

                String[] cari = customerAutoTV.getText().toString().split("~");

                renk.setCari_id(Integer.valueOf(cari[0]));
                renk.setCari_kod(cari[1]);


                Api2Result result = renkOp.insert(renk);
                if (result == null) {
                    Toast.makeText(ActivityYeniRenk.this, "Bilinmeyen Hata!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (result.getStatus().equals("success")) {
                    Toast.makeText(ActivityYeniRenk.this, "İşlem Tamamlandı", Toast.LENGTH_SHORT).show();
                   /* Intent intent = getIntent();
                    finish();
                    startActivity(intent);*/
                    txtRenkAdi.setText("");
                    return;
                }
                Toast.makeText(ActivityYeniRenk.this, result.getMessage(), Toast.LENGTH_SHORT).show();

            }
        });


    }

    private ArrayList<String> getCustomerList() {
        ArrayList<String> customers = new ArrayList<>();

        List<CARI_HESAPLAR> _cariList = cariRepo.getCariListesiByCariUnvan("","");
        if (_cariList == null)
            return customers;

        for (CARI_HESAPLAR cc :
                _cariList) {
            customers.add(cc.getCari_recno() + "~" + cc.getCari_kod().trim() + "~" + cc.getCari_unvan1().trim());
        }

        return customers;
    }

}