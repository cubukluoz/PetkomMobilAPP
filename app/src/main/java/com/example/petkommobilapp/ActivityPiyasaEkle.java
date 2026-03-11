package com.example.petkommobilapp;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.petkommobilapp.DATA.PIYASA;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.PiyasaRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.google.gson.Gson;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class ActivityPiyasaEkle extends AppCompatActivity {

    PiyasaRepository piyasaRepo;
    DatePickerDialog datePickerDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_piyasa_ekle);


        piyasaRepo = new PiyasaRepository();
        Button btnKaydet = (Button) findViewById(R.id.btnKaydet);
        EditText txtTarih = (EditText) findViewById(R.id.txtTarih);
        EditText txtTutar = (EditText) findViewById(R.id.txtTutar);
        EditText txtEFT = (EditText) findViewById(R.id.txtEFT);
        Calendar myCalendar = Calendar.getInstance();
        String myFormat = "dd.MM.yyyy";
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);

        txtTarih.setText(sdf.format(myCalendar.getTime()));


        String[] vs = txtTarih.getText().toString().split("\\.");

        String tarihStr = vs[2] + "-" + vs[1] + "-" + vs[0];
        PIYASA piyasa = piyasaRepo.get(tarihStr);
        if (piyasa != null) {
            txtTutar.setText(piyasa.getTutar().toString());
        }


        txtTarih.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtTarih.setError(null);
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
                datePickerDialog = new DatePickerDialog(ActivityPiyasaEkle.this,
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

                                txtTarih.setText(days + "." + months + "." + year);

                            }
                        }, year, month, dayOfMonth);
                datePickerDialog.show();
            }
        });

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (HelpersRepository.isEmptyString(txtTutar.getText().toString())) {
                    Toast.makeText(ActivityPiyasaEkle.this, "Tutar giriniz!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (HelpersRepository.isEmptyString(txtTarih.getText().toString())) {
                    Toast.makeText(ActivityPiyasaEkle.this, "Tarih giriniz!", Toast.LENGTH_SHORT).show();
                    return;
                }


                String tt = txtTarih.getText().toString();
                String[] vs = txtTarih.getText().toString().split("\\.");

                String tarihStr = vs[2] + "-" + vs[1] + "-" + vs[0];


                PIYASA piyasa = new PIYASA();
                piyasa.setTarih(tarihStr);
                piyasa.setTutar(Double.parseDouble(txtTutar.getText().toString()));
                piyasa.setKayit_zamani(tarihStr);
                piyasa.setEft(0.0);
                Gson gson = new Gson();
                String json = gson.toJson(piyasa);


                Api2Result result = piyasaRepo.post(piyasa);
                if (result == null) {
                    Toast.makeText(ActivityPiyasaEkle.this, result.getMessage(), Toast.LENGTH_SHORT).show();
                    return;
                }

                if (result.getStatus().equals("success")) {
                    Toast.makeText(ActivityPiyasaEkle.this, "Kayıt Tamamlandı", Toast.LENGTH_SHORT).show();
                    Intent intent = getIntent();
                    finish();
                    startActivity(intent);
                }
            }
        });

        txtTarih.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String[] vs = txtTarih.getText().toString().split("\\.");

                String tarihStr = vs[2] + "-" + vs[1] + "-" + vs[0];
                PIYASA piyasa = piyasaRepo.get(tarihStr);
                if (piyasa != null) {
                    txtEFT.setText(piyasa.getEft().toString());
                    txtTutar.setText(piyasa.getTutar().toString());
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        txtTutar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtTutar.setFocusable(true);
                txtTutar.selectAll();
            }
        });


        txtEFT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtEFT.setFocusable(true);
                txtEFT.selectAll();
            }
        });

    }
}