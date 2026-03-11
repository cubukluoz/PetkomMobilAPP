package com.example.petkommobilapp.FRAGMENT;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.example.petkommobilapp.ADAPTER.StokListesiAdapter4;
import com.example.petkommobilapp.ADAPTER.StokViewListAdapte;
import com.example.petkommobilapp.ActivityStok;
import com.example.petkommobilapp.DATA.AYARLAR;
import com.example.petkommobilapp.DATA.Fatura;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.LOCALDATABASE.DatabaseSqlite;
import com.example.petkommobilapp.PaginationScrollListener;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.RecyclerItemClickListener;
import com.example.petkommobilapp.VIEW.FaturaHareketView;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;


public class SiparisUrunFragment extends Fragment {


    private boolean isLoading = false;
    private boolean isLastPage = false;

    static EditText txtArama;
    View myView;
    static StokRepository stokRepo;
    static Activity activity;
    static Context context;
    private StokViewListAdapte mRecyclerViewAdapter;
    private RecyclerView exampleRecyclerView;
    public static final int PAGE_START = 1;
    private int currentPage = PAGE_START;
    List<STOK_KARTLARI> _cariList;
    public static List<FaturaHareketView> _hareket;
    static Fatura _faturaModel;
    static StokListesiAdapter4 adaptorHareket;
    static Dialog dialog;
    StokViewListAdapte adaptor;
    static DatabaseSqlite db;

    public SiparisUrunFragment() {
        // Required empty public constructor
    }

    public static SiparisUrunFragment newInstance(String param1, String param2) {
        SiparisUrunFragment fragment = new SiparisUrunFragment();
        Bundle args = new Bundle();

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        myView = inflater.inflate(R.layout.fragment_siparis_urun, container, false);
        activity = getActivity();

        Button btnStokSec = (Button) myView.findViewById(R.id.btnStokSec);
        Button btnBarkodOku = (Button) myView.findViewById(R.id.btnBarkodAra);
        txtArama = (EditText) myView.findViewById(R.id.txtArama);
        if (_hareket == null)
            _hareket = new ArrayList<>();

        ListView exampleRecyclerView2 = (ListView) myView.findViewById(R.id.list_item);
        adaptorHareket = new StokListesiAdapter4(activity, _hareket, context);
        exampleRecyclerView2.setAdapter(adaptorHareket);


        stokRepo = new StokRepository();
        db = new DatabaseSqlite();
        activity = getActivity();
        context = activity.getApplicationContext();

        txtArama.requestFocus();
        txtArama.selectAll();

        btnStokSec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentPage = 0;

                dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi3);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                Button btnAra = (Button) dialog.findViewById(R.id.btnAra);
                Button btnYeniUrunEkle = (Button) dialog.findViewById(R.id.btnYeniUrunEkle);
                Button btnekle = (Button) dialog.findViewById(R.id.btnEkle);
                Button btnTumunuSec = (Button) dialog.findViewById(R.id.btnTumuSec);
                EditText txtaramas = (EditText) dialog.findViewById(R.id.txtAramad);


