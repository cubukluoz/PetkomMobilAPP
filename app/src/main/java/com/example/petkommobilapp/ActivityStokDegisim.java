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
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.DialogFragment;

import com.example.petkommobilapp.ADAPTER.EksikListesiAdapter;
import com.example.petkommobilapp.ADAPTER.SayimAdapter;
import com.example.petkommobilapp.ADAPTER.StokDegisimListAdapter;
import com.example.petkommobilapp.ADAPTER.StokListesiAdapter3;
import com.example.petkommobilapp.ADAPTER.StokViewListAdapte;
import com.example.petkommobilapp.DATA.STOK_DEGISIM_TALEPLERI;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.FRAGMENT.FragmentStokResim;
import com.example.petkommobilapp.FRAGMENT.Fragment_Dialog_Barcode;
import com.example.petkommobilapp.LOCALDATABASE.DatabaseSqlite;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokDegisimRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.SonHareket;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityStokDegisim extends AppCompatActivity {

    static StokDegisimRepository stokDegisimRepo;
    static Context context;
    static Activity activity;
    static StokRepository stokRepo;
    static EditText txtStokKod, txtStokCinsi, txtSatis, txtBarkod, txtArama, txtMiktar;
    static TextView txtStokRecno, txtStokKodEski, txtStokAdiEski, txtFiyatEski;
    static DatabaseSqlite _db;
    List<STOK_KARTLARI> _list;
    static STOK_DEGISIM_TALEPLERI talepa;
    static List<STOK_DEGISIM_TALEPLERI> talepList;
    static STOK_DEGISIM_TALEPLERI talepModel;
    static int index;
    private StokDegisimListAdapter adaptorList;

    public ActivityStokDegisim() {
        stokRepo = new StokRepository();
        _db = new DatabaseSqlite();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(ActivityStokDegisim.this, MainActivity.class);
        startActivity(intent);
        talepa = null;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_stok_degisim);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        _list = new ArrayList<>();
        talepList = new ArrayList<>();
        activity = this;
        context = getApplicationContext();
        ListView exampleRecyclerView2 = (ListView) findViewById(R.id.list_item);
        adaptorList = new StokDegisimListAdapter(activity, talepList, context);
        exampleRecyclerView2.setAdapter(adaptorList);

        stokDegisimRepo = new StokDegisimRepository();
        txtStokKod = findViewById(R.id.txtStokKod);
        txtStokCinsi = findViewById(R.id.txtStokAdi);
        txtSatis = findViewById(R.id.txtSatis);
        txtBarkod = findViewById(R.id.txtBarkod);
        Button btnBarkodOku = (Button) findViewById(R.id.btnBarkodOku);
        Button btnList = (Button) findViewById(R.id.btnList);
        txtStokRecno = (TextView) findViewById(R.id.txtStokRecno);
        txtStokKodEski = (TextView) findViewById(R.id.txtStokKodEski);
        txtStokAdiEski = (TextView) findViewById(R.id.txtStokAdiEski);
        txtFiyatEski = (TextView) findViewById(R.id.txtFiyatEski);
        txtArama = (EditText) findViewById(R.id.txtArama);
        txtMiktar = (EditText) findViewById(R.id.txtEtiketMiktar);
        Button btnTemizle = (Button) findViewById(R.id.btnTemizle);
        Button btnStokAra = (Button) findViewById(R.id.btnAra);
        Button btnKaydet = (Button) findViewById(R.id.btnKaydet);
        Button btnSonHareket = (Button) findViewById(R.id.btnOncekiUrun);
        Button btnSil = (Button) findViewById(R.id.btnSil);
        CheckBox chkIceren = (CheckBox) findViewById(R.id.chkIceren);

        if (talepa != null) {

            STOK_KARTLARI stok = stokRepo.getStokByStokRecno(String.valueOf(talepa.getStok_degisim_recno()));
            loadData(stok);
        }

        txtBarkod.requestFocus();


        btnStokAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String tip = "";
                if (chkIceren.isChecked())
                    tip = "i";
                else
                    tip = "b";

                if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {

                    new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Arama")
                            .setContentText("Arama değer giriniz...")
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


                List<STOK_KARTLARI> _stokKart = stokRepo.getStokList(txtArama.getText().toString(), tip);

                if (_stokKart == null) {
                    Toast.makeText(context, "Stok bulunamadı...!", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (_stokKart.size() == 0) {
                    Toast.makeText(context, "Stok bulunamadı...!", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (_stokKart.size() == 1) {
                    for (STOK_KARTLARI ss :
                            _stokKart) {
                        loadData(ss);
                        return;
                    }
                }


                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                Button btnTamam = (Button) dialog.findViewById(R.id.btnTamam);
                Button btnTumunuSec = (Button) dialog.findViewById(R.id.btnTumunuSec);
                btnTamam.setVisibility(View.VISIBLE);
                btnTumunuSec.setVisibility(view.VISIBLE);
                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                StokListesiAdapter3 adaptor = new StokListesiAdapter3(activity, _stokKart, context);
                exampleRecyclerView2.setAdapter(adaptor);

                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });

                exampleRecyclerView2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        STOK_KARTLARI _views = _stokKart.get(i);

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

                        for (STOK_KARTLARI ss :
                                _stokKart) {
                            if (ss.isSelect()) {
                                _list.add(ss);
                            }
                        }

                        dialog.dismiss();

                        if (_list.size() == 1) {
                            for (STOK_KARTLARI ss :
                                    _list) {
                                loadData(ss);
                            }
                        } else {
                            for (STOK_KARTLARI ss :
                                    _list) {
                                STOK_DEGISIM_TALEPLERI talep = new STOK_DEGISIM_TALEPLERI();
                                Kullanicilar _plasiyer = HelpersRepository.isLogin();
                                talep.setStok_degisim_barkod_miktar(0);


                                talep.setStok_degisim_adi(ss.getStok_cinsi1());
                                talep.setStok_degisim_barkod(ss.getStok_barkod1());
                                talep.setStok_degisim_fiyat(ss.getStok_fiyati1());
                                talep.setStok_degisim_kod(ss.getStok_kod());
                                talep.setStok_degisim_kullanici(_plasiyer.getAdSoyad());
                                talep.setStok_degisim_adi_yap(false);
                                talep.setStok_degisim_kod_yap(false);
                                talep.setStok_degisim_fiyat_yap(false);
                                SimpleDateFormat tarih = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                                SimpleDateFormat saat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
                                Date now = new Date();
                                String formattedDate = tarih.format(now);
                                String formattedtime = saat.format(now);

                                talep.setStok_degisim_tarihi(formattedDate + "T" + formattedtime);
                                talep.setStok_degisim_recno(ss.getStok_recno());

                                talepList.add(talep);

                                adaptorList.notifyDataSetChanged();

                            }


                        }

                        txtArama.setText("");
                    }
                });


                btnTumunuSec.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        for (STOK_KARTLARI ss :
                                _stokKart) {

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

        btnTemizle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                clear();
                talepList.clear();
                talepa = null;
                talepList = new ArrayList<>();
                adaptorList.notifyDataSetChanged();

                Intent intent = activity.getIntent();
                activity.finish();
                startActivity(intent);

            }
        });

        btnBarkodOku.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "ActivityStokDegisim";
                dialogFragment.show(getSupportFragmentManager(), "dialog");
            }
        });

        btnList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ActivityStokDegisim.this, ActivityStokDegisimHareket.class);
                startActivity(intent);
            }
        });

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (talepList.size() > 0) {


                    if (!HelpersRepository.isEmptyString(txtStokRecno.getText().toString())) {
                        STOK_DEGISIM_TALEPLERI talep = new STOK_DEGISIM_TALEPLERI();
                        Kullanicilar _plasiyer = HelpersRepository.isLogin();

                        double fiyat = 0, eski_fiyat = 0;
                        int miktar = 1;

                        if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                            miktar = Integer.valueOf(txtMiktar.getText().toString());
                            talep.setStok_degisim_barkod_miktar(miktar);
                        }

                        if (!HelpersRepository.isEmptyString(txtSatis.getText().toString())) {
                            fiyat = Double.parseDouble(txtSatis.getText().toString());
                        }

                        if (!HelpersRepository.isEmptyString(txtFiyatEski.getText().toString())) {
                            eski_fiyat = Double.parseDouble(txtFiyatEski.getText().toString());
                        }

                        talep.setStok_degisim_adi(txtStokCinsi.getText().toString());
                        talep.setStok_degisim_barkod(txtBarkod.getText().toString());
                        talep.setStok_degisim_fiyat(fiyat);
                        talep.setStok_degisim_kod(txtStokKod.getText().toString());
                        talep.setStok_degisim_kullanici(_plasiyer.getAdSoyad());
                        if (!txtStokCinsi.getText().toString().equals(txtStokAdiEski.getText().toString()))
                            talep.setStok_degisim_adi_yap(true);

                        if (!txtStokKod.getText().toString().equals(txtStokKodEski.getText().toString()))
                            talep.setStok_degisim_kod_yap(true);

                        if (fiyat != eski_fiyat)
                            talep.setStok_degisim_fiyat_yap(true);

                        SimpleDateFormat tarih = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                        SimpleDateFormat saat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
                        Date now = new Date();
                        String formattedDate = tarih.format(now);
                        String formattedtime = saat.format(now);

                        talep.setStok_degisim_tarihi(formattedDate + "T" + formattedtime);
                        if (!HelpersRepository.isEmptyString(txtStokRecno.getText().toString())) {
                            talep.setStok_degisim_recno(Integer.valueOf(txtStokRecno.getText().toString()));
                        } else
                            talep.setStok_degisim_recno(0);


                        talepList.add(talep);

                    }

                    Api2Result result = stokDegisimRepo.post(talepList);
                    //_db.InserSonHareket(context, talep.getStok_degisim_recno(), talep.getStok_degisim_kod(), talep.getStok_degisim_adi());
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
                                        if (talepList.size() > 0) {
                                            talepList.remove(talepModel);
                                            clear();
                                            talepList = new ArrayList<>();
                                            adaptorList.notifyDataSetChanged();

                                            _list.clear();
                                        } else {
                                            clear();
                                            talepList.clear();
                                            talepList = new ArrayList<>();
                                            _list.clear();
                                            adaptorList.notifyDataSetChanged();


                                        }
                                    }
                                })
                                .show();
                    }
                } else {
                    STOK_DEGISIM_TALEPLERI talep = new STOK_DEGISIM_TALEPLERI();
                    Kullanicilar _plasiyer = HelpersRepository.isLogin();

                    double fiyat = 0, eski_fiyat = 0;
                    int miktar = 1;

                    if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                        miktar = Integer.valueOf(txtMiktar.getText().toString());
                        talep.setStok_degisim_barkod_miktar(miktar);
                    }

                    if (!HelpersRepository.isEmptyString(txtSatis.getText().toString())) {
                        fiyat = Double.parseDouble(txtSatis.getText().toString());
                    }

                    if (!HelpersRepository.isEmptyString(txtFiyatEski.getText().toString())) {
                        eski_fiyat = Double.parseDouble(txtFiyatEski.getText().toString());
                    }

                    talep.setStok_degisim_adi(txtStokCinsi.getText().toString());
                    talep.setStok_degisim_barkod(txtBarkod.getText().toString());
                    talep.setStok_degisim_fiyat(fiyat);
                    talep.setStok_degisim_kod(txtStokKod.getText().toString());
                    talep.setStok_degisim_kullanici(_plasiyer.getAdSoyad());
                    if (!txtStokCinsi.getText().toString().equals(txtStokAdiEski.getText().toString()))
                        talep.setStok_degisim_adi_yap(true);

                    if (!txtStokKod.getText().toString().equals(txtStokKodEski.getText().toString()))
                        talep.setStok_degisim_kod_yap(true);

                    if (fiyat != eski_fiyat)
                        talep.setStok_degisim_fiyat_yap(true);

                    SimpleDateFormat tarih = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                    SimpleDateFormat saat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
                    Date now = new Date();
                    String formattedDate = tarih.format(now);
                    String formattedtime = saat.format(now);

                    talep.setStok_degisim_tarihi(formattedDate + "T" + formattedtime);
                    if (!HelpersRepository.isEmptyString(txtStokRecno.getText().toString())) {
                        talep.setStok_degisim_recno(Integer.valueOf(txtStokRecno.getText().toString()));
                    } else
                        talep.setStok_degisim_recno(0);

                    List<STOK_DEGISIM_TALEPLERI> _talep = new ArrayList<>();
                    _talep.add(talep);


                    Api2Result result = stokDegisimRepo.post(_talep);
                    if (result.getStatus().equals("success")) {
                        _db.InserSonHareket(context, talep.getStok_degisim_recno(), talep.getStok_degisim_kod(), talep.getStok_degisim_adi());
                        new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("İşlem")
                                .setContentText("Kayıt tamamlandı")
                                .setConfirmText("Tamam")
                                .showCancelButton(false)
                                .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                    @Override
                                    public void onClick(SweetAlertDialog sweetAlertDialog) {
                                        sweetAlertDialog.cancel();
                                        if (talepList.size() > 0) {
                                            talepList.remove(talepModel);
                                            clear();
                                            adaptorList.notifyDataSetChanged();

                                        } else {
                                            clear();
                                            talepList.clear();
                                            talepa = null;
                                            talepList = new ArrayList<>();
                                            adaptorList.notifyDataSetChanged();
                                        }
                                    }
                                })
                                .show();
                    }

                }


            }
        });

        txtStokKod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtStokKod.requestFocus();
                txtStokKod.selectAll();
            }
        });

        txtStokCinsi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtStokCinsi.requestFocus();
                txtStokCinsi.selectAll();
            }
        });

        txtSatis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtSatis.requestFocus();
                txtSatis.selectAll();
            }
        });

        btnSonHareket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SonHareket sonHareket = _db.GetSonHareket(context);
                if (sonHareket == null)
                    return;

                STOK_KARTLARI stokModel = stokRepo.getStokByStokRecno(String.valueOf(sonHareket.getStok_recno()));
                loadData(stokModel);

            }
        });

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
                                if (!HelpersRepository.isEmptyString(txtStokRecno.getText().toString()))
                                    stok_recno = Integer.valueOf(txtStokRecno.getText().toString());

                                Kullanicilar k = HelpersRepository.isLogin();

                                Api2Result result = stokDegisimRepo.remove(stok_recno);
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
                                                    //Intent intent = activity.getIntent();
                                                    //activity.finish();
                                                    //startActivity(intent);
                                                    clear();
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

        txtBarkod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtBarkod.requestFocus();
                txtBarkod.selectAll();
            }
        });

        txtBarkod.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtBarkod.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            txtArama.setText(txtBarkod.getText());
                            btnStokAra.performClick();
                            txtArama.setText("");
                            txtBarkod.performClick();
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });


    }

    public static void sendDataBarkod(String resultData) {

        //txtBarkod.setText(resultData);
        List<STOK_KARTLARI> _stokKart = stokRepo.getStokList(resultData, "i");

        if (_stokKart == null) {
            HelpersRepository.beeep(activity);
            new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                    .setTitleText("Arama!")
                    .setContentText("Barkod Bulunamadı Yeni Kayıt Açmak İster misiniz?")
                    .setCancelText("Hayır")
                    .setConfirmText("Evet")
                    .showCancelButton(true)
                    .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                        @Override
                        public void onClick(SweetAlertDialog sDialog) {
                            sDialog.cancel();
                            Intent intent = activity.getIntent();
                            activity.finish();
                            activity.startActivity(intent);
                        }
                    }).show();

        }

        if (_stokKart.size() == 0) {
            HelpersRepository.beeep(activity);
            new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                    .setTitleText("Arama!")
                    .setContentText("Barkod Bulunamadı Yeni Kayıt Açmak İster misiniz?")
                    .setCancelText("Hayır")
                    .setConfirmText("Evet")
                    .showCancelButton(true)
                    .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                        @Override
                        public void onClick(SweetAlertDialog sDialog) {
                            sDialog.cancel();
                            Intent intent = activity.getIntent();
                            activity.finish();
                            activity.startActivity(intent);
                        }
                    })
                    .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                        @Override
                        public void onClick(SweetAlertDialog sweetAlertDialog) {

                            sweetAlertDialog.cancel();
                            txtBarkod.setText(resultData);
                            Api2Result apiResult = stokRepo.getSonStokKod();
                            txtStokKod.setText(apiResult.getStok_kod());


                        }
                    }).show();

            return;
        }

        for (STOK_KARTLARI ss :
                _stokKart) {
            loadData(ss);
        }

        return;


    }

    public static void sendIndex(int _index) {
        index = _index;
    }

    public static void sendDataTalep(STOK_DEGISIM_TALEPLERI _talep) {
        talepModel = _talep;
    }

    public static void loadData(STOK_KARTLARI stok) {


        STOK_DEGISIM_TALEPLERI degisim_model = stokDegisimRepo.get(stok.getStok_recno());
        if (degisim_model != null) {
            txtStokCinsi.setText(degisim_model.getStok_degisim_adi());
            txtStokKod.setText(degisim_model.getStok_degisim_kod());
            txtSatis.setText(String.valueOf(degisim_model.getStok_degisim_fiyat()));
            txtMiktar.setText(String.valueOf(degisim_model.getStok_degisim_barkod_miktar()));

        } else {
            txtStokCinsi.setText(stok.getStok_cinsi1());
            txtStokKod.setText(stok.getStok_kod());
            txtSatis.setText(String.valueOf(stok.getStok_fiyati1()));
            txtMiktar.setText("0");
        }

        txtBarkod.setText(stok.getStok_barkod1());
        txtStokRecno.setText(String.valueOf(stok.getStok_recno()));
        txtFiyatEski.setText(String.valueOf(stok.getStok_fiyati1()));
        txtStokKodEski.setText(stok.getStok_kod());
        txtStokAdiEski.setText(stok.getStok_cinsi1());


    }

    public static void clear() {
        txtStokCinsi.setText("");
        txtStokKod.setText("");
        txtSatis.setText("");
        txtMiktar.setText("");
        txtBarkod.setText("");
        txtStokRecno.setText("");
        txtFiyatEski.setText("");
        txtStokKodEski.setText("");
        txtStokAdiEski.setText("");
    }


    public static void sendData(STOK_DEGISIM_TALEPLERI _talep) {

        talepa = _talep;

    }
}