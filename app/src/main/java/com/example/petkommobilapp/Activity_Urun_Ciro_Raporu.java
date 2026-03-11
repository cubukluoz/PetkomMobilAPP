package com.example.petkommobilapp;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


import com.example.petkommobilapp.ADAPTER.UrunCiroSpdapter;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.RaporRepository;
import com.example.petkommobilapp.VIEW.UrunCiroSp;

import java.util.Calendar;
import java.util.List;

public class Activity_Urun_Ciro_Raporu extends AppCompatActivity {
    DatePickerDialog datePickerDialog;
    static Activity activity;
    static Context context;
    private static ListView exampleRecyclerView;
    RaporRepository raporRepository;

    List<UrunCiroSp> ciroSp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_urun_ciro_raporu);
        activity = this;
        context = getApplicationContext();
        raporRepository = new RaporRepository();
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }


        Button btnGeri = (Button) findViewById(R.id.btnGeri);
        Button btnBaslat = (Button) findViewById(R.id.btnBaslat);
        Button btnYazdir = (Button) findViewById(R.id.btnYazdir);
        EditText startDate = (EditText) findViewById(R.id.txtStartDate);
        EditText endDate = (EditText) findViewById(R.id.txtEndDate);
        EditText urunAdi = (EditText) findViewById(R.id.txtUrunAdi);
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);

        btnGeri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Activity_Urun_Ciro_Raporu.super.onBackPressed();
            }
        });

        endDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                endDate.setError(null);
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
                datePickerDialog = new DatePickerDialog(Activity_Urun_Ciro_Raporu.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                                String days = "";
                                if (String.valueOf(day).length() < 2) {
                                    days = "0" + String.valueOf(day);
                                } else {
                                    days = String.valueOf(day);
                                }

                                String months = "";
                                month = month + 1;
                                if (String.valueOf(month).length() < 2) {
                                    months = "0" + String.valueOf(month);
                                } else {
                                    months = String.valueOf(month);
                                }

                                endDate.setText(days + "." + months + "." + year);
                            }
                        }, year, month, dayOfMonth);
                datePickerDialog.show();
            }
        });


        startDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startDate.setError(null);
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
                datePickerDialog = new DatePickerDialog(Activity_Urun_Ciro_Raporu.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker datePicker, int year, int month, int day) {
                                String days = "";
                                if (String.valueOf(day).length() < 2) {
                                    days = "0" + String.valueOf(day);
                                } else {
                                    days = String.valueOf(day);
                                }

                                String months = "";
                                month = month + 1;
                                if (String.valueOf(month).length() < 2) {
                                    months = "0" + String.valueOf(month);
                                } else {
                                    months = String.valueOf(month);
                                }

                                startDate.setText(days + "." + months + "." + year);

                            }
                        }, year, month, dayOfMonth);
                datePickerDialog.show();
            }
        });


        btnBaslat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                HelpersRepository.hideKeyboard(activity);
                if (HelpersRepository.isEmptyString(startDate.getText().toString())) {
                    Toast.makeText(Activity_Urun_Ciro_Raporu.this, "Bitiş tarihi giriniz!", Toast.LENGTH_SHORT).show();
                    startDate.setError("Boş bırakmayınız!");
                    return;
                }

                if (HelpersRepository.isEmptyString(endDate.getText().toString())) {
                    Toast.makeText(Activity_Urun_Ciro_Raporu.this, "Bitiş tarihi giriniz!", Toast.LENGTH_SHORT).show();
                    endDate.setError("Boş bırakmayınız!");
                    return;
                }

                if (HelpersRepository.isEmptyString(urunAdi.getText().toString())) {
                    urunAdi.setText("");
                }


                ciroSp = raporRepository.getUrunCiro(startDate.getText().toString(), endDate.getText().toString(), urunAdi.getText().toString());
                if (ciroSp == null) {
                    Toast.makeText(Activity_Urun_Ciro_Raporu.this, "Ciro çekilemedi.", Toast.LENGTH_SHORT).show();
                    return;
                }

                UrunCiroSpdapter adaptor = new UrunCiroSpdapter(activity, ciroSp, context);
                exampleRecyclerView.setAdapter(adaptor);

            }
        });


        btnYazdir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                MainActivity activityMain = new MainActivity();
                MainActivity.ciroSp = ciroSp;
                activityMain.printC();

            }
        });

    }
}