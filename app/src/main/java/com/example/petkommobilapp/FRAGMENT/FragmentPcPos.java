package com.example.petkommobilapp.FRAGMENT;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.example.petkommobilapp.ADAPTER.CariListesiAdapter;
import com.example.petkommobilapp.ADAPTER.MyPagerAdapterPCPOS;
import com.example.petkommobilapp.ADAPTER.PcPOSListAdapter;
import com.example.petkommobilapp.ADAPTER.PcPOSPluListAdapter;
import com.example.petkommobilapp.ADAPTER.PcTusReyonListesiAdapter;
import com.example.petkommobilapp.ADAPTER.StokViewListAdapte;
import com.example.petkommobilapp.ActivityPcPOS;
import com.example.petkommobilapp.ActivityPcPosFisListesi;
import com.example.petkommobilapp.ActivityStok;
import com.example.petkommobilapp.DATA.AYARLAR;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.DATA.Fatura;
import com.example.petkommobilapp.DATA.PCTUS_REYON;
import com.example.petkommobilapp.DATA.PCTUS_URUN;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.LOCALDATABASE.DatabaseSqlite;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.FaturaRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.PluRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.RecyclerItemClickListener;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.FaturaHareketView;
import com.example.petkommobilapp.VIEW.FaturaView;
import com.example.petkommobilapp.VIEW.Kullanicilar;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import cn.pedant.SweetAlert.SweetAlertDialog;


public class FragmentPcPos extends Fragment {
    public static CARI_HESAPLAR cariHesap;
    List<CARI_HESAPLAR> _cariList;
    private RecyclerView exampleRecyclerView1;
    static Dialog dialog;
    static View myView;
    public static EditText txtBarkod;
    static TextView txtToplamTutar;
    static DatabaseSqlite db;
    static List<FaturaHareketView> _faturaHareketView;
    static ListView exampleRecyclerView;
    static RecyclerView exampleRecyclerView2;
    static PcPOSListAdapter adaptor;
    StokViewListAdapte adaptor2;
    static Activity activity;
    Button btnCarpi2, btnCarpi3, btnCarpi4, btnCarpi5;
    Button btnFiyat1, btnFiyat2, btnFiyat3;
    static Button btnIptal, btnFiyatlaSat, btnUrunEkle, btnIskonto, btnNakit, btnKredi, btnBarkod, btnPcPOsFisler, btnPLular, btnMusteriSec, btnVeresiye;
    static int fiyatSelected = 1;
    static StokRepository stokRepo;
    static FaturaRepository fatRepo;
    CariRepository cariRepo;
    private List<STOK_KARTLARI> _stokList;

    @Override
    public void onStart() {
        super.onStart();
        //loadData();

        hideKeyboard(getActivity());
    }

    @Override
    public void onResume() {

        super.onResume();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        View decorView = activity.getWindow().getDecorView();
        int uiOptions = View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_FULLSCREEN;
        decorView.setSystemUiVisibility(uiOptions);
        super.onActivityResult(requestCode, resultCode, data);
    }

