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
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;


import com.example.petkommobilapp.ADAPTER.EksikListesiAdapter;
import com.example.petkommobilapp.ADAPTER.ListAdapter;
import com.example.petkommobilapp.ADAPTER.StokListesiAdapter2;
import com.example.petkommobilapp.DATA.DIZAYNLAR;
import com.example.petkommobilapp.FRAGMENT.FragmentStok;
import com.example.petkommobilapp.FRAGMENT.Fragment_Dialog_Barcode;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.ProductRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;
import com.example.petkommobilapp.VIEW.StokView;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityEtiketBas extends AppCompatActivity {

    private static ListView exampleRecyclerView;
    private static List<EtiketResult> _etiketList;
    private static AutoCompleteTextView dizayn;
    static Button btnEtiket, btnAra, btnStokKartlari;
    static Activity activity;
    static Context context;
    CShowProgress progress;
    static EditText txtMiktar, txtArama;
    static ProductRepository proRepo;
    static StokRepository stokRepo;
    static Kullanicilar _plasiyer = null;
    static String dizaynAdi = "";
    static CheckBox chkIceren;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_etiket_bas);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        proRepo = new ProductRepository();
        stokRepo = new StokRepository();
        activity = this;
        context = getApplicationContext();
        _etiketList = new ArrayList<>();
        progress = new CShowProgress();
        //progress.showProgress(activity);
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);
        btnEtiket = (Button) findViewById(R.id.btnEtiketBas);
        btnAra = (Button) findViewById(R.id.btnAra);
        btnStokKartlari = (Button) findViewById(R.id.btnStokKartlari);
        txtMiktar = (EditText) findViewById(R.id.txtMiktar);
        txtArama = (EditText) findViewById(R.id.txtArama);
        dizayn = findViewById(R.id.dizaynTextView);
        chkIceren = (CheckBox) findViewById(R.id.chkIceren);


        ListAdapter adaptor = new ListAdapter(ActivityEtiketBas.this, _etiketList, getApplicationContext());
        exampleRecyclerView.setAdapter(adaptor);


        ArrayList<String> customerList = getCDizaynList();

        //Create adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(activity, android.R.layout.simple_spinner_item, customerList);

        //Set adapter
        dizayn.setAdapter(adapter);

        _plasiyer = HelpersRepository.isLogin();
        if (_plasiyer != null) {
            if (_plasiyer.getYetki() == 1) {
                LinearLayout ln = findViewById(R.id.lnDizayn);
                ln.setVisibility(View.VISIBLE);
            }
        }

        Kullanicilar _plasiyer = HelpersRepository.isLogin();
        if (_plasiyer.getYetki() != 1) {
            btnStokKartlari.setVisibility(View.GONE);
        }

        txtArama.requestFocus();

        btnStokKartlari.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (_plasiyer.getYetki() == 1) {

                    Intent intent = new Intent(activity, ActivityStok.class);
                    FragmentStok.ARG_PARAM3 = "ETIKET_BAS";
                    //FragmentStok.sendDataBarkod("9879878", "FragmentStok");
                    activity.startActivity(intent);
                }
            }
        });

        btnEtiket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "ActivityEtiketBas";
                dialogFragment.show(getSupportFragmentManager(), "dialog");

                //btnEtiket.callOnClick();
            }
        });

        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {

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
                String aramaTip = "b";
                if (chkIceren.isChecked())
                    aramaTip = "i";
                List<StokView> _arama = proRepo.arama(txtArama.getText().toString(), aramaTip);

                if (_arama == null) {
                    HelpersRepository.beeep(activity);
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
                if (_arama.size() == 1) {
                    for (StokView ss :
                            _arama) {
                        EtiketResult result = stokRepo.etiketBasV3(String.valueOf(_plasiyer.getId()), ss.getStok_barkod1(), dizaynAdi, txtMiktar.getText().toString());
                        _etiketList.add(0, result);
                        ListAdapter adaptor = new ListAdapter(activity, _etiketList, context);
                        exampleRecyclerView.setAdapter(adaptor);
                        txtMiktar.setText("1");
                        txtArama.setText("");
                        txtArama.performClick();
                        return;
                    }


                }

                if (_arama.size() == 0) {
                    HelpersRepository.beeep(activity);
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


                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                StokListesiAdapter2 adaptor = new StokListesiAdapter2(activity, _arama, context);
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
                        StokView _views = _arama.get(i);

                        int miktar = 1;
                        if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString()))
                            miktar = Integer.parseInt(txtMiktar.getText().toString());


//                        EtiketResult result = stokRepo.etiketBasDefault(_views.getStok_barkod1(), String.valueOf(miktar));
                        EtiketResult result = stokRepo.etiketBasV3(String.valueOf(_plasiyer.getId()), _views.getStok_barkod1(), dizaynAdi, txtMiktar.getText().toString());
                        _etiketList.add(0, result);
                        ListAdapter adaptor = new ListAdapter(activity, _etiketList, context);
                        exampleRecyclerView.setAdapter(adaptor);
                        txtMiktar.setText("1");
                        txtArama.setText("");
                        txtArama.performClick();

                        dialog.dismiss();

                    }
                });

                dialog.show();
            }
        });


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

        txtArama.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtArama.requestFocus();
                txtArama.selectAll();
            }
        });


        dizayn.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                txtArama.requestFocus();
                txtArama.selectAll();
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                txtArama.requestFocus();
                txtArama.selectAll();
            }

            @Override
            public void afterTextChanged(Editable editable) {
                txtArama.requestFocus();
                txtArama.selectAll();
            }
        });

        exampleRecyclerView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> arg0, View arg1, int position, long arg3) {

                EtiketResult resultEtiket = _etiketList.get(position);
                dizaynAdi = dizayn.getText().toString();
                EtiketResult result = stokRepo.etiketBasV3(String.valueOf(_plasiyer.getId()), resultEtiket.getBarkod(), dizaynAdi, txtMiktar.getText().toString());
                _etiketList.add(0, result);
                ListAdapter adaptor = new ListAdapter(activity, _etiketList, context);
                exampleRecyclerView.setAdapter(adaptor);
            }
        });


    }

    private ArrayList<String> getCDizaynList() {
        ArrayList<String> customers = new ArrayList<>();

        List<DIZAYNLAR> _dizaynList = stokRepo.getDizaynList();
        if (_dizaynList == null)
            return customers;

        for (DIZAYNLAR cc :
                _dizaynList) {
            customers.add(cc.getAdi().toString().trim());
        }

        return customers;
    }

    public static void sendData(String resultData) {
        //Toast.makeText(activity, resultData, Toast.LENGTH_SHORT).show();
        int miktar = 1;
        if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString()))
            miktar = Integer.parseInt(txtMiktar.getText().toString());

