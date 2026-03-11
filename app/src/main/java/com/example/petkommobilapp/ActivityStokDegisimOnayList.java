package com.example.petkommobilapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.petkommobilapp.ADAPTER.StokDegisimOnayListAdapter;
import com.example.petkommobilapp.ADAPTER.StokDegisimTalepListAdapter;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokDegisimRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.ApiResult;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.StokDegisimOnayViewList;
import com.example.petkommobilapp.VIEW.StokDegisimViewList;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;
import com.example.petkommobilapp.VIEW.StokFiyat;
import com.example.petkommobilapp.VIEW.UpdateFiyatView;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityStokDegisimOnayList extends AppCompatActivity {
    static StokDegisimRepository stokDegisimRepo;
    static Context context;
    static Activity activity;
    static StokRepository stokRepo;
    static ListView exampleRecyclerView;
    static List<StokDegisimOnayViewList> list;
    static String kullanici;

    static String islemTipi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_stok_degisim_onay_list);

        activity = this;
        context = getApplicationContext();
        stokDegisimRepo = new StokDegisimRepository();
        stokRepo = new StokRepository();

        Button btnTumunuListele = (Button) findViewById(R.id.btnTumunuListele);
        Button btnSadeceFiyatListele = (Button) findViewById(R.id.btnSadeceFiyatListele);
        Button btnStokAdiListele = (Button) findViewById(R.id.btnStokAdiListele);
        Button btnStokKodListele = (Button) findViewById(R.id.btnStokKodListele);
        Button btnBarkodBasListele = (Button) findViewById(R.id.btnBarkodBasListele);
        Button btnGuncelle = (Button) findViewById(R.id.btnGuncelle);
        Button btnYeniKayitlar = (Button) findViewById(R.id.btnYeniKayitlar);
        Button btnEtiketBas = (Button) findViewById(R.id.btnEtiketBas);
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);

        list = stokDegisimRepo.getOnayList(kullanici);
        StokDegisimOnayListAdapter adaptor = new StokDegisimOnayListAdapter(ActivityStokDegisimOnayList.this, list, getApplicationContext(), false, false);
        exampleRecyclerView.setAdapter(adaptor);
        islemTipi = "TUMU";

        btnTumunuListele.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                list = stokDegisimRepo.getOnayList(kullanici);
                StokDegisimOnayListAdapter adaptor = new StokDegisimOnayListAdapter(ActivityStokDegisimOnayList.this, list, getApplicationContext(), false, false);
                exampleRecyclerView.setAdapter(adaptor);
            }
        });

        btnSadeceFiyatListele.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                islemTipi = "FIYAT";
                list = stokDegisimRepo.getOnayList(kullanici);
                List<StokDegisimOnayViewList> list2 = new ArrayList<>();
                for (StokDegisimOnayViewList ss :
                        list) {
                    if (ss.isStok_degisim_fiyat_yap()) {
                        ss.setStok_degisim_adi_yap(false);
                        ss.setStok_degisim_kod_yap(false);
                        list2.add(ss);
                    }

                }
                StokDegisimOnayListAdapter adaptor = new StokDegisimOnayListAdapter(ActivityStokDegisimOnayList.this, list2, getApplicationContext(), true, false);
                exampleRecyclerView.setAdapter(adaptor);
            }
        });

        btnStokAdiListele.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                islemTipi = "AD";
                list = stokDegisimRepo.getOnayList(kullanici);
                List<StokDegisimOnayViewList> list2 = new ArrayList<>();
                for (StokDegisimOnayViewList ss :
                        list) {
                    if (ss.isStok_degisim_fiyat_yap()) {
                        ss.setStok_degisim_fiyat_yap(false);
                        ss.setStok_degisim_kod_yap(false);
                        list2.add(ss);
                    }

                }
                StokDegisimOnayListAdapter adaptor = new StokDegisimOnayListAdapter(ActivityStokDegisimOnayList.this, list2, getApplicationContext(), true, false);
                exampleRecyclerView.setAdapter(adaptor);
            }
        });

        btnStokKodListele.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                islemTipi = "KOD";
                list = stokDegisimRepo.getOnayList(kullanici);
                List<StokDegisimOnayViewList> list2 = new ArrayList<>();
                for (StokDegisimOnayViewList ss :
                        list) {
                    if (ss.isStok_degisim_fiyat_yap()) {
                        ss.setStok_degisim_fiyat_yap(false);
                        ss.setStok_degisim_adi_yap(false);
                        list2.add(ss);
                    }

                }
                StokDegisimOnayListAdapter adaptor = new StokDegisimOnayListAdapter(ActivityStokDegisimOnayList.this, list2, getApplicationContext(), true, false);
                exampleRecyclerView.setAdapter(adaptor);
            }
        });

        btnBarkodBasListele.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                islemTipi = "BARKOD";
                list = stokDegisimRepo.getOnayList(kullanici);
                List<StokDegisimOnayViewList> list2 = new ArrayList<>();
                for (StokDegisimOnayViewList ss :
                        list) {

                    if (ss.getStok_degisim_barkod_miktar() > 0) {
                        ss.setStok_degisim_fiyat_yap(false);
                        ss.setStok_degisim_adi_yap(false);
                        ss.setStok_degisim_kod_yap(false);
                        list2.add(ss);
                    }

                }
                StokDegisimOnayListAdapter adaptor = new StokDegisimOnayListAdapter(ActivityStokDegisimOnayList.this, list2, getApplicationContext(), true, true);
                exampleRecyclerView.setAdapter(adaptor);
            }
        });

        btnYeniKayitlar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                islemTipi = "YENI";
                list = stokDegisimRepo.getOnayList(kullanici);
                List<StokDegisimOnayViewList> list2 = new ArrayList<>();
                for (StokDegisimOnayViewList ss :
                        list) {

                    if (ss.stok_degisim_recno == 0) {
                        ss.setStok_degisim_fiyat_yap(false);
                        ss.setStok_degisim_adi_yap(false);
                        ss.setStok_degisim_kod_yap(false);
                        list2.add(ss);
                    }

                }
                StokDegisimOnayListAdapter adaptor = new StokDegisimOnayListAdapter(ActivityStokDegisimOnayList.this, list2, getApplicationContext(), true, true);
                exampleRecyclerView.setAdapter(adaptor);
            }
        });

        btnGuncelle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Gson gson = new Gson();
                String json = gson.toJson(list);
                Api2Result result = stokDegisimRepo.update(list);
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
                                    if (islemTipi.equals("TUMU")) {

                                        List<StokEksikListesiView> eksikList = new ArrayList<>();
                                        for (StokDegisimOnayViewList ss :
                                                list) {
                                            if (ss.getStok_degisim_barkod_miktar() > 0) {
                                                StokEksikListesiView ee = new StokEksikListesiView();
                                                ee.setStok_recno(ss.getStok_degisim_recno());
                                                ee.setStok_barkod1(ss.getStok_barkod1());
                                                ee.setMiktar(ss.getStok_degisim_barkod_miktar() / 5);
                                                eksikList.add(ee);

                                            }
                                        }

                                        ActivityTopluEtiketBas.sendDataV2(eksikList);
                                        Intent intent = new Intent(ActivityStokDegisimOnayList.this, ActivityTopluEtiketBas.class);
                                        startActivity(intent);

                                    } else {
                                        Intent intent = activity.getIntent();
                                        activity.finish();
                                        startActivity(intent);
                                    }


                                }
                            })
                            .show();
                }

            }
        });

        btnEtiketBas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                UpdateFiyatView fiyat = new UpdateFiyatView();
                List<StokFiyat> _fiyats = new ArrayList<>();
                fiyat.setEtiketBas(true);
                fiyat.setDizaynAdi("argox barkod.repx");
                for (StokDegisimOnayViewList ss :
                        list) {
                    if (ss.getStok_degisim_recno() == 0)
                        continue;

                    StokFiyat fiyats = new StokFiyat();
                    fiyats.setStok_fiyati1(0);
                    fiyats.setStok_kod(ss.getStok_kod());
                    fiyats.setStok_recno(ss.getStok_degisim_recno());
                    fiyats.setMiktar(ss.getStok_degisim_barkod_miktar() / 5);

                    stokDegisimRepo.remove(ss.getStok_degisim_recno());
                    _fiyats.add(fiyats);
                }
                fiyat.setFiyatList(_fiyats);
                ApiResult result = stokRepo.postTopluFiyat(fiyat);
                if (result.isSuccess()) {
                    new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                            .setTitleText("İşlem")
                            .setContentText("Kayıt tamamlandı")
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


    }

    public static void setKullanici(String _kullanici) {
        kullanici = _kullanici;
    }
}