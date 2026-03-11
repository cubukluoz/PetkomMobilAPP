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
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;


import com.example.petkommobilapp.ADAPTER.StokListesiAdapter3;
import com.example.petkommobilapp.ADAPTER.StokListesiAdapter5;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.FRAGMENT.FragmentStok;
import com.example.petkommobilapp.FRAGMENT.Fragment_Dialog_Barcode;
import com.example.petkommobilapp.REPOSITORY.FaturaRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.FaturaHareketView;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityStokGiris extends AppCompatActivity {
    static Activity activity;
    static Context context;
    List<STOK_KARTLARI> _cariList;
    static Button btnAra, btnOkut, btnKaydet;
    static EditText txtArama, txtMiktar;
    static StokRepository stokRepo;
    static FaturaRepository fatRepo;
    static List<FaturaHareketView> _hareket;
    static StokListesiAdapter5 adaptorHareket;
    private ListView exampleRecyclerView;
    static StokListesiAdapter3 adaptor;
    static ListView exampleRecyclerView2;

    @Override
    public void onBackPressed() {
        if (_cariList != null) {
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
                            ActivityStokGiris.super.onBackPressed();
                        }
                    })
                    .show();
        } else {
            super.onBackPressed();
        }

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stok_giris);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        activity = this;
        context = getApplicationContext();
        stokRepo = new StokRepository();
        fatRepo = new FaturaRepository();
        _hareket = new ArrayList<>();

        btnAra = (Button) findViewById(R.id.btnAra);
        btnOkut = (Button) findViewById(R.id.btnBarkodOku);
        btnKaydet = (Button) findViewById(R.id.btnKaydet);
        txtArama = (EditText) findViewById(R.id.txtArama);
        txtMiktar = (EditText) findViewById(R.id.txtMiktar);
        exampleRecyclerView2 = (ListView) findViewById(R.id.list_item);
        adaptorHareket = new StokListesiAdapter5(activity, _hareket, context);
        exampleRecyclerView2.setAdapter(adaptorHareket);

        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (txtArama.getText() == null) {
                    Toast.makeText(ActivityStokGiris.this, "Arama kelime giriniz...", Toast.LENGTH_SHORT).show();
                    return;
                }

                _cariList = stokRepo.getStokList("0", "10", txtArama.getText().toString());

                //progressDialog.hide();

                if (_cariList == null) {
                    Toast.makeText(ActivityStokGiris.this, "Bulunamadı!!!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (_cariList.size() == 0) {
                    HelpersRepository.beeep(activity);
                    new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText("Arama!")
                            .setContentText(txtArama.getText().toString() + " Barkod Bulunamadı Yeni Kayıt Açmak İster misiniz?")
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
                                    Intent intent = new Intent(ActivityStokGiris.this, ActivityStok.class);
                                    intent.putExtra("barkod", txtArama.getText().toString());
                                    FragmentStok.ARG_PARAM3 = "ActivityStokGiris";
                                    startActivity(intent);
                                    sweetAlertDialog.dismiss();


                                }
                            }).show();

                    return;
                }

                if (_cariList.size() == 1) {
                    for (STOK_KARTLARI stokModel :
                            _cariList) {

                        if (_hareket.size() != 0) {
                            for (FaturaHareketView ss :
                                    _hareket) {
                                if (ss.getFth_barkod1().trim().equals(stokModel.getStok_barkod1().trim())) {
                                    if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                                        double miktar = ss.getFth_miktar() + Integer.valueOf(txtMiktar.getText().toString());
                                        ss.setFth_miktar(miktar);
                                        adaptorHareket.notifyDataSetChanged();
                                        txtArama.setText("");
                                        return;
                                    } else {
                                        double miktar = ss.getFth_miktar() + 1;
                                        ss.setFth_miktar(miktar);
                                        adaptorHareket.notifyDataSetChanged();
                                        txtArama.setText("");
                                        return;
                                    }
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
                        if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                            hareketView.setFth_miktar(Integer.valueOf(txtMiktar.getText().toString()));
                        } else {
                            hareketView.setFth_miktar(1);
                        }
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


                        _hareket.add(0, hareketView);


                        adaptorHareket.notifyDataSetChanged();
                    }
                    HelpersRepository.hideKeyboard(activity);
                    txtArama.setText("");
                    return;
                }

                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                Button btnTamam = (Button) dialog.findViewById(R.id.btnTamam);
                Button btnTumunuSec = (Button) dialog.findViewById(R.id.btnTumunuSec);
                btnTamam.setVisibility(View.VISIBLE);
                btnTumunuSec.setVisibility(view.VISIBLE);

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

                            boolean eklendimi = false;
                            if (_hareket.size() != 0) {
                                for (FaturaHareketView ss :
                                        _hareket) {
                                    if (ss.getFth_barkod1().trim().equals(stokModel.getStok_barkod1().trim())) {
                                        if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                                            double miktar = ss.getFth_miktar() + Integer.valueOf(txtMiktar.getText().toString());
                                            ss.setFth_miktar(miktar);
                                            adaptorHareket.notifyDataSetChanged();
                                            eklendimi = true;
                                        } else {
                                            double miktar = ss.getFth_miktar() + 1;
                                            ss.setFth_miktar(miktar);
                                            eklendimi = true;
                                            adaptorHareket.notifyDataSetChanged();
                                        }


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
                            if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                                hareketView.setFth_miktar(Integer.valueOf(txtMiktar.getText().toString()));
                            } else {
                                hareketView.setFth_miktar(1);
                            }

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

                            _hareket.add(0, hareketView);


                        }

                        txtArama.setText("");
                        dialog.dismiss();

                        adaptorHareket.notifyDataSetChanged();
                    }
                });

                btnTumunuSec.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        for (STOK_KARTLARI ss :
                                _cariList) {

                            if (ss.isSelect()) {
                                ss.setSelect(false);
                            } else {
                                ss.setSelect(true);
                            }
                            adaptor.notifyDataSetChanged();
                        }
                    }
                });


                dialog.show();

            }
        });

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Calendar myCalendar = Calendar.getInstance();
                String myFormat2 = "yyyy-MM-dd";
                SimpleDateFormat sdf2 = new SimpleDateFormat(myFormat2, Locale.US);

                String myFormat3 = "HH:mm:ss";
                SimpleDateFormat sdf3 = new SimpleDateFormat(myFormat3, Locale.getDefault());

                String tarih = String.valueOf(sdf2.format(myCalendar.getTime()) + "T" + sdf3.format(myCalendar.getTime()));

                Kullanicilar _plasiyer = HelpersRepository.isLogin();
                for (FaturaHareketView ff :
                        _hareket) {
                    ff.setFth_degisim_tarihi(tarih);
                    ff.setFth_tarih(tarih);
                    ff.setFth_rectarih(tarih);
                    ff.setFth_depokodu(_plasiyer.getDepoKodu());
                    ff.setFth_giren(ff.getFth_miktar());
                    ff.setFth_cikan(0);
                }

                Api2Result result = fatRepo.postHareket(_hareket);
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
                Fragment_Dialog_Barcode.ARG_PARAM3 = "ActivityStokGiris";
                dialogFragment.show(getSupportFragmentManager(), "dialog");
            }
        });

        txtArama.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtArama.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            txtArama.setText(txtArama.getText().toString().trim());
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

    }

    public static void sendData(String resultData) {

        txtArama.setText(resultData);
        btnAra.performClick();
        txtArama.setText("");

       /* List<STOK_KARTLARI> result = stokRepo.getStokList("0", "10", resultData);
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

    public static void sendData2(String resultData) {

        btnAra.performClick();
        txtArama.setText("");
    }


}