                if (SiparisCariFragment.cariHesap == null) {
                    Toast.makeText(activity, "Cari seçiniz", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (HelpersRepository.isEmptyString(SiparisCariFragment.tip)) {
                    Toast.makeText(activity, "Fatura işlem seçiniz", Toast.LENGTH_SHORT).show();
                    return;
                }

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


                        AYARLAR ayar = HelpersRepository.getAyarlar();
                        if (ayar.isFatOffline()) {
                            _cariList = db.getStokListesi(activity, txtaramas.getText().toString());
                            if (_cariList == null) {
                                Toast.makeText(activity, "Stok Bulunamadı!", Toast.LENGTH_SHORT).show();
                                return;
                            }
                        } else {

                            _cariList = stokRepo.getStokList("0", "10", txtaramas.getText().toString(), "baslayan");
                            if (_cariList == null) {
                                _cariList = db.getStokListesi(activity, txtaramas.getText().toString());
                                if (_cariList == null) {
                                    Toast.makeText(activity, "Stok Bulunamadı!", Toast.LENGTH_SHORT).show();
                                    return;
                                }

                            }

                            if (_cariList.size() == 0) {
                                Toast.makeText(activity, "Stok Bulunamadı!", Toast.LENGTH_SHORT).show();
                                return;
                            }
                        }

                        if (_cariList.size() == 1) {

                            for (STOK_KARTLARI stokModel :
                                    _cariList) {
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

                                if (SiparisCariFragment.tip.contains("ALS"))
                                    hareketView.setFth_fiyati(stokModel.getStok_alis());
                                else
                                    hareketView.setFth_fiyati(stokModel.getStok_fiyati1());

                                hareketView.setFth_fiyati2(stokModel.getStok_fiyati2());
                                hareketView.setFth_isk_tip("");

                                if (SiparisCariFragment.cariHesap != null)
                                    hareketView.setFth_iskonto1(SiparisCariFragment.cariHesap.getCari_iskonto());
                                else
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

                                _hareket.add(0, hareketView);

                                hareketView.hesaplama();
                                adaptorHareket.notifyDataSetChanged();


                                _faturaModel = hareketView.getFatura(_hareket);
                                SiparisOzetFragment.SendDataFaturaForm(_faturaModel);
                                dialog.dismiss();
                            }
                        }
                        exampleRecyclerView = null;
                        exampleRecyclerView = (RecyclerView) dialog.findViewById(R.id.list_item);
                        exampleRecyclerView.setAdapter(null);
                        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
                        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
                        exampleRecyclerView.setLayoutManager(linearLayoutManager);
                        adaptor = new StokViewListAdapte(activity, _cariList);
                        exampleRecyclerView.setAdapter(adaptor);
                        adaptor.notifyDataSetChanged();


                        exampleRecyclerView.addOnScrollListener(new PaginationScrollListener(linearLayoutManager) {
                            @Override
                            protected void loadMoreItems() {
                                //isLoading = true;
                                currentPage++;
//                                int index = currentPage;
//
//                                List<STOK_KARTLARI> _stoklist = stokRepo.getStokList(String.valueOf(index), "10", txtaramas.getText().toString());
//
//                                //getSiparisList2(10, index);
//                                if (_stoklist.size() <= 0)
//                                    return;
//
//                                _cariList.addAll(_stoklist);
//                                mRecyclerViewAdapter = new StokViewListAdapte(activity, _cariList);
//
//                                exampleRecyclerView.setAdapter(mRecyclerViewAdapter);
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

                        exampleRecyclerView.addOnItemTouchListener(
                                new RecyclerItemClickListener(context, exampleRecyclerView, new RecyclerItemClickListener.OnItemClickListener() {
                                    @Override
                                    public void onItemClick(View view, int position) {

                                        STOK_KARTLARI stokModel = _cariList.get(position);

                                        if (stokModel.isSelect()) {
                                            stokModel.setSelect(false);
                                        } else {
                                            stokModel.setSelect(true);
                                        }


                                        adaptor.notifyDataSetChanged();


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
                                _cariList) {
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
                            if (SiparisCariFragment.tip.contains("ALS"))
                                hareketView.setFth_fiyati(stokModel.getStok_alis());
                            else
                                hareketView.setFth_fiyati(stokModel.getStok_fiyati1());
                            hareketView.setFth_fiyati2(stokModel.getStok_fiyati2());
                            hareketView.setFth_isk_tip("");

                            if (SiparisCariFragment.cariHesap != null)
                                hareketView.setFth_iskonto1(SiparisCariFragment.cariHesap.getCari_iskonto());
                            else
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
                            hareketView.setFth_miktar(0);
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

                            _hareket.add(0, hareketView);

                            hareketView.hesaplama();
                            adaptorHareket.notifyDataSetChanged();


                            _faturaModel = hareketView.getFatura(_hareket);
                            SiparisOzetFragment.SendDataFaturaForm(_faturaModel);
                            dialog.dismiss();
                        }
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

        btnBarkodOku.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "SiparisUrunFragment";
                dialogFragment.show(getFragmentManager(), "dialog");
            }
        });

        txtArama.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtArama.requestFocus();
                txtArama.selectAll();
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
                            sendData(txtArama.getText().toString());
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });


        return myView;
    }


    public static void AdapterUpdate() {
        adaptorHareket.notifyDataSetChanged();
    }

    public static void SendDataOzet() {
        FaturaHareketView hareketView = new FaturaHareketView();
        _faturaModel = hareketView.getFatura(_hareket);
        SiparisOzetFragment.SendDataFaturaForm(_faturaModel);
    }

    public static void sendData(String resultData) {
        List<STOK_KARTLARI> _stokKart = null;
        AYARLAR ayar = HelpersRepository.getAyarlar();
        if (ayar.isFatOffline()) {
            _stokKart = db.getStokListesiBarkod(context, resultData);
        } else {
            _stokKart = stokRepo.getStokList(resultData, "");
        }


        if (_stokKart.size() == 1) {


            for (STOK_KARTLARI stokModel :
                    _stokKart) {
                FaturaHareketView hareketView = new FaturaHareketView();
                hareketView.setFth_aciklamasi("");
                hareketView.setFth_barkod1(stokModel.getStok_barkod1());
                hareketView.setFth_belgeno(SiparisCariFragment.belgeNo);
                hareketView.setFth_birimi(stokModel.getStok_birim1());
                hareketView.setFth_cari_kod("");
                hareketView.setFth_cari_recno(0);
                hareketView.setFth_degisim_tarihi("");
                hareketView.setFth_cari_unvan1("");
                hareketView.setFth_depokodu("");
                if (SiparisCariFragment.tip.contains("ALS"))
                    hareketView.setFth_fiyati(stokModel.getStok_alis());
                else
                    hareketView.setFth_fiyati(stokModel.getStok_fiyati1());
                /*hareketView.setFth_fiyati(stokModel.getStok_fiyati1());
                hareketView.setFth_fiyati2(stokModel.getStok_fiyati2());*/
                hareketView.setFth_isk_tip("");

                if (SiparisCariFragment.cariHesap != null)
                    hareketView.setFth_iskonto1(SiparisCariFragment.cariHesap.getCari_iskonto());
                else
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
                if (!HelpersRepository.isEmptyString(SiparisCariFragment.giren_depo_kod))
                    hareketView.setFth_giren_depo_kod(SiparisCariFragment.giren_depo_kod);
                boolean varmi = false;

                for (FaturaHareketView ff :
                        _hareket) {
                    if (ff.getFth_stok_recno() == stokModel.getStok_recno()) {
                        varmi = true;
                        ff.setFth_miktar(ff.getFth_miktar() + 1);
                    }
                }

                hareketView.setFth_cari_kod(SiparisCariFragment.cariHesap.cari_kod);
                hareketView.setFth_cari_recno(SiparisCariFragment.cariHesap.cari_recno);
                hareketView.setFth_cari_unvan1(SiparisCariFragment.cariHesap.cari_unvan1);

                if (!varmi)
                    _hareket.add(0, hareketView);

                hareketView.hesaplama();
                adaptorHareket.notifyDataSetChanged();


                _faturaModel = hareketView.getFatura(_hareket);
                SiparisOzetFragment.SendDataFaturaForm(_faturaModel);

                txtArama.performClick();
            }

        } else {
            new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                    .setTitleText("Uyarı!")
                    .setContentText("Ürün bulunamadı yinede eklemek istediğinize emin misiniz?")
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
                            FaturaHareketView hareketView = new FaturaHareketView();
                            hareketView.setFth_aciklamasi("");
                            hareketView.setFth_barkod1(resultData);
                            hareketView.setFth_belgeno(SiparisCariFragment.belgeNo);
                            hareketView.setFth_birimi("");
                            hareketView.setFth_cari_kod("");
                            hareketView.setFth_cari_recno(0);
                            hareketView.setFth_degisim_tarihi("");
                            hareketView.setFth_cari_unvan1("");
                            hareketView.setFth_depokodu("");
                            if (SiparisCariFragment.tip.contains("ALS"))
                                hareketView.setFth_fiyati(0);
                            else
                                hareketView.setFth_fiyati(0);

                            hareketView.setFth_isk_tip("");

                            if (SiparisCariFragment.cariHesap != null)
                                hareketView.setFth_iskonto1(SiparisCariFragment.cariHesap.getCari_iskonto());
                            else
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
                            hareketView.setFth_miktar(1);
                            hareketView.setFth_sirano(0);
                            hareketView.setFth_rectarih("");
                            hareketView.setFth_stok_recno(0);
                            hareketView.setFth_stokcinsi("TANIMSIZ ÜRÜN");
                            hareketView.setFth_stokcinsi2("");
                            hareketView.setFth_stokkodu(resultData);
                            hareketView.setFth_tip(SiparisCariFragment.tip);
                            hareketView.setFth_tutari(0);
                            hareketView.setFth_tutari2(0);
                            hareketView.setFth_tutari3(0);
                            if (!HelpersRepository.isEmptyString(SiparisCariFragment.giren_depo_kod))
                                hareketView.setFth_giren_depo_kod(SiparisCariFragment.giren_depo_kod);

                            hareketView.setFth_cari_kod(SiparisCariFragment.cariHesap.cari_kod);
                            hareketView.setFth_cari_recno(SiparisCariFragment.cariHesap.cari_recno);
                            hareketView.setFth_cari_unvan1(SiparisCariFragment.cariHesap.cari_unvan1);


                            _hareket.add(0, hareketView);


                            hareketView.hesaplama();
                            adaptorHareket.notifyDataSetChanged();


                            _faturaModel = hareketView.getFatura(_hareket);
                            SiparisOzetFragment.SendDataFaturaForm(_faturaModel);


                            txtArama.performClick();


                        }
                    })
                    .show();
        }
        try {
            dialog.dismiss();
        } catch (Exception ex) {

        }
        txtArama.setText("");
        txtArama.performClick();
        //adaptorHareket.showEdit();

    }
}