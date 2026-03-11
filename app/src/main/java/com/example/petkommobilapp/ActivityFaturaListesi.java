package com.example.petkommobilapp;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;


import com.example.petkommobilapp.ADAPTER.FaturaListesiAdapter;
import com.example.petkommobilapp.REPOSITORY.FaturaRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.FaturaKartView;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class ActivityFaturaListesi extends AppCompatActivity {

    DatePickerDialog datePickerDialog;
    FaturaRepository fatRepo;
    static EditText cari_unvan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fatura_listesi);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        fatRepo = new FaturaRepository();

        EditText startDate = (EditText) findViewById(R.id.txtStartDate);
        EditText endDate = (EditText) findViewById(R.id.txtEndDate);
        cari_unvan = (EditText) findViewById(R.id.txtCariUnvan);
        Button btnBaslat = (Button) findViewById(R.id.btnBaslat);
        Button btnGeri = (Button) findViewById(R.id.btnGeri);


        btnGeri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ActivityFaturaListesi.super.onBackPressed();
            }
        });

        Calendar myCalendar = Calendar.getInstance();
        String myFormat = "dd.MM.yyyy";
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);

        ListView exampleRecyclerView = (ListView) findViewById(R.id.list_item);

        startDate.setText(sdf.format(myCalendar.getTime()));
        endDate.setText(sdf.format(myCalendar.getTime()));

        List<FaturaKartView> _list = fatRepo.getFaturaKartList(startDate.getText().toString(), endDate.getText().toString(), "");
        FaturaListesiAdapter adaptor = new FaturaListesiAdapter(ActivityFaturaListesi.this, _list, getApplicationContext());
        exampleRecyclerView.setAdapter(adaptor);

        startDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startDate.setError(null);
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
                datePickerDialog = new DatePickerDialog(ActivityFaturaListesi.this,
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

        endDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                endDate.setError(null);
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
                datePickerDialog = new DatePickerDialog(ActivityFaturaListesi.this,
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

        btnBaslat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                exampleRecyclerView.setAdapter(null);

                String search = "";
                if (!HelpersRepository.isEmptyString(cari_unvan.getText().toString())) {
                    search = cari_unvan.getText().toString();
                }

                List<FaturaKartView> _list = fatRepo.getFaturaKartList(startDate.getText().toString(), endDate.getText().toString(), search);
                FaturaListesiAdapter adaptor = new FaturaListesiAdapter(ActivityFaturaListesi.this, _list, getApplicationContext());
                exampleRecyclerView.setAdapter(adaptor);

            }
        });
    }
}