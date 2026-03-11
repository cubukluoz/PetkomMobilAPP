package com.example.petkommobilapp;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.DialogFragment;

import com.example.petkommobilapp.ADAPTER.StokListesiAdapter3;
import com.example.petkommobilapp.ADAPTER.StokListesiAdapter5;
import com.example.petkommobilapp.ADAPTER.StokListesiAdapter6;
import com.example.petkommobilapp.DATA.STOK_IADE;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.FRAGMENT.Fragment_Dialog_Barcode;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokIadeRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.FaturaHareketView;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.google.gson.Gson;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityUrunIade extends AppCompatActivity {

    StokIadeRepository stokIadeRepo;
    List<STOK_KARTLARI> _cariList;
    static StokListesiAdapter6 adaptorHareket;
    static ListView exampleRecyclerView2;
    private ListView exampleRecyclerView;
    static EditText txtArama;
    static Button btnAra, btnOkut, btnKaydet, btnTamamla;
    static StokRepository stokRepo;
    static Activity activity;
    static Context context;
    static List<FaturaHareketView> _hareket;
    static int cari_recno, kart_id;
    static boolean tamamlandi;
    static String tamam_zamani;

    static CheckBox chkIceren;

    static StokListesiAdapter3 adaptor;


    @Override
    public void onBackPressed() {
        super.onBackPressed();
        cari_recno = 0;
        kart_id = 0;
    }

    public ActivityUrunIade() {
        this.stokRepo = new StokRepository();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_urun_iade);
        activity = this;
        context = getApplicationContext();
        _hareket = new ArrayList<>();
        stokIadeRepo = new StokIadeRepository();
        btnAra = (Button) findViewById(R.id.btnAra);
        btnOkut = (Button) findViewById(R.id.btnBarkodOku);
        btnKaydet = (Button) findViewById(R.id.btnKaydet);
        btnTamamla = (Button) findViewById(R.id.btnTamamla);
        txtArama = (EditText) findViewById(R.id.txtArama);
        chkIceren = (CheckBox) findViewById(R.id.chkIceren);
        exampleRecyclerView2 = (ListView) findViewById(R.id.list_item);
        adaptorHareket = new StokListesiAdapter6(activity, _hareket, context);
        exampleRecyclerView2.setAdapter(adaptorHareket);

        txtArama.requestFocus();

        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (txtArama.getText() == null) {
                    Toast.makeText(ActivityUrunIade.this, "Arama kelime giriniz...", Toast.LENGTH_SHORT).show();
                    return;
                }

                String iceren = "baslayan";
                if (chkIceren.isChecked()) {
                    iceren = "iceren";
                }

                _cariList = stokRepo.getStokList("0", "10", txtArama.getText().toString(), iceren);

                //progressDialog.hide();

                if (_cariList == null) {
                    Toast.makeText(ActivityUrunIade.this, "Bulunamadı!!!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (_cariList.size() == 1) {
                    for (STOK_KARTLARI stokModel :
                            _cariList) {


                        STOK_IADE iade = stokIadeRepo.get(stokModel.getStok_barkod1());

                        if (stokModel.getCari_recno() == 0) {

                            new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                                    .setTitleText("Dikkat")
                                    .setContentText("Cari Tanımlı Değildir!!!")
                                    .setConfirmText("Tamam")
                                    .showCancelButton(false)
                                    .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                        @Override
                                        public void onClick(SweetAlertDialog sweetAlertDialog) {
                                            sweetAlertDialog.cancel();
                                            adaptorHareket.notifyDataSetChanged();

                                        }
                                    })
                                    .show();
                            return;
                        }

                        if (_hareket.size() != 0) {
                            for (FaturaHareketView ss :
                                    _hareket) {
                                if (ss.getFth_barkod1().trim().equals(stokModel.getStok_barkod1().trim())) {
                                    int miktar = ss.getMiktar() + 1;
                                    ss.setMiktar(miktar);
                                    _hareket.remove(ss);
                                    _hareket.add(0, ss);
                                    adaptorHareket.notifyDataSetChanged();
                                    //btnOkut.performClick();
                                    return;
                                }
                            }
                        }

                        FaturaHareketView hareketView = new FaturaHareketView();
                        hareketView.setFth_aciklamasi("");
                        hareketView.setFth_barkod1(stokModel.getStok_barkod1());
                        hareketView.setFth_belgeno("");
                        hareketView.setFth_birimi(stokModel.getStok_birim1());
                        hareketView.setFth_cari_kod("");
                        hareketView.setFth_cari_recno(0);
                        hareketView.setFth_degisim_tarihi("");
                        hareketView.setFth_cari_unvan1("");
                        hareketView.setFth_depokodu("");
                        hareketView.setFth_fiyati(stokModel.getStok_fiyati1());
                        hareketView.setFth_fiyati2(stokModel.getStok_fiyati2());
                        hareketView.setFth_isk_tip("");
                        hareketView.setFth_iskonto1(0);
                        hareketView.setFth_iskonto2(0);
                        hareketView.setFth_iskonto3(0);
                        hareketView.setFth_iskonto4(0);
                        hareketView.setFth_iskonto5(0);
                        hareketView.setFth_iskonto_tutari(0);
                        hareketView.setFth_kdv(stokModel.getStok_satis_kdv());
                        hareketView.setFth_kdv_dahilmi("");
                        hareketView.setFth_kdv_satis(stokModel.getStok_satis_kdv());
                        hareketView.setFth_kdv_tutari(0);
                        hareketView.setFth_maliyet(0);
                        if (iade != null) {
                            hareketView.setFth_miktar(iade.getMiktar());
                        }

                        hareketView.setMiktar(1);
                        hareketView.setFth_sirano(0);
                        hareketView.setFth_rectarih("");
                        hareketView.setFth_stok_recno(stokModel.getStok_recno());
                        hareketView.setFth_stokcinsi(stokModel.getStok_cinsi1());
                        hareketView.setFth_stokcinsi2(stokModel.getStok_cinsi2());
                        hareketView.setFth_stokkodu(stokModel.getStok_kod());
                        hareketView.setFth_tip("DGF");
                        hareketView.setFth_tutari(0);
                        hareketView.setFth_tutari2(0);
                        hareketView.setFth_tutari3(0);
                        hareketView.setAlis_fiyat(stokModel.getStok_alis());
                        hareketView.setMaliyet_fiyat(stokModel.getStok_maliyet());
                        hareketView.setStok_bakiye(stokModel.getStok_bakiye());
                        hareketView.setFth_giren(1);
                        hareketView.setFth_cikan(0);
                        hareketView.setFth_cari_kod(stokModel.getCari_kod());
                        hareketView.setFth_cari_recno(stokModel.getCari_recno());
                        hareketView.setFth_cari_unvan1(stokModel.getCari_unvan());


                        _hareket.add(0, hareketView);


                        adaptorHareket.notifyDataSetChanged();
                    }
                    HelpersRepository.hideKeyboard(activity);
                    txtArama.setText("");
                    txtArama.requestFocus();
                    //btnOkut.performClick();
                    return;
                }

                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                Button btnTamam = (Button) dialog.findViewById(R.id.btnTamam);
                btnTamam.setVisibility(View.VISIBLE);
                exampleRecyclerView = null;
                exampleRecyclerView = (ListView) dialog.findViewById(R.id.list_item);
                adaptor = new StokListesiAdapter3(activity, _cariList, context);
                exampleRecyclerView.setAdapter(adaptor);

                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });

                exampleRecyclerView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        STOK_KARTLARI _views = _cariList.get(i);

                        if (_views.isSelect()) {
                            _views.setSelect(false);
                        } else {
                            _views.setSelect(true);
                        }

                        adaptor.notifyDataSetChanged();

                    }
                });

                btnTamam.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        for (STOK_KARTLARI stokModel :
                                _cariList) {
                            if (!stokModel.isSelect()) continue;

                            if (stokModel.getCari_recno() == 0) {

                                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                                        .setTitleText("Dikkat")
                                        .setContentText(stokModel.getStok_cinsi1() + " Cari Tanımlı Değildir!!!")
                                        .setConfirmText("Tamam")
                                        .showCancelButton(false)
                                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                            @Override
                                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                                sweetAlertDialog.cancel();

                                            }
                                        })
                                        .show();
                                continue;
                            }


                            boolean eklendimi = false;
                            if (_hareket.size() != 0) {
                                for (FaturaHareketView ss :
                                        _hareket) {
                                    if (ss.getFth_barkod1().trim().equals(stokModel.getStok_barkod1().trim())) {
                                        int miktar = ss.getMiktar() + 1;
                                        ss.setMiktar(miktar);
                                 /*       _hareket.remove(ss);
                                        _hareket.add(0, ss);*/
                                        eklendimi = true;

                                    }
                                }
                            }

                            if (eklendimi) {
                                adaptorHareket.notifyDataSetChanged();
                                txtArama.setText("");
                                dialog.dismiss();
                                continue;
                            }

                            FaturaHareketView hareketView = new FaturaHareketView();
                            hareketView.setFth_aciklamasi("");
                            hareketView.setFth_barkod1(stokModel.getStok_barkod1());
                            hareketView.setFth_belgeno("");
                            hareketView.setFth_birimi(stokModel.getStok_birim1());
                            hareketView.setFth_cari_kod("");
                            hareketView.setFth_cari_recno(0);
                            hareketView.setFth_degisim_tarihi("");
                            hareketView.setFth_cari_unvan1("");
                            hareketView.setFth_depokodu("");
                            hareketView.setFth_fiyati(stokModel.getStok_fiyati1());
                            hareketView.setFth_fiyati2(stokModel.getStok_fiyati2());
                            hareketView.setFth_isk_tip("");
                            hareketView.setFth_iskonto1(0);
                            hareketView.setFth_iskonto2(0);
                            hareketView.setFth_iskonto3(0);
                            hareketView.setFth_iskonto4(0);
                            hareketView.setFth_iskonto5(0);
                            hareketView.setFth_iskonto_tutari(0);
                            hareketView.setFth_kdv(stokModel.getStok_satis_kdv());
                            hareketView.setFth_kdv_dahilmi("");
                            hareketView.setFth_kdv_satis(stokModel.getStok_satis_kdv());
                            hareketView.setFth_kdv_tutari(0);
                            hareketView.setFth_maliyet(0);
                            STOK_IADE iade = stokIadeRepo.get(stokModel.getStok_barkod1());
                            if (iade != null) {
                                hareketView.setFth_miktar(iade.getMiktar());
                            }
                            hareketView.setMiktar(1);
                            hareketView.setFth_sirano(0);
                            hareketView.setFth_rectarih("");
                            hareketView.setFth_stok_recno(stokModel.getStok_recno());
                            hareketView.setFth_stokcinsi(stokModel.getStok_cinsi1());
                            hareketView.setFth_stokcinsi2(stokModel.getStok_cinsi2());
                            hareketView.setFth_stokkodu(stokModel.getStok_kod());
                            hareketView.setFth_tip("DGF");
                            hareketView.setFth_tutari(0);
                            hareketView.setFth_tutari2(0);
                            hareketView.setFth_tutari3(0);
                            hareketView.setAlis_fiyat(stokModel.getStok_alis());
                            hareketView.setMaliyet_fiyat(stokModel.getStok_maliyet());
                            hareketView.setStok_bakiye(stokModel.getStok_bakiye());
                            hareketView.setFth_giren(1);
                            hareketView.setFth_cikan(0);
                            hareketView.setFth_cari_kod(stokModel.getCari_kod());
                            hareketView.setFth_cari_recno(stokModel.getCari_recno());
                            hareketView.setFth_cari_unvan1(stokModel.getCari_unvan());

                            _hareket.add(0, hareketView);


                        }

                        txtArama.setText("");
                        dialog.dismiss();

                        adaptorHareket.notifyDataSetChanged();
                    }
                });


                dialog.show();

            }
        });

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                List<STOK_IADE> _iadeList = new ArrayList<>();

                Calendar myCalendar = Calendar.getInstance();
                String myFormat2 = "yyyy-MM-dd";
                SimpleDateFormat sdf2 = new SimpleDateFormat(myFormat2, Locale.US);

                String myFormat3 = "HH:mm:ss";
                SimpleDateFormat sdf3 = new SimpleDateFormat(myFormat3, Locale.getDefault());

                String tarih = String.valueOf(sdf2.format(myCalendar.getTime()) + "T" + sdf3.format(myCalendar.getTime()));

                for (FaturaHareketView ff :
                        _hareket) {
                    STOK_IADE iade = new STOK_IADE();
                    iade.setAciklama(ff.getFth_aciklamasi());
                    iade.setBarkod(ff.getFth_barkod1());
                    iade.setCari_kod(ff.getFth_cari_kod());
                    iade.setKod(ff.getFth_stokkodu());
                    iade.setCari_unvan1(ff.getFth_cari_unvan1());
                    iade.setCari_recno(ff.getFth_cari_recno());
                    iade.setMiktar(ff.getMiktar());
                    iade.setKayit_zamani(tarih);
                    iade.setStok_recno(ff.getFth_stok_recno());
                    iade.setUrun_adi(ff.getFth_stokcinsi());
                    iade.setId(ff.getFth_recno());
                    _iadeList.add(iade);
                }

                Gson gson = new Gson();
                String json = gson.toJson(_iadeList);
                Api2Result result = stokIadeRepo.post(_iadeList);
                if (result == null) {
                    Toast.makeText(activity, result.getMessage(), Toast.LENGTH_SHORT).show();
                    return;
                }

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
        });

        btnOkut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "ActivityUrunIade";
                dialogFragment.show(getSupportFragmentManager(), "dialog");
            }
        });

        //txtArama.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtArama.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            btnAra.performClick();
                            txtArama.setText("");
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });

        txtArama.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtArama.requestFocus();
                txtArama.selectAll();
            }
        });

        btnTamamla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                List<STOK_IADE> _iadeList = new ArrayList<>();

                Calendar myCalendar = Calendar.getInstance();
                String myFormat2 = "yyyy-MM-dd";
                SimpleDateFormat sdf2 = new SimpleDateFormat(myFormat2, Locale.US);

                String myFormat3 = "HH:mm:ss";
                SimpleDateFormat sdf3 = new SimpleDateFormat(myFormat3, Locale.getDefault());

                String tarih = String.valueOf(sdf2.format(myCalendar.getTime()) + "T" + sdf3.format(myCalendar.getTime()));

                for (FaturaHareketView ff :
                        _hareket) {
                    STOK_IADE iade = new STOK_IADE();
                    iade.setAciklama(ff.getFth_aciklamasi());
                    iade.setBarkod(ff.getFth_barkod1());
                    iade.setCari_kod(ff.getFth_cari_kod());
                    iade.setKod(ff.getFth_stokkodu());
                    iade.setCari_unvan1(ff.getFth_cari_unvan1());
                    iade.setCari_recno(ff.getFth_cari_recno());
                    iade.setMiktar(ff.getMiktar());
                    iade.setKayit_zamani(tarih);
                    iade.setStok_recno(ff.getFth_stok_recno());
                    iade.setUrun_adi(ff.getFth_stokcinsi());
                    iade.setId(ff.getFth_recno());
                    _iadeList.add(iade);
                }


                Api2Result result = stokIadeRepo.tamamla(_iadeList);
                if (result == null) {
                    Toast.makeText(activity, result.getMessage(), Toast.LENGTH_SHORT).show();
                    return;
                }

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
        });


        if (kart_id != 0) {
            List<STOK_IADE> _iadelist = stokIadeRepo.getListByKartId(kart_id);
            if (_iadelist != null) {

                for (STOK_IADE ss :
                        _iadelist) {
                    FaturaHareketView hh = new FaturaHareketView();
                    hh.setFth_cari_unvan1(ss.getCari_unvan1());
                    hh.setFth_cari_recno(ss.getCari_recno());
                    hh.setFth_cari_kod(ss.getCari_kod());
                    hh.setFth_barkod1(ss.getBarkod());
                    hh.setFth_stokcinsi(ss.getUrun_adi());
                    hh.setFth_stokkodu(ss.getKod());
                    hh.setFth_stok_recno(ss.getStok_recno());
                    hh.setMiktar(ss.getMiktar());
                    hh.setFth_recno(ss.getId());
                    hh.setFth_aciklamasi(ss.getAciklama());

                    _hareket.add(hh);

                    if (ss.isTamamlandi()) {
                        btnTamamla.setVisibility(View.GONE);
                        btnKaydet.setVisibility(View.GONE);
                    }

                }
            }
        }

        adaptorHareket.notifyDataSetChanged();

        Kullanicilar _plasiyer = HelpersRepository.isLogin();
        if (_plasiyer.getYetki() == 2)
            btnTamamla.setVisibility(View.GONE);


    }


    public static void sendData(String resultData) {
        txtArama.setText(resultData);
        btnAra.performClick();
        txtArama.setText("");
        btnOkut.performClick();

     /*   List<STOK_KARTLARI> result = stokRepo.getStokList("0", "10", resultData);
        if (result == null) {
            Toast.makeText(activity, "Stok bulunamadı...", Toast.LENGTH_SHORT).show();
            return;
        }

        if (result.size() == 0) {
            Toast.makeText(activity, "Stok bulunamadı...", Toast.LENGTH_SHORT).show();
            return;
        }

        for (STOK_KARTLARI stokModel :
                result) {

            FaturaHareketView hareketView = new FaturaHareketView();
            hareketView.setFth_aciklamasi("");
            hareketView.setFth_barkod1(stokModel.getStok_barkod1());
            hareketView.setFth_belgeno("");
            hareketView.setFth_birimi(stokModel.getStok_birim1());
            hareketView.setFth_cari_kod("");
            hareketView.setFth_cari_recno(0);
            hareketView.setFth_degisim_tarihi("");
            hareketView.setFth_cari_unvan1("");
            hareketView.setFth_depokodu("");
            hareketView.setFth_fiyati(stokModel.getStok_fiyati1());
            hareketView.setFth_fiyati2(stokModel.getStok_fiyati2());
            hareketView.setFth_isk_tip("");
            hareketView.setFth_iskonto1(0);
            hareketView.setFth_iskonto2(0);
            hareketView.setFth_iskonto3(0);
            hareketView.setFth_iskonto4(0);
            hareketView.setFth_iskonto5(0);
            hareketView.setFth_iskonto_tutari(0);
            hareketView.setFth_kdv(stokModel.getStok_satis_kdv());
            hareketView.setFth_kdv_dahilmi("");
            hareketView.setFth_kdv_satis(stokModel.getStok_satis_kdv());
            hareketView.setFth_kdv_tutari(0);
            hareketView.setFth_maliyet(0);
            hareketView.setFth_miktar(1);
            hareketView.setFth_sirano(0);
            hareketView.setFth_rectarih("");
            hareketView.setFth_stok_recno(stokModel.getStok_recno());
            hareketView.setFth_stokcinsi(stokModel.getStok_cinsi1());
            hareketView.setFth_stokcinsi2(stokModel.getStok_cinsi2());
            hareketView.setFth_stokkodu(stokModel.getStok_kod());
            hareketView.setFth_tip("DGF");
            hareketView.setFth_tutari(0);
            hareketView.setFth_tutari2(0);
            hareketView.setFth_tutari3(0);
            hareketView.setAlis_fiyat(stokModel.getStok_alis());
            hareketView.setMaliyet_fiyat(stokModel.getStok_maliyet());
            hareketView.setStok_bakiye(stokModel.getStok_bakiye());

            _hareket.add(0, hareketView);


        }

        adaptorHareket.notifyDataSetChanged();*/

    }

    public static void sendDataCariRecno(int recno, boolean tamamlandimi, String tamamlama_zamani) {
        cari_recno = recno;
        tamamlandi = tamamlandimi;
        tamam_zamani = tamamlama_zamani;
    }


    public static void sendDataId(int id) {
        kart_id = id;
    }

    public static void sendDataCKartId(int stok_kart_id) {
        kart_id = stok_kart_id;
    }
}