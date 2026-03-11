package com.example.petkommobilapp;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.petkommobilapp.ADAPTER.EFTCariListesiAdapter;
import com.example.petkommobilapp.ADAPTER.PiyasaHareketListAdapter;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.PiyasaRepository;
import com.example.petkommobilapp.VIEW.CariEFTListesi;
import com.example.petkommobilapp.VIEW.PiyasaHareketView;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class ActivityEftListesi extends AppCompatActivity {
    DatePickerDialog datePickerDialog;
    PiyasaRepository piyasaRepo;
    List<CariEFTListesi> _hareket;
    static Activity activity;
    static Context context;

    static ListView exampleRecyclerView;

    public ActivityEftListesi() {
        piyasaRepo = new PiyasaRepository();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_eft_listesi);


        activity = this;
        context = getApplicationContext();

        EditText endDate = (EditText) findViewById(R.id.txtEndDate);
        EditText startDate = (EditText) findViewById(R.id.txtStartDate);
        Button btnBaslat = (Button) findViewById(R.id.btnBaslat);
        Button btnExcel = (Button) findViewById(R.id.btnExcel);
        Button btnPDF = (Button) findViewById(R.id.btnPDF);
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);

        endDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                endDate.setError(null);
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
                datePickerDialog = new DatePickerDialog(ActivityEftListesi.this,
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
                datePickerDialog = new DatePickerDialog(ActivityEftListesi.this,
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

        Calendar myCalendar = Calendar.getInstance();
        String myFormat = "dd.MM.yyyy";
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);
        startDate.setText(sdf.format(myCalendar.getTime()));
        endDate.setText(sdf.format(myCalendar.getTime()));


        btnBaslat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (HelpersRepository.isEmptyString(startDate.getText().toString())) {
                    Toast.makeText(ActivityEftListesi.this, "Başlangıç tarih giriniz", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (HelpersRepository.isEmptyString(endDate.getText().toString())) {
                    Toast.makeText(ActivityEftListesi.this, "Bitiş tarih giriniz", Toast.LENGTH_SHORT).show();
                    return;
                }

                String tarih = startDate.getText().toString();
                String tarih2 = endDate.getText().toString();
                String[] basTarih = tarih.split("\\.");
                String[] bitTarih = tarih2.split("\\.");

                String bTarih = basTarih[2] + "." + basTarih[1] + "." + basTarih[0];
                String bbTarih = bitTarih[2] + "." + bitTarih[1] + "." + bitTarih[0];

                _hareket = piyasaRepo.getEftList(bTarih, bbTarih);

                EFTCariListesiAdapter adaptor = new EFTCariListesiAdapter(activity, _hareket, context);
                exampleRecyclerView.setAdapter(adaptor);
            }
        });

        btnExcel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (HelpersRepository.isEmptyString(startDate.getText().toString())) {
                    Toast.makeText(ActivityEftListesi.this, "Başlangıç tarih giriniz", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (HelpersRepository.isEmptyString(endDate.getText().toString())) {
                    Toast.makeText(ActivityEftListesi.this, "Bitiş tarih giriniz", Toast.LENGTH_SHORT).show();
                    return;
                }

                String tarih = startDate.getText().toString();
                String tarih2 = endDate.getText().toString();
                String[] basTarih = tarih.split("\\.");
                String[] bitTarih = tarih2.split("\\.");

                String bTarih = basTarih[2] + "." + basTarih[1] + "." + basTarih[0];
                String bbTarih = bitTarih[2] + "." + bitTarih[1] + "." + bitTarih[0];

                 String value = piyasaRepo.pdf(bTarih, bbTarih, "excel");
                 Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));
                // start activity
                 activity.startActivity(intent);
            }
        });

        btnPDF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (HelpersRepository.isEmptyString(startDate.getText().toString())) {
                    Toast.makeText(ActivityEftListesi.this, "Başlangıç tarih giriniz", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (HelpersRepository.isEmptyString(endDate.getText().toString())) {
                    Toast.makeText(ActivityEftListesi.this, "Bitiş tarih giriniz", Toast.LENGTH_SHORT).show();
                    return;
                }

                String tarih = startDate.getText().toString();
                String tarih2 = endDate.getText().toString();
                String[] basTarih = tarih.split("\\.");
                String[] bitTarih = tarih2.split("\\.");

                String bTarih = basTarih[2] + "." + basTarih[1] + "." + basTarih[0];
                String bbTarih = bitTarih[2] + "." + bitTarih[1] + "." + bitTarih[0];

                String value = piyasaRepo.pdf(bTarih, bbTarih, "pdf");
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));
                // start activity
                activity.startActivity(intent);
            }
        });
    }
}