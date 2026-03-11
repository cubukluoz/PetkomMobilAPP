package com.example.petkommobilapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petkommobilapp.ADAPTER.StokCariEksikListesiHareketAdapter;
import com.example.petkommobilapp.DATA.RENKLER;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.ProductRepository;
import com.example.petkommobilapp.REPOSITORY.StokEksikRepository;
import com.example.petkommobilapp.VIEW.ApiResult;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityStokEksikHareketListesi extends AppCompatActivity {

    List<StokEksikListesiView> _view;
    StokEksikRepository proRepo;
    ProductRepository stokRepo;
    private static ListView exampleRecyclerView;
    TextView txtCariUnvan;
    Button btnTamamla, btnEksikListesi,btnKaydet;
    Activity activity;
    boolean isKayit;

    @Override
    public void onBackPressed() {

        if (isKayit) {
            super.onBackPressed();
        } else {
            new SweetAlertDialog(this, SweetAlertDialog.WARNING_TYPE)
                    .setTitleText("Dikkat!")
                    .setContentText("Sayfadan ayrılıyorsunuz\n yaptığınız işlemler kaybolacaktır.?")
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
                            ActivityStokEksikHareketListesi.super.onBackPressed();
                        }
                    })
                    .show();
        }


    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stok_eksik_hareket_listesi);
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);
        btnTamamla = (Button) findViewById(R.id.btnTamamla);
        btnKaydet = (Button) findViewById(R.id.btnKaydet);
        btnEksikListesi = (Button) findViewById(R.id.btnEksikListesi);
        proRepo = new StokEksikRepository();


        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        txtCariUnvan = findViewById(R.id.txtCariUnvan);

        activity = this;
        String cariKod = getIntent().getStringExtra("cariKod");
        String cariUnvan = getIntent().getStringExtra("cariUnvan");

        txtCariUnvan.setText(cariUnvan);

        _view = proRepo.getStokEksikHareketListesi(cariKod);
        StokCariEksikListesiHareketAdapter adaptor = new StokCariEksikListesiHareketAdapter(this, _view, getApplicationContext());
        exampleRecyclerView.setAdapter(adaptor);


        btnTamamla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

               /* ArrayList<String> MemberList = new ArrayList<>();


                AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                builder.setTitle("Yazıcı Listesi");

                builder.setItems(MemberList.toArray(new String[0]), new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                    }
                });*/
                List<RENKLER> renkRemoveList = new ArrayList<>();
                for (StokEksikListesiView ss :
                        _view) {
                    if (HelpersRepository.isEmptyString(ss.getBirim()))
                        ss.setBirim("Adet");
                    renkRemoveList = new ArrayList<>();
                    if (ss.getRenkList() != null)
                        for (RENKLER rr :
                                ss.getRenkList()) {

                            if (rr.getMiktar() == 0) {
                                renkRemoveList.add(rr);
                                continue;
                            }
                            if (HelpersRepository.isEmptyString(rr.getBirim()))
                                rr.setBirim("Adet");

                            rr.setStok_id(ss.getStok_recno());
                        }

                    ss.getRenkList().removeAll(renkRemoveList);

                }

                ApiResult apiResult = proRepo.setStokEksik(_view);

                if (apiResult == null) {
                    new SweetAlertDialog(ActivityStokEksikHareketListesi.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Eksikler")
                            .setContentText(apiResult.getErrorMessage())
                            .setConfirmText("Tamam")
                            .showCancelButton(false)
                            .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sweetAlertDialog) {
                                    sweetAlertDialog.cancel();
                                }
                            })
                            .show();

                    return;
                }
                String json = new Gson().toJson(_view);
                ApiResult result = proRepo.stokEksikTamamla(_view);
                if (result.isSuccess()) {
                    new SweetAlertDialog(ActivityStokEksikHareketListesi.this, SweetAlertDialog.SUCCESS_TYPE)
                            .setTitleText("Eksik")
                            .setContentText("Kayıt tamamlandı")
                            .setConfirmText("Tamam")
                            .showCancelButton(false)
                            .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sweetAlertDialog) {
                                    sweetAlertDialog.cancel();
                                    isKayit = true;
                                    Intent intent = new Intent(activity, ActivityCariStokEksikListesi.class);
                                    startActivity(intent);
                                }
                            })
                            .show();
                } else {
                    new SweetAlertDialog(ActivityStokEksikHareketListesi.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Eksikler")
                            .setContentText(result.getErrorMessage())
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

            }
        });


        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

               /* ArrayList<String> MemberList = new ArrayList<>();


                AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                builder.setTitle("Yazıcı Listesi");

                builder.setItems(MemberList.toArray(new String[0]), new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                    }
                });*/
                List<RENKLER> renkRemoveList = new ArrayList<>();
                for (StokEksikListesiView ss :
                        _view) {
                    if (HelpersRepository.isEmptyString(ss.getBirim()))
                        ss.setBirim("Adet");
                    renkRemoveList = new ArrayList<>();
                    if (ss.getRenkList() != null)
                        for (RENKLER rr :
                                ss.getRenkList()) {

                            if (rr.getMiktar() == 0) {
                                renkRemoveList.add(rr);
                                continue;
                            }
                            if (HelpersRepository.isEmptyString(rr.getBirim()))
                                rr.setBirim("Adet");

                            rr.setStok_id(ss.getStok_recno());
                        }

                    ss.getRenkList().removeAll(renkRemoveList);

                }

                ApiResult apiResult = proRepo.setStokEksik(_view);

                if (apiResult == null) {
                    new SweetAlertDialog(ActivityStokEksikHareketListesi.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Eksikler")
                            .setContentText(apiResult.getErrorMessage())
                            .setConfirmText("Tamam")
                            .showCancelButton(false)
                            .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sweetAlertDialog) {
                                    sweetAlertDialog.cancel();
                                }
                            })
                            .show();

                    return;
                }
                if (apiResult.isSuccess()) {
                    new SweetAlertDialog(ActivityStokEksikHareketListesi.this, SweetAlertDialog.SUCCESS_TYPE)
                            .setTitleText("Eksik")
                            .setContentText("Güncelleme tamamlandı")
                            .setConfirmText("Tamam")
                            .showCancelButton(false)
                            .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sweetAlertDialog) {
                                    sweetAlertDialog.cancel();
                                    isKayit = true;
                                    Intent intent = new Intent(activity, ActivityCariStokEksikListesi.class);
                                    startActivity(intent);
                                }
                            })
                            .show();
                } else {
                    new SweetAlertDialog(ActivityStokEksikHareketListesi.this, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Eksikler")
                            .setContentText(apiResult.getErrorMessage())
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

            }
        });

        btnEksikListesi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(activity, ActivityEksikListesi.class);
                startActivity(intent);
            }
        });

        Kullanicilar _plasiyer = HelpersRepository.isLogin();
        if (_plasiyer.getYetki() == 2) {
            btnTamamla.setVisibility(View.GONE);
        }

    }
}