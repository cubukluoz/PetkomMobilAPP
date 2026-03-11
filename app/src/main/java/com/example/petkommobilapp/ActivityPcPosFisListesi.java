package com.example.petkommobilapp;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petkommobilapp.ADAPTER.FisListesiAdapter;
import com.example.petkommobilapp.FRAGMENT.FisRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.SatisFaturaView;

import java.util.Calendar;
import java.util.List;

public class ActivityPcPosFisListesi extends AppCompatActivity {


    static Activity activity;
    static Context context;
    DatePickerDialog datePickerDialog;
    EditText txtStartDate, txtEndDate, txtFisNo;
    Button btnGeri, btnAra;
    FisRepository fisRepo;
    private static ListView exampleRecyclerView;
    public static String param1 = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pc_pos_fis_listesi);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        fisRepo = new FisRepository();
        activity = this;
        context = getApplicationContext();
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);

        List<SatisFaturaView> fisList = fisRepo.getSatislarV2();

        FisListesiAdapter adaptor = new FisListesiAdapter(activity, fisList, context);
        exampleRecyclerView.setAdapter(adaptor);


        btnAra = (Button) findViewById(R.id.btnBaslat);
        btnGeri = (Button) findViewById(R.id.btnGeri);
        txtFisNo = (EditText) findViewById(R.id.txtFisNo);
        txtStartDate = (EditText) findViewById(R.id.txtStartDate);
        txtEndDate = (EditText) findViewById(R.id.txtEndDate);


        btnGeri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(!HelpersRepository.isEmptyString(param1)){
                    activity.finish();
                }else{
                    ActivityPcPosFisListesi.super.onBackPressed();
                }

            }
        });


        txtStartDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtStartDate.setError(null);
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
                datePickerDialog = new DatePickerDialog(ActivityPcPosFisListesi.this,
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

                                txtStartDate.setText(days + "." + months + "." + year);

                            }
                        }, year, month, dayOfMonth);
                datePickerDialog.show();
            }
        });

        txtEndDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtEndDate.setError(null);
                Calendar calendar = Calendar.getInstance();
                int year = calendar.get(Calendar.YEAR);
                int month = calendar.get(Calendar.MONTH);
                int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
                datePickerDialog = new DatePickerDialog(ActivityPcPosFisListesi.this,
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

                                txtEndDate.setText(days + "." + months + "." + year);
                            }
                        }, year, month, dayOfMonth);
                datePickerDialog.show();
            }
        });

        exampleRecyclerView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                SatisFaturaView model = fisList.get(i);
                String value = fisRepo.getFisPdf(String.valueOf(model.getFat_recno()));
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));

                // start activity
                activity.startActivity(intent);

            }
        });


        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                exampleRecyclerView.setAdapter(null);

                String search = "";
                if (!HelpersRepository.isEmptyString(txtFisNo.getText().toString())) {
                    search = txtFisNo.getText().toString();
                }

                List<SatisFaturaView> _list = fisRepo.getSatislar(txtStartDate.getText().toString(), txtEndDate.getText().toString(), txtFisNo.getText().toString());
                FisListesiAdapter adaptor = new FisListesiAdapter(activity, _list, context);
                exampleRecyclerView.setAdapter(adaptor);
            }
        });
    }
}