//        EtiketResult result = stokRepo.etiketBasDefault(resultData, String.valueOf(miktar));
        EtiketResult result = stokRepo.etiketBasV3(String.valueOf(_plasiyer.getId()), resultData, dizaynAdi, txtMiktar.getText().toString());
        _etiketList.add(0, result);
        ListAdapter adaptor = new ListAdapter(activity, _etiketList, context);
        exampleRecyclerView.setAdapter(adaptor);
        txtMiktar.setText("1");

        btnEtiket.performClick();
    }

    public static void sendData2(String resultData) {
        //Toast.makeText(activity, resultData, Toast.LENGTH_SHORT).show();
        txtArama.selectAll();
        int miktar = 1;
        if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString()))
            miktar = Integer.parseInt(txtMiktar.getText().toString());
        dizaynAdi = dizayn.getText().toString();
//        EtiketResult result = stokRepo.etiketBasDefault(resultData, String.valueOf(miktar));
        EtiketResult result = stokRepo.etiketBasV3(String.valueOf(_plasiyer.getId()), resultData, dizaynAdi, txtMiktar.getText().toString());
        _etiketList.add(0, result);
        ListAdapter adaptor = new ListAdapter(activity, _etiketList, context);
        exampleRecyclerView.setAdapter(adaptor);
        txtMiktar.setText("1");
        txtArama.performClick();
        btnEtiket.performClick();
      /*  txtArama.requestFocus();
        txtArama.selectAll();*/
    }
}