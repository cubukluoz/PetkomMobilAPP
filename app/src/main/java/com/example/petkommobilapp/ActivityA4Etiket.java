package com.example.petkommobilapp;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;

import com.example.petkommobilapp.ADAPTER.EtiketA4Adapter;
import com.example.petkommobilapp.ADAPTER.StokListesiAdapter3;
import com.example.petkommobilapp.DATA.DIZAYNLAR;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.FRAGMENT.Fragment_Dialog_Barcode;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.PostEtiket;
import com.example.petkommobilapp.VIEW.PostEtiketView;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityA4Etiket extends AppCompatActivity {

    static StokRepository stokRepo;
    static Button btnOkut, btnAra, btnYazdir, btnReyonTanimlama;
    static EditText txtAramas, txtMiktar;
    static Activity activity;
    static Context context;
    private static ListView exampleRecyclerView;
    private static EtiketA4Adapter adaptor;
    private static List<PostEtiket> _list;
    private static List<STOK_KARTLARI> _listStok;
    boolean isKayit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_a4_etiket);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        stokRepo = new StokRepository();
        activity = this;
        context = getApplicationContext();
        _list = new ArrayList<>();
        _listStok = new ArrayList<>();
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);
        btnOkut = (Button) findViewById(R.id.btnBarkodOku);
        btnAra = (Button) findViewById(R.id.btnAra);
        btnReyonTanimlama = (Button) findViewById(R.id.btnReyonTanimlama);
        btnYazdir = (Button) findViewById(R.id.btnYazdir);
        txtAramas = (EditText) findViewById(R.id.txtArama);
        txtMiktar = (EditText) findViewById(R.id.txtMiktar);
        final AutoCompleteTextView dizayn = findViewById(R.id.dizaynTextView);

        txtAramas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtAramas.requestFocus();
                txtAramas.selectAll();
            }
        });
        txtAramas.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtAramas.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            List<STOK_KARTLARI> _stokKart = stokRepo.getStokListV2(txtAramas.getText().toString());
                            if (_stokKart.size() == 0) {
                                Toast.makeText(ActivityA4Etiket.this, txtAramas.getText().toString() + " barkodlu ürün bulunamadı", Toast.LENGTH_SHORT).show();
                                txtAramas.performClick();
                                return true;
                            }
                            for (STOK_KARTLARI ss :
                                    _stokKart) {

                                for (int a = 1; a <= Integer.valueOf(txtMiktar.getText().toString()); a++) {
                                    //ss.setStok_renk_no(count);
                                    //ss.setStok_not(String.valueOf(count));
                                    _listStok.add(0, ss);

                                }
                                //_listStok.add(0, ss);
                                /*if (chkOtoYazdir.isChecked()) {
                                    stokRepo.etiketBasV2(ss.getStok_barkod1(), ayarlar.getYazici_adi().trim(), txtEtiketMiktar.getText().toString());
                                }*/
                                int countModel = _listStok.size();
                                btnYazdir.setText(String.valueOf(countModel) + " Adet Toplam - Yazdır");
                                adaptor.notifyDataSetChanged();
                                txtAramas.performClick();
                            }
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });

        ArrayList<String> customerList = getCDizaynList();

        //Create adapter
        ArrayAdapter<String> adapter2 = new ArrayAdapter<>(activity, android.R.layout.simple_spinner_item, customerList);
        //Set adapter
        dizayn.setAdapter(adapter2);


        adaptor = new EtiketA4Adapter(activity, _listStok, context);
        exampleRecyclerView.setAdapter(adaptor);

        /*txtAramas.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtAramas.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            btnAra.performClick();

                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });*/


        btnOkut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "ActivityA4Etiket";
                dialogFragment.show(getSupportFragmentManager(), "dialog");
            }
        });

        btnYazdir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (!HelpersRepository.isEmptyString(dizayn.getText().toString())) {
                    List<PostEtiket> _list = new ArrayList<>();
                    for (STOK_KARTLARI ss :
                            _listStok) {

                        PostEtiket e = new PostEtiket();
                        e.setStok_barkod1(ss.getStok_barkod1());
                        e.setStok_fiyati1(ss.getStok_fiyati1());
                        e.setStok_fiyati2(ss.getStok_fiyati2());
                        e.setStok_cinsi1(ss.getStok_cinsi1());
                        e.setStok_kod(ss.getStok_kod());
                        _list.add(e);
                    }

                    PostEtiketView etiketView = new PostEtiketView();
                    etiketView.setEtiketList(_list);
                    etiketView.setDizaynAdi(dizayn.getText().toString());
                    Gson gson = new Gson();
                    String json = gson.toJson(etiketView);
                    EtiketResult result = stokRepo.etiketBasV5(etiketView);
                    if (result == null) {
                        Toast.makeText(ActivityA4Etiket.this, "Sistemsel bir hata ile karşılaşıldı", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    Toast.makeText(ActivityA4Etiket.this, result.getMessage(), Toast.LENGTH_SHORT).show();
                      /*  if (result.isStatus()) {
                            Intent intent = getIntent();
                            activity.finish();
                            startActivity(intent);
                        }*/


                } else {
                    List<DIZAYNLAR> _dizaynList = stokRepo.getA4DizaynList();
                    AlertDialog.Builder builderSingle = new AlertDialog.Builder(activity);
                    builderSingle.setTitle("Dizayn Seçiniz:-");

                    final ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(activity, android.R.layout.select_dialog_item);

                    for (DIZAYNLAR dd :
                            _dizaynList) {
                        arrayAdapter.add(dd.getAdi().trim());
                    }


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

                            List<PostEtiket> _list = new ArrayList<>();
                            for (STOK_KARTLARI ss :
                                    _listStok) {

                                PostEtiket e = new PostEtiket();
                                e.setStok_barkod1(ss.getStok_barkod1());
                                e.setStok_fiyati1(ss.getStok_fiyati1());
                                e.setStok_fiyati2(ss.getStok_fiyati2());
                                e.setStok_cinsi1(ss.getStok_cinsi1());
                                e.setStok_kod(ss.getStok_kod());
                                _list.add(e);
                            }

                            PostEtiketView etiketView = new PostEtiketView();
                            etiketView.setEtiketList(_list);
                            etiketView.setDizaynAdi(strName);
                            Gson gson = new Gson();
                            String json = gson.toJson(etiketView);
                            EtiketResult result = stokRepo.etiketBasV5(etiketView);
                            if (result == null) {
                                Toast.makeText(ActivityA4Etiket.this, "Sistemsel bir hata ile karşılaşıldı", Toast.LENGTH_SHORT).show();
                                return;
                            }
                            Toast.makeText(ActivityA4Etiket.this, result.getMessage(), Toast.LENGTH_SHORT).show();
                      /*  if (result.isStatus()) {
                            Intent intent = getIntent();
                            activity.finish();
                            startActivity(intent);
                        }*/

                            dialog.dismiss();
                        }
                    });
                    builderSingle.show();
                }


            }
        });

        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (HelpersRepository.isEmptyString(txtAramas.getText().toString())) {

                    new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Arama")
                            .setContentText("Aranacak ürünü giriniz.!")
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

                List<STOK_KARTLARI> _arama = stokRepo.getStokList(txtAramas.getText().toString(), "i");


                if (_arama == null) {
                    new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Arama")
                            .setContentText("Ürün bulunamadı!")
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

                if (_arama.size() == 0) {
                    Toast.makeText(ActivityA4Etiket.this, txtAramas.getText().toString() + " nolu barkod bulunamadı!", Toast.LENGTH_SHORT).show();
                    txtAramas.performClick();
                    return;
                }

                if (_arama.size() == 1) {
                    int count = _listStok.size() + 1;
                    for (STOK_KARTLARI ss :
                            _arama) {
                        for (int a = 1; a <= Integer.valueOf(txtMiktar.getText().toString()); a++) {
                            //ss.setStok_renk_no(count);
                            //ss.setStok_not(String.valueOf(count));
                            _listStok.add(0, ss);

                        }
                        adaptor.notifyDataSetChanged();
                        txtMiktar.setText("1");
                        txtAramas.setFocusable(true);
                        int countModel = _listStok.size();
                        btnYazdir.setText(String.valueOf(countModel) + " Adet Toplam - Yazdır");
                        txtAramas.performClick();

                        return;
                    }
                }

                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi4);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                Button btnTumunuSec = (Button) dialog.findViewById(R.id.btnTumuSec);
                Button btnEkle = (Button) dialog.findViewById(R.id.btnEkle);
                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                StokListesiAdapter3 adaptor1 = new StokListesiAdapter3(activity, _arama, context);
                exampleRecyclerView2.setAdapter(adaptor1);

                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });

                exampleRecyclerView2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        STOK_KARTLARI _views = _arama.get(i);

                     /*   int count = _listStok.size() + 1;

                        for (int a = 1; a <= Integer.valueOf(txtMiktar.getText().toString()); a++) {
                            _views.setStok_renk_no(count);
                            _views.setStok_not(String.valueOf(count));
                            _listStok.add(0, _views);
                            count++;
                        }
                        dialog.dismiss();*/


                        if (_views.isSelect()) {
                            _views.setSelect(false);
                        } else {
                            _views.setSelect(true);
                        }

                        adaptor1.notifyDataSetChanged();

                    }
                });

                btnTumunuSec.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        for (STOK_KARTLARI ss :
                                _arama) {
                            if (ss.isSelect()) {
                                ss.setSelect(false);
                            } else {
                                ss.setSelect(true);
                            }
                        }
                        adaptor1.notifyDataSetChanged();
                    }
                });

                btnEkle.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        for (STOK_KARTLARI ss :
                                _arama) {

                            if (!ss.isSelect()) continue;

                            int count = _listStok.size() + 1;
                            for (int a = 1; a <= Integer.valueOf(txtMiktar.getText().toString()); a++) {
                                ss.setStok_renk_no(count);
                                ss.setStok_not(String.valueOf(count));
                                _listStok.add(0, ss);
                                count++;
                            }
                        }

                        txtMiktar.setText("1");
                        txtAramas.setFocusable(true);
                        int countModel = _listStok.size();
                        btnYazdir.setText(String.valueOf(countModel) + " Adet Toplam - Yazdır");
                        adaptor.notifyDataSetChanged();
                        dialog.dismiss();
                        txtMiktar.setText("1");
                    }
                });

                dialog.show();
            }
        });

        txtAramas.requestFocus();

        txtAramas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtAramas.requestFocus();
                txtAramas.selectAll();
            }
        });

        btnReyonTanimlama.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                List<StokEksikListesiView> model = new ArrayList<>();
                for (STOK_KARTLARI ss :
                        _listStok) {
                    StokEksikListesiView _model = new StokEksikListesiView();
                    _model.setStok_barkod1(ss.getStok_barkod1());
                    _model.setStok_cinsi1(ss.getStok_cinsi1());
                    _model.setStok_kod(ss.getStok_kod());
                    _model.setStok_recno(ss.getStok_recno());
                    _model.setReyon("");
                    _model.setAlt_reyon("");

                    model.add(_model);
                }

                ActivityStokReyonTanimla.sendData(model);
                Intent intent = new Intent(activity, ActivityStokReyonTanimla.class);
                startActivity(intent);
            }
        });


        Kullanicilar kullanici = HelpersRepository.isLogin();
        if (kullanici != null) {
            if (kullanici.getYetki() == 2) {
                dizayn.setText(kullanici.getDizayn());
                dizayn.setEnabled(false);
            }
        } else
            dizayn.setVisibility(View.GONE);
    }

    public static void sendDataBarkod(String resultData) {
        List<STOK_KARTLARI> _stokKart = stokRepo.getStokList(resultData, "i");
        int count = _listStok.size() + 1;
        if (_stokKart.size() == 0) {
            Toast.makeText(activity, "Ürün Bulunamadı", Toast.LENGTH_SHORT).show();
            return;
        } else {
            for (STOK_KARTLARI ss :
                    _stokKart) {
                ss.setStok_renk_no(count);
                ss.setStok_not(String.valueOf(count));
                _listStok.add(0, ss);
                count++;


                for (int i = 1; i < Integer.valueOf(txtMiktar.getText().toString()); i++) {
                    ss.setStok_renk_no(count);
                    ss.setStok_not(String.valueOf(count));
                    _listStok.add(0, ss);
                    count++;
                }


                /*PostEtiket etiket = new PostEtiket();
                etiket.setStok_kod(ss.getStok_kod());
                etiket.setStok_cinsi1(ss.getStok_cinsi1());
                etiket.setStok_fiyati1(ss.getStok_fiyati1());
                etiket.setStok_barkod1(ss.getStok_barkod1());

                _list.add(etiket);*/

            }
            int countModel = _listStok.size();
            btnYazdir.setText(String.valueOf(countModel) + " Adet Toplam - Yazdır");
            adaptor.notifyDataSetChanged();

            btnOkut.performClick();
        }
    }

    public static void sendDataBarkodV2(String resultData) {
        List<STOK_KARTLARI> _stokKart = stokRepo.getStokList(resultData, "i");
        int count = _listStok.size() + 1;
        if (_stokKart.size() == 0) {
            Toast.makeText(activity, "Ürün Bulunamadı", Toast.LENGTH_SHORT).show();
            return;
        } else {
            for (STOK_KARTLARI ss :
                    _stokKart) {
                ss.setStok_renk_no(count);
                ss.setStok_not(String.valueOf(count));
                _listStok.add(0, ss);
                count++;


                for (int i = 1; i < Integer.valueOf(txtMiktar.getText().toString()); i++) {
                    ss.setStok_renk_no(count);
                    ss.setStok_not(String.valueOf(count));
                    _listStok.add(0, ss);
                    count++;
                }


                /*PostEtiket etiket = new PostEtiket();
                etiket.setStok_kod(ss.getStok_kod());
                etiket.setStok_cinsi1(ss.getStok_cinsi1());
                etiket.setStok_fiyati1(ss.getStok_fiyati1());
                etiket.setStok_barkod1(ss.getStok_barkod1());

                _list.add(etiket);*/

            }
            int countModel = _listStok.size();
            btnYazdir.setText(String.valueOf(countModel) + " Adet Toplam - Yazdır");
            adaptor.notifyDataSetChanged();
            txtMiktar.setText("1");
            btnOkut.performClick();
        }
    }

    public static void updateData() {
        int countModel = _listStok.size();
        btnYazdir.setText(String.valueOf(countModel) + " Adet Toplam - Yazdır");
    }

    private ArrayList<String> getCDizaynList() {
        ArrayList<String> customers = new ArrayList<>();

        List<DIZAYNLAR> _dizaynList = stokRepo.getA4DizaynList();
        if (_dizaynList == null)
            return customers;

        for (DIZAYNLAR cc :
                _dizaynList) {
            customers.add(cc.getAdi().toString().trim());
        }

        return customers;
    }
}