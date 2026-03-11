package com.example.petkommobilapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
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

import com.example.petkommobilapp.ADAPTER.UrunCiroSpdapter;
import com.example.petkommobilapp.ADAPTER.UrunSatisRaporuAdapter;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.LoginRepository;
import com.example.petkommobilapp.REPOSITORY.RaporRepository;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;
import com.example.petkommobilapp.VIEW.UrunSatisRaporu;
import com.example.petkommobilapp.VIEW.YetkiView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class ActivityUrunSatisRaporu extends AppCompatActivity {

    DatePickerDialog datePickerDialog;
    private static ListView exampleRecyclerView;
    RaporRepository raporRepository;
    static Activity activity;
    static Context context;
    List<UrunSatisRaporu> rapor;
    UrunSatisRaporuAdapter adaptor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_urun_satis_raporu);

        activity = this;
        context = getApplicationContext();
        raporRepository = new RaporRepository();

        Button btnGeri = (Button) findViewById(R.id.btnGeri);
        EditText endDate = (EditText) findViewById(R.id.txtEndDate);
        EditText startDate = (EditText) findViewById(R.id.txtStartDate);
        Button btnBaslat = (Button) findViewById(R.id.btnBaslat);
        Button btnRaporlar = (Button) findViewById(R.id.btnRaporlar);
        Button btnFisler = (Button) findViewById(R.id.btnFisler);
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);

        btnGeri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ActivityUrunSatisRaporu.super.onBackPressed();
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
                datePickerDialog = new DatePickerDialog(ActivityUrunSatisRaporu.this,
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
                datePickerDialog = new DatePickerDialog(ActivityUrunSatisRaporu.this,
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
                    Toast.makeText(ActivityUrunSatisRaporu.this, "Bitiş tarihi giriniz!", Toast.LENGTH_SHORT).show();
                    startDate.setError("Boş bırakmayınız!");
                    return;
                }

                if (HelpersRepository.isEmptyString(endDate.getText().toString())) {
                    Toast.makeText(ActivityUrunSatisRaporu.this, "Bitiş tarihi giriniz!", Toast.LENGTH_SHORT).show();
                    endDate.setError("Boş bırakmayınız!");
                    return;
                }

                rapor = raporRepository.getUrunSatisRaporu(startDate.getText().toString(), endDate.getText().toString());
                if (rapor == null) {
                    Toast.makeText(ActivityUrunSatisRaporu.this, "Ciro çekilemedi.", Toast.LENGTH_SHORT).show();
                    return;
                }

                adaptor = new UrunSatisRaporuAdapter(activity, rapor, context);
                exampleRecyclerView.setAdapter(adaptor);

            }
        });

        btnRaporlar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(activity, ActivityRaporlarMenu.class);
                startActivity(intent);

            }
        });

        btnFisler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(activity, ActivityPcPosFisListesi.class);
                startActivity(intent);

            }
        });

        exampleRecyclerView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                UrunSatisRaporu model = adaptor.getItem(position);

                AlertDialog.Builder builderSingle = new AlertDialog.Builder(activity);
                final ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(activity, android.R.layout.select_dialog_item);
                arrayAdapter.add("Kopyala");
                arrayAdapter.add("Reyonlar");

                builderSingle.setNegativeButton("Vazgeç", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });

                builderSingle.setAdapter(arrayAdapter, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String strName = arrayAdapter.getItem(which);

                        if (strName == "Kopyala") {
                            if (model == null) return;
                            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                            ClipData clip = ClipData.newPlainText("barkod", model.getBarkod());
                            clipboard.setPrimaryClip(clip);
                            Toast.makeText(ActivityUrunSatisRaporu.this, model.getBarkod() + " kopyalandı!", Toast.LENGTH_LONG).show();
                        } else if (strName == "Reyonlar") {
                            List<StokEksikListesiView> modela = new ArrayList<>();
                            StokEksikListesiView _model = new StokEksikListesiView();
                            _model.setStok_barkod1(model.getBarkod());
                            _model.setStok_cinsi1(model.getStok_adi());
                            _model.setStok_kod(model.getStok_kod());
                            _model.setStok_recno(model.getStok_recno());
                            _model.setReyon("");
                            _model.setAlt_reyon("");

                            modela.add(_model);

                            ActivityStokReyonTanimla.sendData(modela);
                            Intent intent = new Intent(ActivityUrunSatisRaporu.this, ActivityStokReyonTanimla.class);
                            startActivity(intent);
                        }
                    }
                });
                builderSingle.show();


            }
        });


        Calendar myCalendar = Calendar.getInstance();
        String myFormat = "dd.MM.yyyy";
        SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);
        startDate.setText(sdf.format(myCalendar.getTime()));
        endDate.setText(sdf.format(myCalendar.getTime()));
        Kullanicilar _plasiyer = HelpersRepository.isLogin();
        switch (_plasiyer.getYetki()) {
            case 2:
                btnFisler.setVisibility(View.GONE);
                btnRaporlar.setVisibility(View.GONE);
                break;
        }
    }
}