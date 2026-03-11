package com.example.petkommobilapp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.petkommobilapp.ADAPTER.SayimAdapter;
import com.example.petkommobilapp.ADAPTER.StokViewListAdapte;
import com.example.petkommobilapp.DATA.DEPO_KART;
import com.example.petkommobilapp.DATA.SAYIM_HAREKET;
import com.example.petkommobilapp.DATA.SAYIM_KART;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.FRAGMENT.Fragment_Dialog_Barcode;
import com.example.petkommobilapp.REPOSITORY.DepoRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.SayimRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.google.gson.Gson;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivitySayim extends AppCompatActivity {


    static Button btnOkut, btnAra, btnKaydet;
    static EditText txtArama, txtMiktar;
    static StokRepository stokRepo;
    static Activity activity;
    static Context context;
    private static ListView exampleRecyclerView;
    private static List<SAYIM_HAREKET> _list;
    private RecyclerView exampleRecyclerView1;
    private static String tarih;
    Calendar myCalendar;
    static SayimAdapter adaptorHareket;
    static Dialog dialog;
    public static final int PAGE_START = 1;
    private int currentPage = PAGE_START;
    private StokViewListAdapte mRecyclerViewAdapter;
    private boolean isLoading = false;
    private boolean isLastPage = false;

    SayimRepository sayimOp;
    DepoRepository depoRepo;


    @Override
    protected void onStart() {
        super.onStart();
        hideKeyboard(this);
    }

    @Override
    public void onBackPressed() {
        if (_list.size() == 0) {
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
                            ActivitySayim.super.onBackPressed();
                        }
                    })
                    .show();
        }
    }

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sayim);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }


        activity = this;
        context = getApplicationContext();
        sayimOp = new SayimRepository();
        stokRepo = new StokRepository();
        depoRepo = new DepoRepository();
        _list = new ArrayList<>();
        ListView exampleRecyclerView2 = (ListView) findViewById(R.id.list_item);
        adaptorHareket = new SayimAdapter(activity, _list, context);
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);
        exampleRecyclerView2.setAdapter(adaptorHareket);
        btnOkut = (Button) findViewById(R.id.btnBarkodOku);
        btnAra = (Button) findViewById(R.id.btnAra);
        btnKaydet = (Button) findViewById(R.id.btnKaydet);
        txtArama = (EditText) findViewById(R.id.txtArama);
        txtMiktar = (EditText) findViewById(R.id.txtMiktar);
        final AutoCompleteTextView depoAutoTV = findViewById(R.id.depoTextView);
        myCalendar = Calendar.getInstance();
        String myFormat2 = "yyyy-MM-dd";
        SimpleDateFormat sdf2 = new SimpleDateFormat(myFormat2, Locale.US);

        txtArama.setTextIsSelectable(true);


        tarih = String.valueOf(sdf2.format(myCalendar.getTime()));

        btnOkut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "ActivitySayim";
                dialogFragment.show(getSupportFragmentManager(), "dialog");
            }
        });

        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (txtArama.getText() == null) {
                    Toast.makeText(ActivitySayim.this, "Arama kelime giriniz...", Toast.LENGTH_SHORT).show();
                    return;
                }

                dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi3);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                Button btnAra = (Button) dialog.findViewById(R.id.btnAra);
                Button btnYeniUrunEkle = (Button) dialog.findViewById(R.id.btnYeniUrunEkle);
                EditText txtaramas = (EditText) dialog.findViewById(R.id.txtAramad);
                btnKapat.setVisibility(View.GONE);
                btnAra.setVisibility(View.GONE);
                btnYeniUrunEkle.setVisibility(View.GONE);
                txtaramas.setVisibility(View.GONE);


                List<STOK_KARTLARI> _stokList = stokRepo.getStokList("0", "10", txtArama.getText().toString());
                if (_stokList.size() == 0) {
                    Toast.makeText(activity, "Stok Bulunamadı!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (_stokList.size() == 1) {


                    for (STOK_KARTLARI ss :
                            _stokList) {

                        for (SAYIM_HAREKET yy :
                                _list) {
                            if (yy.getSayha_stok_recno() == ss.getStok_recno()) {
                             /*   double miktar = yy.getSayha_sayilan();
                                miktar = miktar + 1;
                                yy.setSayha_sayilan(miktar);*/

                                double miktar = yy.getSayha_sayilan();
                                if (HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                                    miktar = miktar + 1;
                                } else {
                                    miktar = miktar + Integer.valueOf(txtMiktar.getText().toString());
                                }

                                yy.setSayha_sayilan(miktar);


                                dialog.dismiss();
                                txtArama.setText("");

                                SAYIM_HAREKET hh = yy;
                                _list.remove(yy);
                                _list.add(0, hh);
                                txtMiktar.setText("1");
                                adaptorHareket.notifyDataSetChanged();
                                return;

                            }
                        }


                        SAYIM_HAREKET hareket = new SAYIM_HAREKET();
                        hareket.setSayha_aciklama("");
                        hareket.setSayha_alis_deger(0);
                        hareket.setSayha_barkod(ss.getStok_barkod1());
                        hareket.setSayha_depoadi("");
                        hareket.setSayha_duzelt_cik(0);
                        hareket.setSayha_duzelt_gir(0);
                        hareket.setSayha_fark(0);
                        hareket.setSayha_fark_tutar(0);
                        hareket.setSayha_mal_deger(0);
                        hareket.setSayha_mal_kdvsiz(0);
                        hareket.setSayha_on_bakiye(0);
                        hareket.setSayha_satis_deger(0);
                        hareket.setSayha_satis_fiy(0);
                        if (HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                            hareket.setSayha_sayilan(1);
                        } else {
                            hareket.setSayha_sayilan(Integer.valueOf(txtMiktar.getText().toString()));
                        }
                        hareket.setSayha_son_bakiye(ss.getStok_bakiye());
                        hareket.setSayha_stok_recno(ss.getStok_recno());
                        hareket.setSayha_stokcinsi(ss.getStok_cinsi1());
                        hareket.setSayha_stokkodu(ss.getStok_kod());
                        hareket.setSayha_tarih(tarih);
                        hareket.setReyon(ss.getStok_reyon() + " > " + ss.getStok_grup());

                        _list.add(0, hareket);

                        adaptorHareket.notifyDataSetChanged();

                        txtMiktar.setText("1");
                        dialog.dismiss();
                        txtArama.setText("");
                        return;
                    }
                }

                exampleRecyclerView1 = (RecyclerView) dialog.findViewById(R.id.list_item);
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
                linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
                exampleRecyclerView1.setLayoutManager(linearLayoutManager);
                StokViewListAdapte adaptor = new StokViewListAdapte(activity, _stokList);
                exampleRecyclerView1.setAdapter(adaptor);

                exampleRecyclerView1.addOnScrollListener(new PaginationScrollListener(linearLayoutManager) {
                    @Override
                    protected void loadMoreItems() {
                        //isLoading = true;
                        currentPage++;
                        int index = currentPage;

                        List<STOK_KARTLARI> _stoklist = stokRepo.getStokList(String.valueOf(index), "10", txtArama.getText().toString());

                        //getSiparisList2(10, index);
                        if (_stoklist.size() <= 0)
                            return;


                        _stokList.addAll(_stoklist);
                        mRecyclerViewAdapter = new StokViewListAdapte(activity, _stokList);

                        exampleRecyclerView1.setAdapter(mRecyclerViewAdapter);
                        //isLoading = false;
                    }

                    @Override
                    public boolean isLastPage() {
                        return isLastPage;
                    }

                    @Override
                    public boolean isLoading() {
                        return isLoading;
                    }
                });

                exampleRecyclerView1.addOnItemTouchListener(
                        new RecyclerItemClickListener(context, exampleRecyclerView1, new RecyclerItemClickListener.OnItemClickListener() {
                            @Override
                            public void onItemClick(View view, int position) {

                                STOK_KARTLARI stokModel = _stokList.get(position);
                                SAYIM_HAREKET hareket = new SAYIM_HAREKET();
                                hareket.setSayha_aciklama("");
                                hareket.setSayha_alis_deger(0);
                                hareket.setSayha_barkod(stokModel.getStok_barkod1());
                                hareket.setSayha_depoadi("");
                                hareket.setSayha_duzelt_cik(0);
                                hareket.setSayha_duzelt_gir(0);
                                hareket.setSayha_fark(0);
                                hareket.setSayha_fark_tutar(0);
                                hareket.setSayha_mal_deger(0);
                                hareket.setSayha_mal_kdvsiz(0);
                                hareket.setSayha_on_bakiye(0);
                                hareket.setSayha_satis_deger(0);
                                hareket.setSayha_satis_fiy(0);
                                if (HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                                    hareket.setSayha_sayilan(1);
                                } else {
                                    hareket.setSayha_sayilan(Integer.valueOf(txtMiktar.getText().toString()));
                                }
                                hareket.setSayha_son_bakiye(stokModel.getStok_bakiye());
                                hareket.setSayha_stok_recno(stokModel.getStok_recno());
                                hareket.setSayha_stokcinsi(stokModel.getStok_cinsi1());
                                hareket.setSayha_stokkodu(stokModel.getStok_kod());
                                hareket.setSayha_tarih(tarih);
                                hareket.setReyon(stokModel.getStok_reyon() + " > " + stokModel.getStok_grup());

                                _list.add(0, hareket);

                                adaptorHareket.notifyDataSetChanged();
                                txtMiktar.setText("1");
                                dialog.dismiss();
                                txtArama.setText("");

                            }

                            @Override
                            public void onLongItemClick(View view, int position) {


                            }
                        })
                );

                dialog.show();
            }
        });

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (_list.size() == 0) {
                    new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("SAYIM")
                            .setContentText("Herhangi bir ürün eklemediniz.")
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

                if (HelpersRepository.isEmptyString(depoAutoTV.getText().toString())) {
                    Toast.makeText(ActivitySayim.this, "Depo seçimiz yapınız....", Toast.LENGTH_SHORT).show();
                    return;
                }

                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("Kaydetmek istediğinize emin misiniz?")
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

                                String[] depoKart = depoAutoTV.getText().toString().split("~");


                                SAYIM_KART _kart = new SAYIM_KART();
                                _kart.setSay_aciklama("");
                                //_kart.setSay_degisimtarihi(tarih);
                                _kart.setSay_depoadi(depoKart[2]);
                                _kart.setSay_depokodu(depoKart[1]);
                                //_kart.setSay_kesin(false);
                                _kart.setSay_kesin2(0);
                                //_kart.setSay_kesintarihi(null);
                                _kart.setSay_sec(false);
                                _kart.setSay_tarih(tarih);
                                _kart.setSay_degisimtarihi(tarih);
                                //_kart.setSay_terminal_rec("");
                                _kart.set_hareket(_list);

                                Gson gson = new Gson();
                                String json = gson.toJson(_kart);


                                Api2Result apiResult = sayimOp.post(_kart);
                                if (apiResult != null) {
                                    if (apiResult.getStatus().equals("success")) {

                                        new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                                .setTitleText("SAYIM")
                                                .setContentText("Kayıt Tamamlandı")
                                                .setConfirmText("Tamam")
                                                .showCancelButton(false)
                                                .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                                    @Override
                                                    public void onClick(SweetAlertDialog sweetAlertDialog) {
                                                        Intent intent = getIntent();
                                                        activity.finish();
                                                        startActivity(intent);
                                                        sweetAlertDialog.cancel();


                                                    }
                                                })
                                                .show();


                                    } else {
                                        new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                                                .setTitleText("SAYIM")
                                                .setContentText(apiResult.getMessage())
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


                            }
                        }).show();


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
                            btnAra.performClick();
                            hideKeyboard(activity);
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });

        ArrayList<String> customerList = getDepoList();

        //Create adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(activity, android.R.layout.simple_spinner_item, customerList);

        //Set adapter
        depoAutoTV.setAdapter(adapter);

        findViewById(R.id.lnSayim).setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(getCurrentFocus().getWindowToken(), 0);
                return true;
            }
        });

        txtArama.requestFocus();

    }


    public static void sendData(String resultData) {

        List<STOK_KARTLARI> _stokKart = stokRepo.getStokList(resultData, "");

        if (_stokKart == null) {
            Toast.makeText(activity, "Stok Çekilemedi. Servis Hatası...", Toast.LENGTH_SHORT).show();
            return;
        }

        if (_stokKart.size() == 1) {

            for (STOK_KARTLARI stokModel :
                    _stokKart) {


                for (SAYIM_HAREKET ss :
                        _list) {
                    if (ss.getSayha_stok_recno() == stokModel.getStok_recno()) {

                        double miktar = ss.getSayha_sayilan();
                        ss.setSayha_sayilan(ss.getSayha_sayilan() + 1);
                        adaptorHareket.notifyDataSetChanged();
                        return;

                    }
                }

                SAYIM_HAREKET hareket = new SAYIM_HAREKET();
                hareket.setSayha_aciklama("");
                hareket.setSayha_alis_deger(0);
                hareket.setSayha_barkod(stokModel.getStok_barkod1());
                hareket.setSayha_depoadi("");
                hareket.setSayha_duzelt_cik(0);
                hareket.setSayha_duzelt_gir(0);
                hareket.setSayha_fark(0);
                hareket.setSayha_fark_tutar(0);
                hareket.setSayha_mal_deger(0);
                hareket.setSayha_mal_kdvsiz(0);
                hareket.setSayha_on_bakiye(0);
                hareket.setSayha_satis_deger(0);
                hareket.setSayha_satis_fiy(0);
                if (HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                    hareket.setSayha_sayilan(1);
                } else {
                    hareket.setSayha_sayilan(Integer.valueOf(txtMiktar.getText().toString()));
                }
                hareket.setSayha_son_bakiye(stokModel.getStok_bakiye());
                hareket.setSayha_stok_recno(stokModel.getStok_recno());
                hareket.setSayha_stokcinsi(stokModel.getStok_cinsi1());
                hareket.setSayha_stokkodu(stokModel.getStok_kod());
                hareket.setSayha_tarih(tarih);
                hareket.setReyon(stokModel.getStok_reyon() + " > " + stokModel.getStok_grup());

                _list.add(0, hareket);

                adaptorHareket.notifyDataSetChanged();

            }

        }


    }

    private ArrayList<String> getDepoList() {
        ArrayList<String> customers = new ArrayList<>();

        List<DEPO_KART> _cariList = depoRepo.getDepoListesi();
        if (_cariList == null)
            return customers;

        for (DEPO_KART cc :
                _cariList) {
            customers.add(cc.getDepo_recno() + "~" + cc.getDepo_kod().trim() + "~" + cc.getDepo_adi().trim());
        }

        return customers;
    }

    public static void hideKeyboard() {
        HelpersRepository.hideKeyboard(activity);
    }

    public static void hideKeyboard(Activity activity) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Activity.INPUT_METHOD_SERVICE);
        //Find the currently focused view, so we can grab the correct window token from it.
        View view = activity.getCurrentFocus();
        //If no view currently has focus, create a new one, just so we can grab a window token from it
        if (view == null) {
            view = new View(activity);
        }
        imm.hideSoftInputFromWindow(txtArama.getWindowToken(), 0);
    }
}