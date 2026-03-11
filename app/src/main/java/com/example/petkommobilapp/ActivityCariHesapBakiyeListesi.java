package com.example.petkommobilapp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


import com.example.petkommobilapp.ADAPTER.CariHesapBakiyeListesiAdapter;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.VIEW.CariHesapBakiye;
import com.example.petkommobilapp.VIEW.PetkomCariViewList;
import com.example.petkommobilapp.VIEW.PiyasaHareketView;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ActivityCariHesapBakiyeListesi extends AppCompatActivity {

    EditText txtArama;
    TextView txtToplam;
    Button btnAra, btnExcel;
    List<CariHesapBakiye> _list;
    static Activity activity;
    static Context context;
    ListView exampleRecyclerView;
    CariRepository cariRepo;
    CariHesapBakiyeListesiAdapter adaptor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cari_hesap_bakiye_listesi);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        cariRepo = new CariRepository();
        activity = this;
        context = getApplicationContext();
        _list = new ArrayList<>();
        txtArama = (EditText) findViewById(R.id.txtArama);
        txtToplam = (TextView) findViewById(R.id.txtToplam);
        btnAra = (Button) findViewById(R.id.btnAra);
        btnExcel = (Button) findViewById(R.id.btnExcel);
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);

        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                _list = cariRepo.getCariBakiyeList(txtArama.getText().toString());
                adaptor = new CariHesapBakiyeListesiAdapter(activity, _list, context);
                exampleRecyclerView.setAdapter(adaptor);
            }
        });

        btnExcel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String value = cariRepo.getCariBakiyeExport("excel");
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));
                // start activity
                activity.startActivity(intent);
            }
        });

        _list = cariRepo.getCariBakiyeList("");
        adaptor = new CariHesapBakiyeListesiAdapter(activity, _list, context);
        exampleRecyclerView.setAdapter(adaptor);

        txtArama.requestFocus();
        txtArama.setFocusableInTouchMode(true);

        double tutar = 0;
        for (CariHesapBakiye cc :
                _list) {
            if (cc.getCari_durum().equals("B")) {
                tutar += cc.getCari_bakiye();
            }
        }

        exampleRecyclerView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                CariHesapBakiye model = _list.get(position);

                PetkomCariViewList result = new PetkomCariViewList();
                result.setCari_unvan1(model.getCari_unvan1());
                result.setCari_recno(Integer.valueOf(model.getCari_recno()));
                ActivityHizliTahsilat.SendData(result);
                Intent intent = new Intent(activity, ActivityHizliTahsilat.class);
                startActivity(intent);
            }
        });


        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault());

        // Set maximum and minimum fraction digits to 2
        currencyFormat.setMinimumFractionDigits(2);
        currencyFormat.setMaximumFractionDigits(2);
        String formatTutar = currencyFormat.format(tutar);

        txtToplam.setText(String.valueOf(formatTutar));

        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.showSoftInput(txtArama, InputMethodManager.SHOW_IMPLICIT);
    }
}