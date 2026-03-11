package com.example.petkommobilapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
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


import com.example.petkommobilapp.ADAPTER.StokEksikEnvanterListesiAdapter;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokEksikRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.StokEksikEnvanterView;

import java.util.ArrayList;
import java.util.List;

public class ActivityStokEksikEnvanter extends AppCompatActivity {
    CariRepository cariRepo;
    StokRepository stokRepo;
    static Activity activity;
    static Context context;
    ListView exampleRecyclerView;
    Button btnPdf;
    StokEksikRepository eksikrepo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stok_eksik_envanter);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        activity = this;
        context = getApplicationContext();
        cariRepo = new CariRepository();
        stokRepo = new StokRepository();
        eksikrepo = new StokEksikRepository();
        btnPdf = (Button) findViewById(R.id.btnPdf);
        btnPdf.setBackgroundColor(Color.TRANSPARENT);

        final AutoCompleteTextView customerAutoTV = findViewById(R.id.customerTextView);
        ArrayList<String> customerList = getCustomerList();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(activity, android.R.layout.simple_spinner_item, customerList);
        customerAutoTV.setAdapter(adapter);


        customerAutoTV.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                String[] split = customerAutoTV.getText().toString().split("~");
                String recno = null;
                exampleRecyclerView = (ListView) findViewById(R.id.list_item);
                if (!customerAutoTV.getText().toString().equals("TÜMÜ")) {
                    recno = split[0];
                }
                List<StokEksikEnvanterView> _list = stokRepo.getStokEksikEnvanterList(recno);
                if (_list == null) {
                    Toast.makeText(activity, "Envanter bilgisi çekilemedi!", Toast.LENGTH_SHORT).show();
                    return;
                }
                StokEksikEnvanterListesiAdapter adaptor = new StokEksikEnvanterListesiAdapter(activity, _list, context);
                exampleRecyclerView.setAdapter(adaptor);
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });


        btnPdf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                AlertDialog.Builder builderSingle = new AlertDialog.Builder(ActivityStokEksikEnvanter.this);

                final ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(ActivityStokEksikEnvanter.this, android.R.layout.select_dialog_item);
                arrayAdapter.add("Satıcı-excel");
                arrayAdapter.add("Satıcı-pdf");
                arrayAdapter.add("Kendim-excel");
                arrayAdapter.add("Kendim-pdf");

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
                        ProgressDialog loading = Loading();
                        loading.show();

                        String selected = strName;

                        AsyncTask<Void, Void, Void> task = new AsyncTask<Void, Void, Void>() {
                            @Override
                            protected Void doInBackground(Void... voids) {
                                String recno = "";
                                String[] split = customerAutoTV.getText().toString().split("~");
                                if (!customerAutoTV.getText().toString().equals("TÜMÜ")) {
                                    recno = split[0];
                                }
                                String url = "";
                                if (selected.equals("Satıcı-excel")) {
                                    url = eksikrepo.geteksikpdf(recno, "S", "excel");
                                } else if (selected.equals("Satıcı-pdf")) {
                                    url = eksikrepo.geteksikpdf(recno, "S", "pdf");
                                } else if (selected.equals("Kendim-excel")) {
                                    url = eksikrepo.geteksikpdf(recno, "K", "excel");
                                } else if (selected.equals("Kendim-pdf")) {
                                    url = eksikrepo.geteksikpdf(recno, "K", "pdf");
                                }

                                if (HelpersRepository.isEmptyString(url)) {
                                    return null;
                                }

                                String value = url;
                                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));

                                // start activity
                                activity.startActivity(intent);
                                return null;
                            }

                            @Override
                            protected void onPostExecute(Void unused) {
                                loading.hide();
                                Toast.makeText(ActivityStokEksikEnvanter.this, "Tamamlandı", Toast.LENGTH_SHORT).show();
                                super.onPostExecute(unused);
                            }
                        };

                        task.execute((Void[]) null);
                    }
                });
                builderSingle.show();


            }
        });
    }

    private ArrayList<String> getCustomerList() {
        ArrayList<String> customers = new ArrayList<>();

        List<CARI_HESAPLAR> _cariList = cariRepo.getCariListesiByCariUnvanV2("", "");
        if (_cariList == null)
            return customers;

        for (CARI_HESAPLAR cc :
                _cariList) {
            customers.add(cc.getCari_recno() + "~" + cc.getCari_kod().trim() + "~" + cc.getCari_unvan1().trim());
        }

        customers.add(0, "TÜMÜ");

        return customers;
    }

    private ProgressDialog Loading() {
        ProgressDialog progress = new ProgressDialog(this);
        progress.setTitle("Yükleniyor");
        progress.setMessage("Lütfen bekleyiniz...");
        progress.setCancelable(false); // disable dismiss by tapping outside of the dialog
        return progress;
    }
}