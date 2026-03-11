package com.example.petkommobilapp;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.example.petkommobilapp.ADAPTER.StokRafSayisiListesiAdapter;
import com.example.petkommobilapp.ADAPTER.StokViewListAdapte;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.DATA.STOK_RAF_SAYISI;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokEksikRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.Api2Result;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityStokRafSayisi extends AppCompatActivity {
    static Button btnOkut, btnAra, btnKaydet;
    EditText txtArama, txtArama2, txtMiktar;
    static StokEksikRepository proRepo;
    static StokRepository stokRepo;
    static Activity activity;
    static Context context;
    private static ListView exampleRecyclerViewlist;
    private static RecyclerView exampleRecyclerView;
    private static StokViewListAdapte adaptor;
    private static List<STOK_RAF_SAYISI> _rafMiktarList;
    private static List<STOK_RAF_SAYISI> _rafMiktarList2;
    List<STOK_KARTLARI> _cariList;
    static Dialog dialog;
    StokRafSayisiListesiAdapter adaptor2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stok_raf_sayisi);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        proRepo = new StokEksikRepository();
        stokRepo = new StokRepository();
        activity = this;
        context = getApplicationContext();
        exampleRecyclerViewlist = (ListView) findViewById(R.id.list_item);
        ListView exampleRecyclerView2 = (ListView) findViewById(R.id.list_item);
        btnAra = (Button) findViewById(R.id.btnAra);
        btnKaydet = (Button) findViewById(R.id.btnKaydet);
        txtArama = (EditText) findViewById(R.id.txtArama);
        txtArama2 = (EditText) findViewById(R.id.txtAV2);
        txtMiktar = (EditText) findViewById(R.id.txtMiktar);

        _rafMiktarList = stokRepo.getStokRafSayisiList();
        adaptor2 = new StokRafSayisiListesiAdapter(activity, _rafMiktarList, context);
        exampleRecyclerViewlist.setAdapter(adaptor2);

        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

               // _rafMiktarList.clear();
                final boolean[] eklendimi = {false};
                dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi3);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                Button btnAra = (Button) dialog.findViewById(R.id.btnAra);
                Button btnYeniUrunEkle = (Button) dialog.findViewById(R.id.btnYeniUrunEkle);
                Button btnekle = (Button) dialog.findViewById(R.id.btnEkle);
                Button btnTumunuSec = (Button) dialog.findViewById(R.id.btnTumuSec);
                EditText txtaramas = (EditText) dialog.findViewById(R.id.txtAramad);


                txtaramas.setText(txtArama.getText());

                btnYeniUrunEkle.setVisibility(View.GONE);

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

                        _cariList = stokRepo.getStokList("0", "10", txtaramas.getText().toString());
                        if (_cariList == null) {
                            Toast.makeText(activity, "Stok Bulunamadı!", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        if (_cariList.size() == 0) {
                            Toast.makeText(activity, "Stok Bulunamadı!", Toast.LENGTH_SHORT).show();
                            return;
                        }
                        if (_cariList.size() == 1) {
                            for (STOK_KARTLARI stokModel :
                                    _cariList) {


                                for (STOK_RAF_SAYISI ss :
                                        _rafMiktarList) {

                                    if (stokModel.getStok_kod().equals(ss.getStok_kod())) {
                                        if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                                            ss.setRaf_miktar(ss.getRaf_miktar() + Integer.valueOf(txtMiktar.getText().toString()));
                                        } else {
                                            ss.setRaf_miktar(ss.getRaf_miktar() + 1);
                                        }
                                        _rafMiktarList.remove(ss);
                                        _rafMiktarList.add(0, ss);
                                        adaptor2.notifyDataSetChanged();
                                        txtArama.setText("");
                                        eklendimi[0] = true;
                                        return;
                                    }
                                }


                                STOK_RAF_SAYISI say = new STOK_RAF_SAYISI();
                                say.setStok_kod(stokModel.getStok_kod());
                                say.setStok_cinsi(stokModel.getStok_cinsi1());
                                if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                                    say.setRaf_miktar(Integer.valueOf(txtMiktar.getText().toString()));
                                } else {
                                    say.setRaf_miktar(1);
                                }


                                _rafMiktarList.add(0, say);

                                adaptor2.notifyDataSetChanged();
                                txtArama.setText("");
                                eklendimi[0] = true;
                                return;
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

                btnekle.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        for (STOK_KARTLARI stokModel :
                                _cariList) {
                            if (!stokModel.isSelect()) continue;

                            STOK_RAF_SAYISI say = new STOK_RAF_SAYISI();
                            say.setStok_kod(stokModel.getStok_kod());
                            say.setStok_cinsi(stokModel.getStok_cinsi1());
                            if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                                say.setRaf_miktar(Integer.valueOf(txtMiktar.getText().toString()));
                            } else {
                                say.setRaf_miktar(1);
                            }


                            _rafMiktarList.add(0, say);

                            adaptor2.notifyDataSetChanged();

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

                btnAra.performClick();

                dialog.show();

                if (eklendimi[0])
                    dialog.dismiss();
            }
        });

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Api2Result apiResult = stokRepo.postStokRaf(_rafMiktarList);
                if (apiResult != null) {
                    if (apiResult.getStatus().equals("success")) {

                        new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                .setTitleText("")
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
                                .setTitleText("STOK RAF SAYISI")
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
        });

        txtArama2.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                _rafMiktarList2 = new ArrayList<>();

                if (HelpersRepository.isEmptyString(txtArama2.getText().toString())) {
                    adaptor2 = new StokRafSayisiListesiAdapter(activity, _rafMiktarList, context);
                    exampleRecyclerViewlist.setAdapter(adaptor2);
                    adaptor2.notifyDataSetChanged();
                    return;
                }

                for (STOK_RAF_SAYISI ss :
                        _rafMiktarList) {

                    if ((ss.getStok_kod().toUpperCase())
                            .contains(txtArama2.getText().toString().toUpperCase())) {
                        _rafMiktarList2.add(ss);
                    }

                }

                adaptor2 = new StokRafSayisiListesiAdapter(activity, _rafMiktarList2, context);
                exampleRecyclerViewlist.setAdapter(adaptor2);
                adaptor2.notifyDataSetChanged();
            }
        });

        txtArama.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtArama.requestFocus();
                txtArama.selectAll();
            }
        });
        txtArama.requestFocus();

        txtArama.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtArama.setOnKeyListener(new View.OnKeyListener() {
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


        });
    }
}