    public static FragmentPcPos newInstance(String param1, String param2) {
        FragmentPcPos fragment = new FragmentPcPos();
        Bundle args = new Bundle();

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        myView = inflater.inflate(R.layout.fragment_pc_pos, container, false);
        txtBarkod = (EditText) myView.findViewById(R.id.txtArama);
        txtToplamTutar = (TextView) myView.findViewById(R.id.txtToplamTutar);
        exampleRecyclerView = (ListView) myView.findViewById(R.id.list_item);
        Button btnFisIptal = (Button) myView.findViewById(R.id.btnFisIptal);
        btnIptal = (Button) myView.findViewById(R.id.btnIptal);
        btnCarpi2 = (Button) myView.findViewById(R.id.btnCarpi2);
        btnCarpi3 = (Button) myView.findViewById(R.id.btnCarpi3);
        btnCarpi4 = (Button) myView.findViewById(R.id.btnCarpi4);
        btnCarpi5 = (Button) myView.findViewById(R.id.btnCarpi5);
        btnFiyat2 = (Button) myView.findViewById(R.id.btnFiyat2);
        btnFiyat3 = (Button) myView.findViewById(R.id.btnFiyat3);
        btnFiyat1 = (Button) myView.findViewById(R.id.btnFiyat1);
        btnFiyatlaSat = (Button) myView.findViewById(R.id.btnFiyatlaSat);
        btnUrunEkle = (Button) myView.findViewById(R.id.btnUrunEkle);
        btnIskonto = (Button) myView.findViewById(R.id.btnIskonto);
        btnNakit = (Button) myView.findViewById(R.id.btnNakit);
        btnKredi = (Button) myView.findViewById(R.id.btnKredi);
        btnBarkod = (Button) myView.findViewById(R.id.btnBarkod);
        btnPcPOsFisler = (Button) myView.findViewById(R.id.btnPcposFisler);
        btnPLular = (Button) myView.findViewById(R.id.btnPLU);
        btnMusteriSec = (Button) myView.findViewById(R.id.btnMusteriSec);
        btnVeresiye = (Button) myView.findViewById(R.id.btnVeresiye);
        db = new DatabaseSqlite();
        activity = getActivity();
        stokRepo = new StokRepository();
        fatRepo = new FaturaRepository();
        _faturaHareketView = new ArrayList<>();

        adaptor = new PcPOSListAdapter(getActivity(), _faturaHareketView, getContext());
        exampleRecyclerView.setAdapter(adaptor);

        txtBarkod.requestFocus();
        hideKeyboard(activity);

        cariRepo = new CariRepository();
        btnMusteriSec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Kullanicilar _plasiyer = HelpersRepository.isLogin();
                AYARLAR ayar = HelpersRepository.getAyarlar();
                if (ayar.isFatOffline()) {
                    _cariList = db.getCariHesaplar(getContext());
                } else {
                    _cariList = cariRepo.getCariListesiByCariUnvan("", _plasiyer.getKullanici());
                    if (_cariList == null) {
                        _cariList = db.getCariHesaplar(getContext());
                    }
                }


                if (_cariList == null) {
                    Toast.makeText(activity, "Cari Listesi Çekilemedi", Toast.LENGTH_SHORT).show();
                    return;
                }

                final List<CARI_HESAPLAR>[] cariHesaplars = new List[]{new ArrayList<>()};

                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                EditText txtaramas = (EditText) dialog.findViewById(R.id.txtAramad);

                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                CariListesiAdapter adaptor = new CariListesiAdapter(activity, _cariList, getContext());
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
                        CARI_HESAPLAR _views = null;
                        if (cariHesaplars[0].size() != 0) {
                            _views = cariHesaplars[0].get(i);
                        } else {
                            _views = _cariList.get(i);
                        }
                        cariHesap = _views;
                        dialog.dismiss();

                    }
                });

                txtaramas.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {


                        String arama = txtaramas.getText().toString();
                        if (HelpersRepository.isEmptyString(txtaramas.getText().toString())) {
                            CariListesiAdapter adaptor = new CariListesiAdapter(activity, _cariList, getContext());
                            exampleRecyclerView2.setAdapter(adaptor);
                            cariHesaplars[0] = new ArrayList<>();
                            return;
                        }

                        cariHesaplars[0] = new ArrayList<>();
                        for (CARI_HESAPLAR ss :
                                _cariList) {

                            if ((ss.getCari_unvan1().toUpperCase())
                                    .contains(txtaramas.getText().toString().toUpperCase())) {
                                cariHesaplars[0].add(ss);
                            }

                        }

                        CariListesiAdapter adaptor = new CariListesiAdapter(activity, cariHesaplars[0], getContext());
                        exampleRecyclerView2.setAdapter(adaptor);
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });

                txtaramas.requestFocus();
                InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(txtaramas, InputMethodManager.SHOW_IMPLICIT);

                dialog.show();
            }
        });

        btnPcPOsFisler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), ActivityPcPosFisListesi.class);
                ActivityPcPosFisListesi.param1 = "PCPOS";
                startActivity(intent);
            }
        });

        btnBarkod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "PCPOS";
                dialogFragment.show(getFragmentManager(), "dialog");
            }
        });

        btnNakit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Kaydet("Nakit", _faturaHareketView);
                _faturaHareketView.clear();
            }
        });

        btnKredi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Kaydet("Kredi", _faturaHareketView);
                _faturaHareketView.clear();
            }
        });

        btnIskonto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final EditText input = new EditText(activity);
                input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                //input.setText(txtMiktar.getText().toString());
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(activity);
                alertDialog.setTitle("İSKONTO");
                alertDialog.setPositiveButton("Tamam",
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface arg0, int arg1) {
                                if (HelpersRepository.isEmptyString(input.getText().toString())) {
                                    Toast.makeText(activity, "Fiyat giriniz....", Toast.LENGTH_SHORT).show();
                                    return;
                                }
                                for (FaturaHareketView ff :
                                        _faturaHareketView) {
                                    ff.setFth_iskonto1(Double.valueOf(input.getText().toString()));
                                    ff.hesaplamaDahil();
                                    hesapla();
                                }

                            }
                        });

                alertDialog.setNegativeButton("Vazgeç",
                        new DialogInterface.OnClickListener() {

                            @Override
                            public void onClick(DialogInterface arg0, int arg1) {


                            }
                        });

                input.setHint("iSKONTO % GİR");
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.MATCH_PARENT);
                input.setLayoutParams(lp);
                alertDialog.setView(input);
                alertDialog.show();
                input.setText("");

                input.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View v, boolean hasFocus) {
                        input.post(new Runnable() {
                            @Override
                            public void run() {
                                InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                                inputMethodManager.showSoftInput(input, InputMethodManager.SHOW_IMPLICIT);
                            }
                        });
                    }
                });
                input.requestFocus();

            }
        });

        btnUrunEkle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi3);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                Button btnAra = (Button) dialog.findViewById(R.id.btnAra);
                Button btnYeniUrunEkle = (Button) dialog.findViewById(R.id.btnYeniUrunEkle);
                Button btnekle = (Button) dialog.findViewById(R.id.btnEkle);
                Button btnTumunuSec = (Button) dialog.findViewById(R.id.btnTumuSec);
                EditText txtaramas = (EditText) dialog.findViewById(R.id.txtAramad);


                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });

                txtaramas.setOnKeyListener(new View.OnKeyListener() {
                    @Override
                    public boolean onKey(View view, int i, KeyEvent keyEvent) {
                        /*if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                            btnAra.performClick();

                        }
                        return false;*/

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
                });

                btnAra.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        _stokList = db.getStokListesi(activity, txtaramas.getText().toString());
                        if (_stokList.size() == 1) {

                            for (STOK_KARTLARI stokModel :
                                    _stokList) {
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
                                hareketView.setFth_fiyati1(stokModel.getStok_fiyati1());
                                hareketView.setFth_fiyati2(stokModel.getStok_fiyati2());
                                hareketView.setFth_fiyati3(stokModel.getStok_fiyati3());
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
                                hareketView.setFth_tip(SiparisCariFragment.tip);
                                hareketView.setFth_tutari(0);
                                hareketView.setFth_tutari2(0);
                                hareketView.setFth_tutari3(0);
                                hareketView.setAlis_fiyat(stokModel.getStok_alis());
                                hareketView.setMaliyet_fiyat(stokModel.getStok_maliyet());
                                hareketView.setStok_bakiye(stokModel.getStok_bakiye());

                                _faturaHareketView.add(0, hareketView);

                                hareketView.hesaplama();
                                adaptor.notifyDataSetChanged();
                                hesapla();
                                dialog.dismiss();
                            }
                        }
                        exampleRecyclerView2 = null;
                        exampleRecyclerView2 = (RecyclerView) dialog.findViewById(R.id.list_item);
                        exampleRecyclerView2.setAdapter(null);
                        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
                        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
                        exampleRecyclerView2.setLayoutManager(linearLayoutManager);
                        adaptor2 = new StokViewListAdapte(activity, _stokList);
                        exampleRecyclerView2.setAdapter(adaptor2);
                        adaptor.notifyDataSetChanged();


                        exampleRecyclerView2.addOnItemTouchListener(
                                new RecyclerItemClickListener(getActivity(), exampleRecyclerView2, new RecyclerItemClickListener.OnItemClickListener() {
                                    @Override
                                    public void onItemClick(View view, int position) {

                                        STOK_KARTLARI stokModel = _stokList.get(position);

                                        if (stokModel.isSelect()) {
                                            stokModel.setSelect(false);
                                        } else {
                                            stokModel.setSelect(true);
                                        }


                                        adaptor2.notifyDataSetChanged();


                                        //dialog.dismiss();

                                    }

                                    @Override
                                    public void onLongItemClick(View view, int position) {


                                    }
                                })
                        );
                        //HelpersRepository.hideKeyboard(activity);

                    }
                });

                btnYeniUrunEkle.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Intent intent = new Intent(getActivity(), ActivityStok.class);
                        FragmentStok.ARG_PARAM3 = "FATURA";
                        startActivity(intent);
                    }
                });

                btnekle.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        for (STOK_KARTLARI stokModel :
                                _stokList) {
                            if (!stokModel.isSelect()) continue;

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
                            hareketView.setFth_fiyati1(stokModel.getStok_fiyati1());
                            hareketView.setFth_fiyati2(stokModel.getStok_fiyati2());
                            hareketView.setFth_fiyati3(stokModel.getStok_fiyati3());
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
                            hareketView.setFth_tip("ENT");
                            hareketView.setFth_tutari(0);
                            hareketView.setFth_tutari2(0);
                            hareketView.setFth_tutari3(0);
                            hareketView.setAlis_fiyat(stokModel.getStok_alis());
                            hareketView.setMaliyet_fiyat(stokModel.getStok_maliyet());
                            hareketView.setStok_bakiye(stokModel.getStok_bakiye());

                            _faturaHareketView.add(0, hareketView);

                            hareketView.hesaplama();
                            adaptor.notifyDataSetChanged();
                            hesapla();
                            hideKeyboard(activity);
                            dialog.dismiss();

                        }
                    }
                });

                btnTumunuSec.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        for (STOK_KARTLARI ss :
                                _stokList) {

                            if (ss.isSelect()) {
                                ss.setSelect(false);
                            } else {
                                ss.setSelect(true);
                            }
                            adaptor2.notifyDataSetChanged();
                        }
                    }
                });

                txtaramas.requestFocus();

                dialog.show();
            }
        });

        btnFiyatlaSat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final EditText input = new EditText(activity);
                input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                //input.setText(txtMiktar.getText().toString());
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(activity);
                alertDialog.setTitle("FİYATLA SAT");
                alertDialog.setPositiveButton("Tamam",
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface arg0, int arg1) {
                                if (HelpersRepository.isEmptyString(input.getText().toString())) {
                                    Toast.makeText(activity, "Fiyat giriniz....", Toast.LENGTH_SHORT).show();
                                    return;
                                }
                                txtBarkod.setText(txtBarkod.getText().toString() + input.getText().toString());
                                SendDataFiyat();

                            }
                        });

                alertDialog.setNegativeButton("Vazgeç",
                        new DialogInterface.OnClickListener() {

                            @Override
                            public void onClick(DialogInterface arg0, int arg1) {


                            }
                        });

                input.setHint("Fiyat giriniz...");
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.MATCH_PARENT);
                input.setLayoutParams(lp);
                alertDialog.setView(input);
                alertDialog.show();
                input.setText("");

                input.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View v, boolean hasFocus) {
                        input.post(new Runnable() {
                            @Override
                            public void run() {
                                InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                                inputMethodManager.showSoftInput(input, InputMethodManager.SHOW_IMPLICIT);
                            }
                        });
                    }
                });
                input.requestFocus();

            }
        });

        txtBarkod.setImeOptions(EditorInfo.IME_ACTION_SEND);
        txtBarkod.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtBarkod.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            SendData();
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });

        btnIptal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (btnIptal.getText().equals("Okutunuz")) {
                    btnIptal.setText("İptal");
                    txtBarkod.setText("");
                } else {
                    btnIptal.setText("Okutunuz");
                    txtBarkod.setText("-1*");
                    txtBarkod.setSelection(txtBarkod.length());
                }


            }
        });

        txtBarkod.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_DONE ||
                        (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER &&
                                event.getAction() == KeyEvent.ACTION_DOWN)) {
                    SendData();
                    return true; // Consume the event
                }
                return false; // Continue handling the event
            }
        });

        btnFisIptal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("Fişi iptal etmek istedinize emin misiniz?")
                        .setConfirmText("Evet")
                        .setCancelText("Vazgeç")
                        .showCancelButton(true)
                        .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {
                                sweetAlertDialog.cancel();

                            }
                        })
                        .setConfirmButton("Tamam", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {

                                sweetAlertDialog.cancel();
                                _faturaHareketView.clear();
                                txtToplamTutar.setText("0,00");
                                adaptor.notifyDataSetChanged();
                            }
                        }).show();
            }
        });

        txtBarkod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                txtBarkod.selectAll();
                txtBarkod.requestFocus();
                View decorView = activity.getWindow().getDecorView();
                int uiOptions = View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN;
                decorView.setSystemUiVisibility(uiOptions);
                hideKeyboard(activity);
            }
        });

        btnCarpi2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtBarkod.setText("2*");
                txtBarkod.requestFocus();
                txtBarkod.setSelection(txtBarkod.length());
            }
        });

        btnCarpi3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtBarkod.setText("3*");
                txtBarkod.requestFocus();
                txtBarkod.setSelection(txtBarkod.length());
            }
        });

        btnCarpi4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtBarkod.setText("4*");
                txtBarkod.requestFocus();
                txtBarkod.setSelection(txtBarkod.length());
            }
        });

        btnCarpi5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtBarkod.setText("5*");
                txtBarkod.requestFocus();
                txtBarkod.setSelection(txtBarkod.length());
            }
        });

        btnFiyat2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                for (FaturaHareketView ff :
                        _faturaHareketView) {
                    if (ff.getFth_fiyati2() != 0) {
                        ff.setFth_fiyati(ff.getFth_fiyati2());
                        ff.hesaplamaDahil();
                        String toplam_tutar = String.format("%.2f", ff.getToplam(_faturaHareketView));
                        txtToplamTutar.setText(toplam_tutar);
                    }


                }

                adaptor.notifyDataSetChanged();
            }
        });

        btnFiyat3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                for (FaturaHareketView ff :
                        _faturaHareketView) {
                    if (ff.getFth_fiyati3() != 0) {
                        ff.setFth_fiyati(ff.getFth_fiyati3());
                        ff.hesaplamaDahil();
                        String toplam_tutar = String.format("%.2f", ff.getToplam(_faturaHareketView));
                        txtToplamTutar.setText(toplam_tutar);
                    }


                }

                adaptor.notifyDataSetChanged();
            }
        });

        btnFiyat1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                for (FaturaHareketView ff :
                        _faturaHareketView) {
                    if (ff.getFth_fiyati() != 0) {
                        ff.setFth_fiyati(ff.getFth_fiyati1());
                        ff.hesaplamaDahil();
                        String toplam_tutar = String.format("%.2f", ff.getToplam(_faturaHareketView));
                        txtToplamTutar.setText(toplam_tutar);
                    }
                }

                adaptor.notifyDataSetChanged();
            }
        });

        exampleRecyclerView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                FaturaHareketView urunPlu = _faturaHareketView.get(i);
                loadDialog(urunPlu);

            }
        });

        btnPLular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_pcpos_plu_list);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                ListView listView = (ListView) dialog.findViewById(R.id.list_view);
                GridView gridView = (GridView) dialog.findViewById(R.id.gridview);

                PluRepository pluRepository = new PluRepository();
                List<PCTUS_REYON> reyons = null;
                AYARLAR ayar = HelpersRepository.getAyarlar();
                if (!ayar.isFatOffline()) {
                    reyons = pluRepository.getPluReyonList();
                } else {
                    reyons = db.getPluReyonList(getContext());
                }

                PcTusReyonListesiAdapter adaptor = new PcTusReyonListesiAdapter(activity, reyons, getContext());
                listView.setAdapter(adaptor);

                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });

                List<PCTUS_REYON> finalReyons = reyons;
                listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        PCTUS_REYON urunPlu = finalReyons.get(i);
                        //Toast.makeText(getActivity(), urunPlu.getPctusr_reyon_Adi(), Toast.LENGTH_SHORT).show();
                        List<PCTUS_URUN> _urunList = null;
                        if (!ayar.isFatOffline()) {
                            _urunList = pluRepository.getPluUrunList(urunPlu.getPctusr_recno());
                        } else {
                            _urunList = db.getPluUrunList(getContext(), urunPlu.getPctusr_recno());
                        }
                        PcPOSPluListAdapter customAdapter = new PcPOSPluListAdapter(getActivity(), R.layout.custom_pcpos_plu, _urunList);
                        gridView.setAdapter(customAdapter);

                        List<PCTUS_URUN> final_urunList = _urunList;
                        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                            @Override
                            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                                PCTUS_URUN urunPlu = final_urunList.get(i);
                                FragmentPcPos.txtBarkod.setText(FragmentPcPos.txtBarkod.getText() + urunPlu.getPctus_barkod().trim());
                                FragmentPcPos.SendData();

                                ActivityPcPOS.setFragment(MyPagerAdapterPCPOS.pcpos);
                                dialog.dismiss();
                            }
                        });
                    }
                });


                dialog.show();
            }
        });

        btnVeresiye.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("UnsafeIntentLaunch")
            @Override
            public void onClick(View view) {
                SiparisUrunFragment._faturaModel = null;
                Intent intent = activity.getIntent();
                activity.finish();
                activity.startActivity(intent);
             /*   if (cariHesap == null) {
                    Toast.makeText(getActivity(), "Cari seçiniz...", Toast.LENGTH_SHORT).show();
                    return;
                }
                Kaydet("VERESİYE", _faturaHareketView);*/
                _faturaHareketView.clear();
                cariHesap = null;
            }
        });

        return myView;
    }

    public static void SendData() {
        if (HelpersRepository.isEmptyString(txtBarkod.getText().toString()))
            return;

        double miktar = 1;

        String[] miktars = txtBarkod.getText().toString().split("\\*");
        if (miktars.length == 2) {
            txtBarkod.setText(miktars[1]);
            miktar = Integer.valueOf(miktars[0]);
        }

        if (txtBarkod.getText().toString().startsWith("27")) {
            String barkodNumber = txtBarkod.getText().toString();
            String birimBarkod = barkodNumber.substring(0, 7);
            txtBarkod.setText(birimBarkod);
            String miktarValue = barkodNumber.substring(7, 12);
            miktar = Double.valueOf(miktarValue) / 1000;
        }


        List<STOK_KARTLARI> _stokKart = db.getStokListesiBarkod(activity, txtBarkod.getText().toString());
        if (_stokKart == null) {
            new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                    .setTitleText("Arama!")
                    .setContentText(txtBarkod.getText().toString() + " " + "Barkod Bulunamadı!")
                    .setConfirmText("Tamam")
                    .showCancelButton(false)
                    .setConfirmButton("Tamam", new SweetAlertDialog.OnSweetClickListener() {
                        @Override
                        public void onClick(SweetAlertDialog sweetAlertDialog) {

                            sweetAlertDialog.cancel();
                            txtBarkod.requestFocus();
                            txtBarkod.setText("");

                        }
                    }).show();

        }

        if (_stokKart.size() == 0) {

            HelpersRepository.beeep(activity);

            Api2Result resultApi = stokRepo.getSonBarkod();
            if (resultApi != null) {
                if (resultApi.getStatus().equals("success")) {
                    new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText("Arama!")
                            .setContentText(txtBarkod.getText().toString() + " " + "Barkod Bulunamadı!\nYeni kayıt açmak ister misiniz?")
                            .setConfirmText("Evet")
                            .setCancelText("Vazgeç")
                            .showCancelButton(true)
                            .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sweetAlertDialog) {
                                    sweetAlertDialog.cancel();
                                    txtBarkod.requestFocus();
                                    txtBarkod.setText("");
                                }
                            })
                            .setConfirmButton("Tamam", new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sweetAlertDialog) {

                                    sweetAlertDialog.cancel();
                                    Intent intent = new Intent(activity, ActivityStok.class);
                                    intent.putExtra("barkod", txtBarkod.getText().toString());
                                    FragmentStok.ARG_PARAM3 = "PLU";
                                    activity.startActivity(intent);
                                    txtBarkod.requestFocus();
                                    txtBarkod.setText("");





                                    /*db.DeleteStokKartlariTable(activity);
                                    db.CreateStokKartlariTable(activity);
                                    Api2Result stokQuery = stokRepo.getQuery();
                                    db.insert(activity, stokQuery.getMessage());*/

                                }
                            }).show();
                }
            } else {
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Arama!")
                        .setContentText(txtBarkod.getText().toString() + " " + "Barkod Bulunamadı!")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Tamam", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {

                                sweetAlertDialog.cancel();
                                txtBarkod.requestFocus();
                                txtBarkod.setText("");

                            }
                        }).show();

            }


        }

        double toplamMiktar = 0.0;
        if (miktar == -1) {
            for (FaturaHareketView ff :
                    _faturaHareketView) {
                for (STOK_KARTLARI ss :
                        _stokKart) {
                    if (ff.getFth_stok_recno() == ss.getStok_recno())
                        toplamMiktar += ff.getFth_miktar();
                }

            }

            if (toplamMiktar <= 0) {
                Toast.makeText(activity, "Ürün Satış Miktarı Yetersiz", Toast.LENGTH_SHORT).show();
                txtBarkod.setText("");
                txtBarkod.requestFocus();
                return;
            }
        }


        for (STOK_KARTLARI ss :
                _stokKart) {
            FaturaHareketView hareketView = new FaturaHareketView();
            hareketView.setFth_aciklamasi("");
            hareketView.setFth_barkod1(ss.getStok_barkod1());
            hareketView.setFth_belgeno("");
            hareketView.setFth_birimi(ss.getStok_birim1());
            hareketView.setFth_cari_kod("PCPOS");
            hareketView.setFth_cari_recno(1);
            hareketView.setFth_degisim_tarihi("");
            hareketView.setFth_cari_unvan1("PCPOS");
            hareketView.setFth_depokodu("001");
            hareketView.setFth_fiyati(ss.getStok_fiyati1());
            hareketView.setFth_fiyati1(ss.getStok_fiyati1());
            hareketView.setFth_fiyati2(ss.getStok_fiyati2());
            hareketView.setFth_fiyati3(ss.getStok_fiyati3());
            hareketView.setFth_isk_tip("");
            hareketView.setFth_iskonto1(0);
            hareketView.setFth_iskonto2(0);
            hareketView.setFth_iskonto3(0);
            hareketView.setFth_iskonto4(0);
            hareketView.setFth_iskonto5(0);
            hareketView.setFth_iskonto_tutari(0);
            hareketView.setFth_kdv(ss.getStok_satis_kdv());
            hareketView.setFth_kdv_dahilmi("");
            hareketView.setFth_kdv_satis(ss.getStok_satis_kdv());
            hareketView.setFth_kdv_tutari(0);
            hareketView.setFth_maliyet(0);
            hareketView.setFth_miktar(miktar);
            hareketView.setFth_sirano(0);
            hareketView.setFth_rectarih("");
            hareketView.setFth_stok_recno(ss.getStok_recno());
            hareketView.setFth_stokcinsi(ss.getStok_cinsi1());
            hareketView.setFth_stokcinsi2(ss.getStok_cinsi2());
            hareketView.setFth_stokkodu(ss.getStok_kod());
            hareketView.setFth_tip(SiparisCariFragment.tip);
            hareketView.setFth_tutari(0);
            hareketView.setFth_tutari2(0);
            hareketView.setFth_tutari3(0);
            hareketView.setAlis_fiyat(ss.getStok_alis());
            hareketView.setMaliyet_fiyat(ss.getStok_maliyet());
            hareketView.setStok_bakiye(ss.getStok_bakiye());

            _faturaHareketView.add(0, hareketView);

            hareketView.hesaplamaDahil();
            String toplam_tutar = String.format("%.2f", hareketView.getToplam(_faturaHareketView));


            txtToplamTutar.setText(toplam_tutar);
            adaptor.notifyDataSetChanged();
            txtBarkod.setText("");
            txtBarkod.performClick();
            hideKeyboard(activity);
            btnIptal.setText("İptal");

        }
    }

    public static void SendDataV2() {
        if (HelpersRepository.isEmptyString(txtBarkod.getText().toString()))
            return;

        double miktar = 1;

        String[] miktars = txtBarkod.getText().toString().split("\\*");
        if (miktars.length == 2) {
            txtBarkod.setText(miktars[1]);
            miktar = Integer.valueOf(miktars[0]);
        }

        if (txtBarkod.getText().toString().startsWith("27")) {
            String barkodNumber = txtBarkod.getText().toString();
            String birimBarkod = barkodNumber.substring(0, 7);
            txtBarkod.setText(birimBarkod);
            String miktarValue = barkodNumber.substring(7, 12);
            miktar = Double.valueOf(miktarValue) / 1000;
        }


        List<STOK_KARTLARI> _stokKart = db.getStokListesiBarkod(activity, txtBarkod.getText().toString());
        if (_stokKart == null) {
            HelpersRepository.beeep(activity);
            new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                    .setTitleText("Arama!")
                    .setContentText(txtBarkod.getText().toString() + " " + "Barkod Bulunamadı!")
                    .setConfirmText("Tamam")
                    .showCancelButton(false)
                    .setConfirmButton("Tamam", new SweetAlertDialog.OnSweetClickListener() {
                        @Override
                        public void onClick(SweetAlertDialog sweetAlertDialog) {

                            sweetAlertDialog.cancel();
                            txtBarkod.requestFocus();
                            txtBarkod.setText("");

                        }
                    }).show();
            return;
        }

        if (_stokKart.size() == 0) {

            HelpersRepository.beeep(activity);

            Api2Result resultApi = stokRepo.getSonBarkod();
            if (resultApi != null) {
                if (resultApi.getStatus().equals("success")) {
                    new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText("Arama!")
                            .setContentText(txtBarkod.getText().toString() + " " + "Barkod Bulunamadı!\nYeni kayıt açmak ister misiniz?")
                            .setConfirmText("Evet")
                            .setCancelText("Vazgeç")
                            .showCancelButton(true)
                            .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sweetAlertDialog) {
                                    sweetAlertDialog.cancel();
                                    txtBarkod.requestFocus();
                                    txtBarkod.setText("");
                                }
                            })
                            .setConfirmButton("Tamam", new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sweetAlertDialog) {

                                    sweetAlertDialog.cancel();
                                    Intent intent = new Intent(activity, ActivityStok.class);
                                    intent.putExtra("barkod", txtBarkod.getText().toString());
                                    FragmentStok.ARG_PARAM3 = "PLU";
                                    activity.startActivity(intent);
                                    txtBarkod.requestFocus();
                                    txtBarkod.setText("");





                                    /*db.DeleteStokKartlariTable(activity);
                                    db.CreateStokKartlariTable(activity);
                                    Api2Result stokQuery = stokRepo.getQuery();
                                    db.insert(activity, stokQuery.getMessage());*/

                                }
                            }).show();
                    return;
                }
            } else {
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Arama!")
                        .setContentText(txtBarkod.getText().toString() + " " + "Barkod Bulunamadı!")
                        .setConfirmText("Tamam")
                        .showCancelButton(false)
                        .setConfirmButton("Tamam", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {

                                sweetAlertDialog.cancel();
                                txtBarkod.requestFocus();
                                txtBarkod.setText("");

                            }
                        }).show();
                return;
            }


        }

        double toplamMiktar = 0.0;
        if (miktar == -1) {
            for (FaturaHareketView ff :
                    _faturaHareketView) {
                for (STOK_KARTLARI ss :
                        _stokKart) {
                    if (ff.getFth_stok_recno() == ss.getStok_recno())
                        toplamMiktar += ff.getFth_miktar();
                }

            }

            if (toplamMiktar <= 0) {
                Toast.makeText(activity, "Ürün Satış Miktarı Yetersiz", Toast.LENGTH_SHORT).show();
                txtBarkod.setText("");
                txtBarkod.requestFocus();
                return;
            }
        }


        for (STOK_KARTLARI ss :
                _stokKart) {
            FaturaHareketView hareketView = new FaturaHareketView();
            hareketView.setFth_aciklamasi("");
            hareketView.setFth_barkod1(ss.getStok_barkod1());
            hareketView.setFth_belgeno("");
            hareketView.setFth_birimi(ss.getStok_birim1());
            hareketView.setFth_cari_kod("PCPOS");
            hareketView.setFth_cari_recno(1);
            hareketView.setFth_degisim_tarihi("");
            hareketView.setFth_cari_unvan1("PCPOS");
            hareketView.setFth_depokodu("001");
            hareketView.setFth_fiyati(ss.getStok_fiyati1());
            hareketView.setFth_fiyati1(ss.getStok_fiyati1());
            hareketView.setFth_fiyati2(ss.getStok_fiyati2());
            hareketView.setFth_fiyati3(ss.getStok_fiyati3());
            hareketView.setFth_isk_tip("");
            hareketView.setFth_iskonto1(0);
            hareketView.setFth_iskonto2(0);
            hareketView.setFth_iskonto3(0);
            hareketView.setFth_iskonto4(0);
            hareketView.setFth_iskonto5(0);
            hareketView.setFth_iskonto_tutari(0);
            hareketView.setFth_kdv(ss.getStok_satis_kdv());
            hareketView.setFth_kdv_dahilmi("");
            hareketView.setFth_kdv_satis(ss.getStok_satis_kdv());
            hareketView.setFth_kdv_tutari(0);
            hareketView.setFth_maliyet(0);
            hareketView.setFth_miktar(miktar);
            hareketView.setFth_sirano(0);
            hareketView.setFth_rectarih("");
            hareketView.setFth_stok_recno(ss.getStok_recno());
            hareketView.setFth_stokcinsi(ss.getStok_cinsi1());
            hareketView.setFth_stokcinsi2(ss.getStok_cinsi2());
            hareketView.setFth_stokkodu(ss.getStok_kod());
            hareketView.setFth_tip(SiparisCariFragment.tip);
            hareketView.setFth_tutari(0);
            hareketView.setFth_tutari2(0);
            hareketView.setFth_tutari3(0);
            hareketView.setAlis_fiyat(ss.getStok_alis());
            hareketView.setMaliyet_fiyat(ss.getStok_maliyet());
            hareketView.setStok_bakiye(ss.getStok_bakiye());

            _faturaHareketView.add(0, hareketView);

            hareketView.hesaplamaDahil();
            String toplam_tutar = String.format("%.2f", hareketView.getToplam(_faturaHareketView));


            txtToplamTutar.setText(toplam_tutar);
            adaptor.notifyDataSetChanged();
            txtBarkod.setText("");
            txtBarkod.performClick();
            hideKeyboard(activity);
            btnIptal.setText("İptal");

        }

        btnBarkod.performClick();
    }

    public static void SendDataFiyat() {
        if (HelpersRepository.isEmptyString(txtBarkod.getText().toString()))
            return;

        double miktar = 1;

        String[] miktars = txtBarkod.getText().toString().split("\\*");
        if (miktars.length == 2) {
            txtBarkod.setText(miktars[1]);
            miktar = Integer.valueOf(miktars[0]);
        }

        FaturaHareketView hareketView = new FaturaHareketView();
        hareketView.setFth_aciklamasi("");
        hareketView.setFth_barkod1("");
        hareketView.setFth_belgeno("");
        hareketView.setFth_birimi("ADET");
        hareketView.setFth_cari_kod("PCPOS");
        hareketView.setFth_cari_recno(1);
        hareketView.setFth_degisim_tarihi("");
        hareketView.setFth_cari_unvan1("PCPOS");
        hareketView.setFth_depokodu("001");
        hareketView.setFth_fiyati(Double.valueOf(txtBarkod.getText().toString()));
        hareketView.setFth_fiyati2(0);
        hareketView.setFth_fiyati3(0);
        hareketView.setFth_isk_tip("");
        hareketView.setFth_iskonto1(0);
        hareketView.setFth_iskonto2(0);
        hareketView.setFth_iskonto3(0);
        hareketView.setFth_iskonto4(0);
        hareketView.setFth_iskonto5(0);
        hareketView.setFth_iskonto_tutari(0);
        hareketView.setFth_kdv(0);
        hareketView.setFth_kdv_dahilmi("");
        hareketView.setFth_kdv_satis(0);
        hareketView.setFth_kdv_tutari(0);
        hareketView.setFth_maliyet(0);
        hareketView.setFth_miktar(miktar);
        hareketView.setFth_sirano(0);
        hareketView.setFth_rectarih("");
        hareketView.setFth_stok_recno(0);
        hareketView.setFth_stokcinsi("BARKODSUZ ÜRÜNLER");
        hareketView.setFth_stokcinsi2("");
        hareketView.setFth_stokkodu("M1");
        hareketView.setFth_tip(SiparisCariFragment.tip);
        hareketView.setFth_tutari(0);
        hareketView.setFth_tutari2(0);
        hareketView.setFth_tutari3(0);
        hareketView.setAlis_fiyat(0);
        hareketView.setMaliyet_fiyat(0);
        hareketView.setStok_bakiye(0);

        _faturaHareketView.add(0, hareketView);

        hareketView.hesaplamaDahil();
        String toplam_tutar = String.format("%.2f", hareketView.getToplam(_faturaHareketView));


        txtToplamTutar.setText(toplam_tutar);
        adaptor.notifyDataSetChanged();
        txtBarkod.setText("");
        txtBarkod.performClick();
        hideKeyboard(activity);
        btnIptal.setText("İptal");
    }

    public static void hideKeyboard(Activity activity) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Activity.INPUT_METHOD_SERVICE);
        //Find the currently focused view, so we can grab the correct window token from it.
        View view = activity.getCurrentFocus();
        //If no view currently has focus, create a new one, just so we can grab a window token from it
        if (view == null) {
            view = new View(activity);
        }
        imm.hideSoftInputFromWindow(txtBarkod.getWindowToken(), 0);
    }

    private void loadDialog(FaturaHareketView urunPlu) {

        AlertDialog.Builder builderSingle = new AlertDialog.Builder(activity);
        builderSingle.setTitle("Seçiniz");

        final ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(activity, android.R.layout.select_dialog_item);
        arrayAdapter.add("Satır Sil");
        arrayAdapter.add("Fiyat Değiştir");
        arrayAdapter.add("Miktar Gir");
        arrayAdapter.add("İskonto");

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
                dialog.dismiss();

                if (strName.equals("Satır Sil")) {

                    _faturaHareketView.remove(urunPlu);
                    for (FaturaHareketView ff :
                            _faturaHareketView) {
                        ff.hesaplamaDahil();
                        String toplam_tutar = String.format("%.2f", ff.getToplam(_faturaHareketView));
                        txtToplamTutar.setText(toplam_tutar);
                    }
                    adaptor.notifyDataSetChanged();

                } else if (strName.equals("Fiyat Değiştir")) {

                    final EditText input = new EditText(activity);
                    input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                    //input.setText(txtMiktar.getText().toString());
                    AlertDialog.Builder alertDialog = new AlertDialog.Builder(activity);
                    alertDialog.setTitle(urunPlu.getFth_stokcinsi() + " - " + String.valueOf(urunPlu.getFth_tutari()));
                    alertDialog.setPositiveButton("Tamam",
                            new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface arg0, int arg1) {
                                    if (HelpersRepository.isEmptyString(input.getText().toString())) {
                                        Toast.makeText(activity, "Fiyat giriniz....", Toast.LENGTH_SHORT).show();
                                        return;
                                    }
                                    urunPlu.setFth_fiyati(Double.parseDouble(input.getText().toString()));
                                    hesapla();
                                }
                            });

                    alertDialog.setNegativeButton("Vazgeç",
                            new DialogInterface.OnClickListener() {

                                @Override
                                public void onClick(DialogInterface arg0, int arg1) {


                                }
                            });

                    input.setHint("Fiyat giriniz...");
                    LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.MATCH_PARENT);
                    input.setLayoutParams(lp);
                    alertDialog.setView(input);
                    alertDialog.show();
                    input.setText("");
                    input.requestFocus();
                    input.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View v, boolean hasFocus) {
                            input.post(new Runnable() {
                                @Override
                                public void run() {
                                    InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                                    inputMethodManager.showSoftInput(input, InputMethodManager.SHOW_IMPLICIT);
                                }
                            });
                        }
                    });
                    input.requestFocus();
                    activity.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);

                } else if (strName.equals("Miktar Gir")) {

                    final EditText input = new EditText(activity);
                    input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                    //input.setText(txtMiktar.getText().toString());
                    AlertDialog.Builder alertDialog = new AlertDialog.Builder(activity);
                    alertDialog.setTitle(urunPlu.getFth_stokcinsi() + " - " + String.valueOf(urunPlu.getFth_tutari()));
                    alertDialog.setPositiveButton("Tamam",
                            new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface arg0, int arg1) {
                                    if (HelpersRepository.isEmptyString(input.getText().toString())) {
                                        Toast.makeText(activity, "Miktar giriniz....", Toast.LENGTH_SHORT).show();
                                        return;
                                    }
                                    urunPlu.setFth_miktar(Double.parseDouble(input.getText().toString()));
                                    hesapla();
                                }
                            });

                    alertDialog.setNegativeButton("Vazgeç",
                            new DialogInterface.OnClickListener() {

                                @Override
                                public void onClick(DialogInterface arg0, int arg1) {


                                }
                            });

                    input.setHint("Miktar giriniz...");
                    LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.MATCH_PARENT);
                    input.setLayoutParams(lp);
                    alertDialog.setView(input);
                    alertDialog.show();
                    input.setText("");

                    input.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View v, boolean hasFocus) {
                            input.post(new Runnable() {
                                @Override
                                public void run() {
                                    InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                                    inputMethodManager.showSoftInput(input, InputMethodManager.SHOW_IMPLICIT);
                                }
                            });
                        }
                    });
                    input.requestFocus();

                } else if (strName.equals("İskonto")) {

                    final EditText input = new EditText(activity);
                    input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                    //input.setText(txtMiktar.getText().toString());
                    AlertDialog.Builder alertDialog = new AlertDialog.Builder(activity);
                    alertDialog.setTitle(urunPlu.getFth_stokcinsi() + " - " + String.valueOf(urunPlu.getFth_tutari()));
                    alertDialog.setPositiveButton("Tamam",
                            new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface arg0, int arg1) {
                                    if (HelpersRepository.isEmptyString(input.getText().toString())) {
                                        Toast.makeText(activity, "Miktar giriniz....", Toast.LENGTH_SHORT).show();
                                        return;
                                    }
                                    urunPlu.setFth_iskonto1(Double.parseDouble(input.getText().toString()));
                                    hesapla();
                                }
                            });

                    alertDialog.setNegativeButton("Vazgeç",
                            new DialogInterface.OnClickListener() {

                                @Override
                                public void onClick(DialogInterface arg0, int arg1) {


                                }
                            });

                    input.setHint("Miktar giriniz...");
                    LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.MATCH_PARENT);
                    input.setLayoutParams(lp);
                    alertDialog.setView(input);
                    alertDialog.show();
                    input.setText("");

                    input.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View v, boolean hasFocus) {
                            input.post(new Runnable() {
                                @Override
                                public void run() {
                                    InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                                    inputMethodManager.showSoftInput(input, InputMethodManager.SHOW_IMPLICIT);
                                }
                            });
                        }
                    });
                    input.requestFocus();
               /*     InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                    inputMethodManager.showSoftInput(input, InputMethodManager.SHOW_IMPLICIT);
                    input.performClick();*/


                }
            }
        });
        builderSingle.show();
    }

    private static void loadData() {
       /* ProgressDialog loading = Loading();
        loading.show();*/
        AsyncTask<Void, Void, Void> task = new AsyncTask<Void, Void, Void>() {
            @Override
            protected Void doInBackground(Void... voids) {

                Api2Result resultapi = stokRepo.getSonBarkod();
                if (resultapi != null) {
                    if (resultapi.getStatus().equals("success")) {
                        db.DeleteStokKartlariTable(activity);
                        db.CreateStokKartlariTable(activity);
                        Api2Result stokQuery = stokRepo.getQuery();
                        db.insert(activity, stokQuery.getMessage());
                    }
                }
                return null;
            }

            @Override
            protected void onPostExecute(Void unused) {
                //loading.hide();
                Toast.makeText(activity, "Tamamlandı", Toast.LENGTH_SHORT).show();
                super.onPostExecute(unused);
            }
        };

        task.execute((Void[]) null);
    }

    private static ProgressDialog Loading() {
        ProgressDialog progress = new ProgressDialog(activity);
        progress.setTitle("Yükleniyor");
        progress.setMessage("Lütfen bekleyiniz...");
        progress.setCancelable(false); // disable dismiss by tapping outside of the dialog
        return progress;
    }

    private static void hesapla() {

        for (FaturaHareketView ff :
                _faturaHareketView) {

            ff.hesaplamaDahil();
            String toplam_tutar = String.format("%.2f", ff.getToplam(_faturaHareketView));
            txtToplamTutar.setText(toplam_tutar);
        }

        adaptor.notifyDataSetChanged();
    }

    private static void Kaydet(String odemeTipi, List<FaturaHareketView> hareket) {


        Calendar myCalendarBelge = Calendar.getInstance();
        String myFormatBelge = "HHmmss";
        SimpleDateFormat sdfBelge = new SimpleDateFormat(myFormatBelge, Locale.getDefault());

        String myFormat2 = "yyyy-MM-dd";
        SimpleDateFormat sdf2 = new SimpleDateFormat(myFormat2, Locale.US);

        String myFormat3 = "HH:mm:ss";
        SimpleDateFormat sdf3 = new SimpleDateFormat(myFormat3, Locale.getDefault());

        String tarih = String.valueOf(sdf2.format(myCalendarBelge.getTime()) + "T" + sdf3.format(myCalendarBelge.getTime()));

        SiparisUrunFragment._faturaModel = new Fatura();
        for (FaturaHareketView ff :
                _faturaHareketView) {

            ff.setOdeme_tipi(odemeTipi);
            ff.setFth_tip("ENT");
            ff.setFth_belgeno("M" + sdfBelge.format(myCalendarBelge.getTime()));
            ff.setFth_depokodu("001");
            ff.setFth_tarih(tarih);
            ff.setFth_rectarih(tarih);
            ff.setFth_degisim_tarihi(tarih);

            if (odemeTipi == "VERESİYE") {
                ff.setFth_cari_recno(cariHesap.getCari_recno());
                ff.setFth_cari_kod(cariHesap.getCari_kod());
                ff.setFth_cari_unvan1(cariHesap.getCari_unvan1());

            } else {
                ff.setFth_cari_recno(1);
                ff.setFth_cari_kod("PCPOS");
                ff.setFth_cari_unvan1("PCPOS");
            }
        }

        int siraNo = 1;
        for (FaturaHareketView ff :
                _faturaHareketView) {

            ff.setFth_sirano(siraNo);
            ff.setFth_ozelkod("PCPOS");
            siraNo++;
        }

        if (odemeTipi == "VERESİYE") {
            SiparisUrunFragment._faturaModel.setFat_cari_kod(cariHesap.getCari_kod());
            SiparisUrunFragment._faturaModel.setFat_cari_unvan1(cariHesap.getCari_unvan1());
            SiparisUrunFragment._faturaModel.setFat_cari_unvan2("");
            SiparisUrunFragment._faturaModel.setFat_cari_recno(cariHesap.getCari_recno());
            SiparisUrunFragment._faturaModel.setFat_tip("PSA");
            SiparisUrunFragment._faturaModel.setFat_turu("PERAKENDE SATIŞ FATURASI");
        } else {
            SiparisUrunFragment._faturaModel.setFat_cari_kod("PCPOS");
            SiparisUrunFragment._faturaModel.setFat_cari_unvan1("PCPOS");
            SiparisUrunFragment._faturaModel.setFat_cari_unvan2("");
            SiparisUrunFragment._faturaModel.setFat_cari_recno(1);
            SiparisUrunFragment._faturaModel.setFat_tip("ENT");
            SiparisUrunFragment._faturaModel.setFat_turu("SATIŞ FİŞİ");
        }

        SiparisUrunFragment._faturaModel.setFat_recno(0);


        SiparisUrunFragment._faturaModel.setFat_tarih(tarih);
        SiparisUrunFragment._faturaModel.setFat_rectarih(tarih);
        SiparisUrunFragment._faturaModel.setFat_degisim_tarihi(tarih);
        SiparisUrunFragment._faturaModel.setFat_belge_tarihi(tarih);
        SiparisUrunFragment._faturaModel.setFat_vadesi(tarih);
        SiparisUrunFragment._faturaModel.setFat_vade_gun(Byte.valueOf("1"));
        SiparisUrunFragment._faturaModel.setFat_kdv_dahilmi("Dahil");
        SiparisUrunFragment._faturaModel.setFat_aciklama("");
        SiparisUrunFragment._faturaModel.setFat_belgeno("M" + sdfBelge.format(myCalendarBelge.getTime()));

        Kullanicilar _plasiyer = HelpersRepository.isLogin();
        if (_plasiyer != null) {
            SiparisUrunFragment._faturaModel.setFat_depokodu(_plasiyer.getDepoKodu());
        } else {
            SiparisUrunFragment._faturaModel.setFat_depokodu("001");
        }

        double toplam = 0.0;
        for (FaturaHareketView ff :
                _faturaHareketView) {
            toplam += ff.getFth_tutari2();
        }


        if (odemeTipi.equals("Nakit")) {
            SiparisUrunFragment._faturaModel.setFat_nakit(toplam);
            SiparisUrunFragment._faturaModel.setFat_kapali(true);
        } else if (odemeTipi.equals("Kredi")) {
            SiparisUrunFragment._faturaModel.setFat_kredi(toplam);
            SiparisUrunFragment._faturaModel.setFat_kapali(true);
        } else {
            SiparisUrunFragment._faturaModel.setFat_kredi(0);
            SiparisUrunFragment._faturaModel.setFat_kapali(false);
        }


        SiparisUrunFragment._faturaModel.setFat_genel_toplam(toplam);
        SiparisUrunFragment._faturaModel.setFat_genel_yekun(toplam);
        SiparisUrunFragment._faturaModel.setFat_ara_toplam(toplam);
        FaturaView faturaView = new FaturaView();
        faturaView.setFatura(SiparisUrunFragment._faturaModel);
        faturaView.setFaturaHareket(_faturaHareketView);

        AYARLAR ayar = HelpersRepository.getAyarlar();
        if (!ayar.isFatOffline()) {
            Api2Result result = fatRepo.postFatura(faturaView);
            if (result == null) {
                Toast.makeText(activity, result.getMessage(), Toast.LENGTH_SHORT).show();
                return;
            }
            faturaView.getFatura().setFat_recno(result.getResultId());
            SiparisCariFragment.fat_recno = String.valueOf(result.getResultId());
            FisRepository fisRepo = new FisRepository();
            EtiketResult value = fisRepo.fisYazdir(String.valueOf(SiparisCariFragment.fat_recno));
            if (value != null) {
                Toast.makeText(activity, value.getMessage(), Toast.LENGTH_SHORT).show();
            }
        } else {
            db.FaturaInsert(activity, hareket);
        }
        SiparisUrunFragment._faturaModel = null;
        Intent intent = activity.getIntent();
        activity.finish();
        activity.startActivity(intent);
    }

    public static void sendDataBarkod(String resultData) {
        txtBarkod.setText(resultData);
        SendDataV2();

    }

    public void Yazdir(List<FaturaHareketView> _faturaHareketView) {


        if (ContextCompat.checkSelfPermission(getActivity(), Manifest.permission.BLUETOOTH) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.BLUETOOTH}, 1);
        } else {
          /*  EscPosPrinter printer = null;
            try {

                printer = new EscPosPrinter(BluetoothPrintersConnections.selectFirstPaired(), 203, 30f, 1, new EscPosCharsetEncoding("utf-8", 48));
                printer.printFormattedTextAndCut(
                        //"[C]<img>" + PrinterTextParserImg.bitmapToHexadecimalString(printer, getApplicationContext().getResources().getDrawableForDensity(R.drawable.printer2, DisplayMetrics.DENSITY_LOW)) + "</img>\n" +
                        "[C]----------------------------------------------" +
                                "[C]<b><font size='wide'></font></b>[C]" +
                                "[L]\n" +
                                "[C]--------------------------------------------"
                );


                printer.disconnectPrinter();
            } catch (EscPosConnectionException e) {
                e.printStackTrace();
                new AlertDialog.Builder(getActivity())
                        .setTitle("Broken connection")
                        .setMessage(e.getMessage())
                        .show();
            } catch (EscPosParserException e) {
                e.printStackTrace();
                new AlertDialog.Builder(getActivity())
                        .setTitle("Invalid formatted text")
                        .setMessage(e.getMessage())
                        .show();
            } catch (EscPosEncodingException e) {
                e.printStackTrace();
                new AlertDialog.Builder(getActivity())
                        .setTitle("Bad selected encoding")
                        .setMessage(e.getMessage())
                        .show();
            } catch (EscPosBarcodeException e) {
                e.printStackTrace();
                new AlertDialog.Builder(getActivity())
                        .setTitle("Invalid barcode")
                        .setMessage(e.getMessage())
                        .show();
            }*/
        }
    }
}