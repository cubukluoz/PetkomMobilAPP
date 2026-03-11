package com.example.petkommobilapp;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


import com.example.petkommobilapp.ADAPTER.KategoriListesiAdapter;
import com.example.petkommobilapp.DATA.STREYON;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.KategoriRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.KategoriView;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityReyonlar extends AppCompatActivity {

    static EditText txtArama, txtReyonKod, txtReyonAdi, txtAciklama;
    static TextView txtReyonRecno;
    static Button btnKaydet, btnSil, btnAra, btnTemizle;
    static KategoriRepository katRepo;
    static StokRepository stokRepo;
    static Activity activity;
    static Context context;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reyonlar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        katRepo = new KategoriRepository();
        stokRepo = new StokRepository();
        activity = this;
        context = getApplicationContext();

        txtArama = (EditText) findViewById(R.id.txtArama);
        txtReyonKod = (EditText) findViewById(R.id.txtReyonKod);
        txtReyonAdi = (EditText) findViewById(R.id.txtReyonAd);
        txtReyonRecno = (TextView) findViewById(R.id.txtReyonRecno);
        txtAciklama = (EditText) findViewById(R.id.txtAciklama);

        btnKaydet = (Button) findViewById(R.id.btnKaydet);
        btnSil = (Button) findViewById(R.id.btnSil);
        btnAra = (Button) findViewById(R.id.btnAra);
        btnTemizle = (Button) findViewById(R.id.btnTemizle);

        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("Silmek istediğinizden emin misiniz?")
                        .setCancelText("Hayır")
                        .setConfirmText("Evet")
                        .showCancelButton(true)
                        .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sDialog.cancel();
                            }
                        })
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {

                                sweetAlertDialog.cancel();
                                int stok_recno = 0;
                                if (!HelpersRepository.isEmptyString(txtReyonRecno.getText().toString()))
                                    stok_recno = Integer.valueOf(txtReyonRecno.getText().toString());

                                Api2Result result = katRepo.remove(String.valueOf(stok_recno));
                                if (result.getStatus().equals("success")) {
                                    new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                            .setTitleText("İşlem")
                                            .setContentText("Kayıt tamamlandı")
                                            .setConfirmText("Tamam")
                                            .showCancelButton(false)
                                            .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                                @Override
                                                public void onClick(SweetAlertDialog sweetAlertDialog) {
                                                    sweetAlertDialog.cancel();
                                                    Intent intent = activity.getIntent();
                                                    activity.finish();
                                                    startActivity(intent);
                                                }
                                            })
                                            .show();


                                    return;
                                }


                                new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                                        .setTitleText("Hata!")
                                        .setContentText(result.getMessage())
                                        .setConfirmText("Tamam")
                                        .showCancelButton(false)
                                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                            @Override
                                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                                sweetAlertDialog.cancel();
                                            }
                                        })
                                        .show();

                            }
                        })
                        .show();
            }
        });

        btnTemizle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = getIntent();
                finish();
                startActivity(intent);
            }
        });

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                STREYON reyon = formData();
                Api2Result result = katRepo.post(reyon);
                if (result == null) {
                    Toast.makeText(ActivityReyonlar.this, "Bilinmeyen Hata!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (result.getStatus().equals("success")) {
                    Toast.makeText(ActivityReyonlar.this, "işlem tamamlandı", Toast.LENGTH_SHORT).show();
                    Intent intent = getIntent();
                    finish();
                    startActivity(intent);
                    return;
                }
                Toast.makeText(ActivityReyonlar.this, result.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {




                List<STREYON> kategoriList = stokRepo.getKategori();
                final List<KategoriView>[] kategoriList2 = new List[]{new ArrayList<>()};
                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_kategori_list);


                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                EditText txtArama = (EditText) dialog.findViewById(R.id.txtArama);

                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                KategoriListesiAdapter adaptor = new KategoriListesiAdapter(activity, kategoriList, context);
                exampleRecyclerView2.setAdapter(adaptor);

                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });


                txtArama.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        //adaptor.getFilter().filter(cs);


                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {

                            KategoriListesiAdapter adaptor = new KategoriListesiAdapter(activity, kategoriList, context);
                            exampleRecyclerView2.setAdapter(adaptor);
                            kategoriList2[0] = new ArrayList<>();
                            return;
                        }

                      /*  kategoriList2[0] = new ArrayList<>();
                        for (KategoriView ss :
                                kategoriList) {

                            if ((ss.getPetkom_path().toUpperCase())
                                    .contains(txtArama.getText().toString().toUpperCase())) {
                                kategoriList2[0].add(ss);
                            }

                        }

                        KategoriListesiAdapter adaptor = new KategoriListesiAdapter(activity, kategoriList2[0], context);
                        exampleRecyclerView2.setAdapter(adaptor);*/
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });

                exampleRecyclerView2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        STREYON _kategoriView = null;
                        STREYON reyon = new STREYON();


                      /*  if (kategoriList2[0].size() != 0) {
                            _kategoriView = kategoriList2[0].get(i);
                        } else
                            _kategoriView = kategoriList.get(i);
                        if (_kategoriView == null) {
                            dialog.dismiss();
                            return;
                        }*/
                        _kategoriView = kategoriList.get(i);
                        reyon.setReyon_kod(_kategoriView.getReyon_kod());
                        reyon.setReyon_adi(_kategoriView.getReyon_adi());
                        reyon.setReyon_aciklama(_kategoriView.getReyon_aciklama());
                        reyon.setReyon_recno(_kategoriView.getReyon_recno());
                        loadData(reyon);
                        dialog.dismiss();
                    }
                });


                dialog.show();
            }
        });


    }


    public static void loadData(STREYON stok) {

        txtReyonRecno.setText(String.valueOf(stok.getReyon_recno()));
        txtReyonKod.setText(stok.getReyon_kod());
        txtReyonAdi.setText(stok.getReyon_adi());
        txtAciklama.setText(stok.getReyon_aciklama());

    }

    public static STREYON formData() {
        STREYON reyon = new STREYON();
        reyon.setReyon_adi(txtReyonAdi.getText().toString());
        reyon.setReyon_aciklama(txtAciklama.getText().toString());
        reyon.setReyon_barkod("");
        reyon.setReyon_ciro(0);
        if (!HelpersRepository.isEmptyString(txtReyonRecno.getText().toString()))
            reyon.setReyon_recno(Integer.valueOf(txtReyonRecno.getText().toString()));
        else
            reyon.setReyon_recno(0);
        reyon.setReyon_degisti(false);
        reyon.setReyon_son_kod("");
        reyon.setReyon_tarih(null);
        reyon.setReyon_kod(txtReyonKod.getText().toString());

        return reyon;
    }
}