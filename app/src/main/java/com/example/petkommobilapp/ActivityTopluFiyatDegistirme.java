package com.example.petkommobilapp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;


import com.example.petkommobilapp.ADAPTER.CariListesiAdapter;
import com.example.petkommobilapp.ADAPTER.EksikListesiAdapter;
import com.example.petkommobilapp.ADAPTER.StokListesiAdapter;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.DATA.DIZAYNLAR;
import com.example.petkommobilapp.FRAGMENT.Fragment_Dialog_Barcode;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokEksikRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.ApiResult;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;
import com.example.petkommobilapp.VIEW.StokFiyat;
import com.example.petkommobilapp.VIEW.UpdateFiyatView;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityTopluFiyatDegistirme extends AppCompatActivity {

    static CheckBox chkIceren;
    private static CheckBox chk, chkTekli, chkA4;
    private static EditText txtmiktar;
    private static AutoCompleteTextView dizayn;
    static Button btnAra, btnFiyatDegistir, btnBarkod, btnCariSec, btnKaydet;
    static EditText txtArama;
    static Activity activity;
    static Context context;
    static ListView exampleRecyclerView2;

    static StokEksikRepository proRepo;
    static StokRepository stokRepo;

    static CariRepository cariRepo;

    private static ListView exampleRecyclerView;
    private static List<StokEksikListesiView> _list;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_toplu_fiyat_degistirme);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        proRepo = new StokEksikRepository();
        stokRepo = new StokRepository();
        cariRepo = new CariRepository();
        _list = new ArrayList<>();

        activity = this;
        context = getApplicationContext();
        chkIceren = (CheckBox) findViewById(R.id.chkIceren);
        btnCariSec = (Button) findViewById(R.id.btnCariSec);
        btnAra = (Button) findViewById(R.id.btnAra);
        btnFiyatDegistir = (Button) findViewById(R.id.btnFiyatDegistir);
        btnBarkod = (Button) findViewById(R.id.btnBarkod);
        btnKaydet = (Button) findViewById(R.id.btnKaydet);
        txtArama = (EditText) findViewById(R.id.txtArama);
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);

        txtArama.requestFocus();
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.showSoftInput(txtArama, InputMethodManager.SHOW_IMPLICIT);

        List<CARI_HESAPLAR> _carilist = cariRepo.getCariStokEksikTanimiList();


        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {
                    Toast.makeText(ActivityTopluFiyatDegistirme.this, "Arama kelime giriniz...", Toast.LENGTH_SHORT).show();
                    return;
                }
                String aramaTip = "b";
                if (chkIceren.isChecked())
                    aramaTip = "i";
                List<StokEksikListesiView> search = proRepo.getStokEksikArama(txtArama.getText().toString(),aramaTip);

                if (search == null) {
                    Toast.makeText(ActivityTopluFiyatDegistirme.this, "Bulunamadı!!!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (search.size() == 0) {
                    Toast.makeText(ActivityTopluFiyatDegistirme.this, "Bulunamadı!!!", Toast.LENGTH_SHORT).show();
                    return;
                }


                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                Button btnTamam = (Button) dialog.findViewById(R.id.btnTamam);
                Button btnTumunuSec = (Button) dialog.findViewById(R.id.btnTumunuSec);
                btnTamam.setVisibility(View.VISIBLE);
                btnTumunuSec.setVisibility(view.VISIBLE);
                exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                StokListesiAdapter adaptor = new StokListesiAdapter(activity, search, context, false, true);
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
                        StokEksikListesiView _views = search.get(i);

                        if (_views.isSelected()) {
                            _views.setSelected(false);
                        } else {
                            _views.setSelected(true);
                        }

                        adaptor.notifyDataSetChanged();
                    }
                });

                btnTamam.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        for (StokEksikListesiView ss :
                                search) {
                            if (ss.isSelected()) {
                                ss.setYeni_fiyat(0.0);
                                _list.add(ss);
                            }
                        }

                        dialog.dismiss();
                        EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, false, false, true);
                        exampleRecyclerView.setAdapter(adaptor);
                        txtArama.setText("");
                    }
                });


                btnTumunuSec.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        for (StokEksikListesiView ss :
                                search) {

                            if (ss.isSelected()) {
                                ss.setSelected(false);
                            } else {
                                ss.setSelected(true);
                            }
                            adaptor.notifyDataSetChanged();
                        }
                    }
                });


                dialog.show();
            }
        });

        btnFiyatDegistir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Dialog dialog = new Dialog(activity);
                dialog.setContentView(R.layout.custom_dailog_fiyat_degistir);
                dialog.getWindow().setLayout(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT);


                Button btnKaydet = (Button) dialog.findViewById(R.id.btnDegistir);
                Button btnOnizle = (Button) dialog.findViewById(R.id.btnOnizle);
                Button btnIptal = (Button) dialog.findViewById(R.id.btnVazgec);
                EditText txtFiyat = (EditText) dialog.findViewById(R.id.txtFiyat);
                txtmiktar = (EditText) dialog.findViewById(R.id.txtEtiketMiktar);
                chk = (CheckBox) dialog.findViewById(R.id.chkEtiketBas);
                CheckBox chkTL = (CheckBox) dialog.findViewById(R.id.chkTLTekFiyat);
                CheckBox chkArttir = (CheckBox) dialog.findViewById(R.id.chkYuzdeArttir);
                CheckBox chkIndir = (CheckBox) dialog.findViewById(R.id.chkYuzdeIndir);
                CheckBox chkFiyat1 = (CheckBox) dialog.findViewById(R.id.chkFiyat1);
                CheckBox chkFiyat2 = (CheckBox) dialog.findViewById(R.id.chkFiyat2);
                CheckBox chkFiyat3 = (CheckBox) dialog.findViewById(R.id.chkFiyat3);
                chkTekli = (CheckBox) dialog.findViewById(R.id.chkTekli);
                chkA4 = (CheckBox) dialog.findViewById(R.id.chkA4);
                TextInputLayout layout = (TextInputLayout) dialog.findViewById(R.id.txtFiyatlayout2);
                layout.setVisibility(View.INVISIBLE);
                dizayn = dialog.findViewById(R.id.dizaynTextView);

                chkTekli.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (((CheckBox) view).isChecked()) {
                            chkA4.setChecked(false);
                            ArrayList<String> customerList = getCDizaynList();
                            dizayn.setVisibility(View.VISIBLE);
                            //Create adapter
                            ArrayAdapter<String> adapter = new ArrayAdapter<>(activity, android.R.layout.simple_spinner_item, customerList);

                            //Set adapter
                            dizayn.setAdapter(adapter);
                        }
                    }
                });


                chkA4.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (((CheckBox) view).isChecked()) {
                            chkTekli.setChecked(false);
                            ArrayList<String> customerList = getCA4DizaynList();
                            dizayn.setVisibility(View.VISIBLE);
                            //Create adapter
                            ArrayAdapter<String> adapter = new ArrayAdapter<>(activity, android.R.layout.simple_spinner_item, customerList);

                            //Set adapter
                            dizayn.setAdapter(adapter);
                        }
                    }
                });


                chk.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (((CheckBox) view).isChecked()) {
                            layout.setVisibility(View.VISIBLE);
                            chkTekli.setVisibility(View.VISIBLE);
                            chkA4.setVisibility(View.VISIBLE);

                        } else {
                            layout.setVisibility(View.INVISIBLE);
                            chkTekli.setVisibility(View.GONE);
                            chkA4.setVisibility(View.GONE);
                        }
                    }
                });

                btnKaydet.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {


                        if (HelpersRepository.isEmptyString(txtFiyat.getText().toString())) {
                            txtFiyat.setError("Fiyat giriniz.!");
                            return;
                        }

                        if (chk.isChecked()) {
                            if (HelpersRepository.isEmptyString(txtmiktar.getText().toString())) {
                                txtmiktar.setError("Miktar giriniz.!");
                                return;
                            }
                        }


                        if (!chkFiyat1.isChecked() && !chkFiyat2.isChecked() && !chkFiyat3.isChecked()) {

                            Toast.makeText(ActivityTopluFiyatDegistirme.this, "Fiyatı seçiniz...", Toast.LENGTH_SHORT).show();
                            return;
                        }
                        String kullanici = "";
                        Kullanicilar _plasiyer = HelpersRepository.isLogin();
                        if (_plasiyer != null) {
                            kullanici = _plasiyer.getKullanici();
                        } else {
                            kullanici = "MOB";
                        }

                        if (chkTL.isChecked()) {
                            List<StokFiyat> _fiyats = new ArrayList<>();
                            UpdateFiyatView fiyat = new UpdateFiyatView();
                            fiyat.setEtiketBas(chk.isChecked());
                            fiyat.setKuladi(kullanici);

                            if (chkFiyat1.isChecked()) {
                                fiyat.setFiyat_tip(1);
                            }

                            if (chkFiyat2.isChecked()) {
                                fiyat.setFiyat_tip(2);
                            }

                            if (chkFiyat3.isChecked()) {
                                fiyat.setFiyat_tip(3);
                            }

                            if (!HelpersRepository.isEmptyString(txtmiktar.getText().toString()))
                                fiyat.setEtiket_miktar(Integer.valueOf(txtmiktar.getText().toString()));
                            else
                                fiyat.setEtiket_miktar(0);

                            for (StokEksikListesiView ss :
                                    _list) {
                                StokFiyat fiyats = new StokFiyat();
                                fiyats.setStok_fiyati1(Double.valueOf(txtFiyat.getText().toString()));
                                fiyats.setStok_kod(ss.getStok_kod());
                                fiyats.setStok_recno(ss.getStok_recno());


                                _fiyats.add(fiyats);
                            }
                            fiyat.setFiyatList(_fiyats);
                            ApiResult result = stokRepo.postFiyatList(fiyat);
                            if (result == null) {
                                Toast.makeText(ActivityTopluFiyatDegistirme.this, "Sistemsel Hata!!", Toast.LENGTH_SHORT).show();
                                return;
                            }
                            Toast.makeText(ActivityTopluFiyatDegistirme.this, result.getErrorMessage(), Toast.LENGTH_SHORT).show();

                            Intent intent = getIntent();
                            activity.finish();
                            startActivity(intent);

                        } else if (chkArttir.isChecked()) {
                            List<StokFiyat> _fiyats = new ArrayList<>();
                            UpdateFiyatView fiyat = new UpdateFiyatView();
                            fiyat.setEtiketBas(chk.isChecked());
                            if (chkFiyat1.isChecked()) {
                                fiyat.setFiyat_tip(1);
                            }

                            if (chkFiyat2.isChecked()) {
                                fiyat.setFiyat_tip(2);
                            }

                            if (chkFiyat3.isChecked()) {
                                fiyat.setFiyat_tip(3);
                            }


                            if (!HelpersRepository.isEmptyString(txtmiktar.getText().toString()))
                                fiyat.setEtiket_miktar(Integer.valueOf(txtmiktar.getText().toString()));
                            else
                                fiyat.setEtiket_miktar(0);

                            for (StokEksikListesiView ss :
                                    _list) {
                                StokFiyat fiyats = new StokFiyat();

                                fiyats.setStok_fiyati1(HelpersRepository.fiyat_hesapla(ss.getStok_fiyati1(), Integer.valueOf(txtFiyat.getText().toString()), "a"));
                                fiyats.setStok_kod(ss.getStok_kod());
                                fiyats.setStok_recno(ss.getStok_recno());

                                _fiyats.add(fiyats);
                            }
                            fiyat.setFiyatList(_fiyats);
                            ApiResult result = stokRepo.postFiyatList(fiyat);
                            if (result == null) {
                                Toast.makeText(ActivityTopluFiyatDegistirme.this, "Sistemsel Hata!!", Toast.LENGTH_SHORT).show();
                                return;
                            }
                            Toast.makeText(ActivityTopluFiyatDegistirme.this, result.getErrorMessage(), Toast.LENGTH_SHORT).show();

                            Intent intent = getIntent();
                            activity.finish();
                            startActivity(intent);
                        } else if (chkIndir.isChecked()) {
                            List<StokFiyat> _fiyats = new ArrayList<>();
                            UpdateFiyatView fiyat = new UpdateFiyatView();

                            if (chkFiyat1.isChecked()) {
                                fiyat.setFiyat_tip(1);
                            }

                            if (chkFiyat2.isChecked()) {
                                fiyat.setFiyat_tip(2);
                            }

                            if (chkFiyat3.isChecked()) {
                                fiyat.setFiyat_tip(3);
                            }


                            fiyat.setEtiketBas(chk.isChecked());
                            if (!HelpersRepository.isEmptyString(txtmiktar.getText().toString()))
                                fiyat.setEtiket_miktar(Integer.valueOf(txtmiktar.getText().toString()));
                            else
                                fiyat.setEtiket_miktar(0);

                            for (StokEksikListesiView ss :
                                    _list) {
                                StokFiyat fiyats = new StokFiyat();
                                fiyats.setStok_fiyati1(HelpersRepository.fiyat_hesapla(ss.getStok_fiyati1(), Integer.valueOf(txtFiyat.getText().toString()), "i"));
                                fiyats.setStok_kod(ss.getStok_kod());
                                fiyats.setStok_recno(ss.getStok_recno());

                                _fiyats.add(fiyats);
                            }
                            fiyat.setFiyatList(_fiyats);
                            ApiResult result = stokRepo.postFiyatList(fiyat);
                            if (result == null) {
                                Toast.makeText(ActivityTopluFiyatDegistirme.this, "Sistemsel Hata!!", Toast.LENGTH_SHORT).show();
                                return;
                            }
                            Toast.makeText(ActivityTopluFiyatDegistirme.this, result.getErrorMessage(), Toast.LENGTH_SHORT).show();

                            Intent intent = getIntent();
                            activity.finish();
                            startActivity(intent);
                        }


                    }
                });

                btnIptal.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();

                    }
                });

                chkFiyat1.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                        if (b) {
                            chkFiyat2.setChecked(false);
                            chkFiyat3.setChecked(false);
                        }
                    }
                });

                chkFiyat2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                        if (b) {
                            chkFiyat1.setChecked(false);
                            chkFiyat3.setChecked(false);
                        }
                    }
                });

                chkFiyat3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                        if (b) {
                            chkFiyat1.setChecked(false);
                            chkFiyat2.setChecked(false);
                        }
                    }
                });

                chkTL.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                        if (b) {
                            chkArttir.setChecked(false);
                            chkIndir.setChecked(false);
                            txtFiyat.setHint("Fiyat giriniz");
                            txtFiyat.setText("");
                        }
                    }
                });

                chkArttir.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                        if (b) {
                            chkTL.setChecked(false);
                            chkIndir.setChecked(false);
                            txtFiyat.setHint("Oran giriniz");
                            txtFiyat.setText("");
                        }
                    }
                });

                chkIndir.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                        if (b) {
                            chkTL.setChecked(false);
                            chkArttir.setChecked(false);
                            txtFiyat.setHint("Oran giriniz");
                            txtFiyat.setText("");
                        }
                    }
                });

                btnOnizle.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        if (!chkFiyat1.isChecked() && !chkFiyat2.isChecked() && !chkFiyat3.isChecked()) {

                            Toast.makeText(ActivityTopluFiyatDegistirme.this, "Fiyatı seçiniz...", Toast.LENGTH_SHORT).show();
                            return;
                        }


                        if (chkFiyat1.isChecked()) {
                            for (StokEksikListesiView ss :
                                    _list) {
                                ss.setFiyat_tip(1);
                            }
                        }

                        if (chkFiyat2.isChecked()) {
                            for (StokEksikListesiView ss :
                                    _list) {
                                ss.setFiyat_tip(2);
                            }
                        }
                        if (chkFiyat3.isChecked()) {
                            for (StokEksikListesiView ss :
                                    _list) {
                                ss.setFiyat_tip(3);
                            }
                        }


                        if (chkTL.isChecked()) {

                            for (StokEksikListesiView ss :
                                    _list) {
                                ss.setYeni_fiyat(Double.valueOf(txtFiyat.getText().toString()));
                            }

                        } else if (chkArttir.isChecked()) {
                            for (StokEksikListesiView ss :
                                    _list) {
                                ss.setYeni_fiyat(HelpersRepository.fiyat_hesapla(ss.getStok_fiyati1(), Integer.valueOf(txtFiyat.getText().toString()), "a"));
                            }
                        } else if (chkIndir.isChecked()) {
                            for (StokEksikListesiView ss :
                                    _list) {

                                ss.setYeni_fiyat(HelpersRepository.fiyat_hesapla(ss.getStok_fiyati1(), Integer.valueOf(txtFiyat.getText().toString()), "i"));

                            }
                        }
                        EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, false, false, true);
                        exampleRecyclerView.setAdapter(adaptor);
                        dialog.dismiss();

                    }
                });


                dialog.show();

                txtFiyat.requestFocus();
                InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(txtFiyat, InputMethodManager.SHOW_IMPLICIT);
            }
        });

        btnBarkod.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "ActivityTopluFiyatDegistirme";
                dialogFragment.show(getSupportFragmentManager(), "dialog");
            }
        });

        btnCariSec.setBackgroundColor(Color.TRANSPARENT);

        btnCariSec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                EditText txtaramas = (EditText) dialog.findViewById(R.id.txtAramad);

                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                CariListesiAdapter adaptor = new CariListesiAdapter(activity, _carilist, context);
                exampleRecyclerView2.setAdapter(adaptor);

                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });
                final List<CARI_HESAPLAR>[] cariHesaplars = new List[]{new ArrayList<>()};
                exampleRecyclerView2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

                        CARI_HESAPLAR _views = null;
                        if (cariHesaplars[0].size() != 0) {
                            _views = cariHesaplars[0].get(i);
                        } else {
                            _views = _carilist.get(i);
                        }

                        txtArama.setText(String.valueOf(_views.getCari_recno()) + " - " + _views.getCari_unvan1());

                        List<StokEksikListesiView> _stokCariList = cariRepo.getStokEksikListesiView(String.valueOf(_views.getCari_recno()));
                        if (_stokCariList != null) {

                            for (StokEksikListesiView ss :
                                    _stokCariList) {
                                ss.setYeni_fiyat(0.0);
                                _list.add(ss);
                            }
                            EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, false, false, true);
                            exampleRecyclerView.setAdapter(adaptor);
                        }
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
                            CariListesiAdapter adaptor = new CariListesiAdapter(activity, _carilist, context);
                            exampleRecyclerView2.setAdapter(adaptor);
                            cariHesaplars[0] = new ArrayList<>();
                            return;
                        }

                        cariHesaplars[0] = new ArrayList<>();
                        for (CARI_HESAPLAR ss :
                                _carilist) {

                            if ((ss.getCari_unvan1().toUpperCase())
                                    .contains(txtaramas.getText().toString().toUpperCase())) {
                                cariHesaplars[0].add(ss);
                            }

                        }

                        CariListesiAdapter adaptor = new CariListesiAdapter(activity, cariHesaplars[0], context);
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

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("Değiştirmek istediğinizden emin misiniz?")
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
                                List<StokFiyat> _fiyats = new ArrayList<>();
                                UpdateFiyatView fiyat = new UpdateFiyatView();

                                String kullanici = "";
                                Kullanicilar _plasiyer = HelpersRepository.isLogin();
                                if (_plasiyer != null) {
                                    kullanici = _plasiyer.getKullanici();
                                } else {
                                    kullanici = "MOB";
                                }

                                fiyat.setEtiketBas(chk.isChecked());
                                if (!HelpersRepository.isEmptyString(txtmiktar.getText().toString())) {
                                    fiyat.setEtiket_miktar(Integer.valueOf(txtmiktar.getText().toString()));
                                    if (chkTekli.isChecked()) {
                                        fiyat.setTip("T");
                                    }
                                    if (chkA4.isChecked()) {
                                        fiyat.setTip("A");
                                    }
                                    fiyat.setDizaynAdi(dizayn.getText().toString());
                                } else
                                    fiyat.setEtiket_miktar(0);

                                fiyat.setKuladi(kullanici);
                                for (StokEksikListesiView ss :
                                        _list) {
                                    StokFiyat fiyats = new StokFiyat();
                                    fiyats.setStok_fiyati1(ss.getYeni_fiyat());
                                    fiyats.setStok_fiyati2(ss.getYeni_fiyat());
                                    fiyats.setStok_kod(ss.getStok_kod());
                                    fiyats.setStok_recno(ss.getStok_recno());
                                    fiyat.setFiyat_tip(ss.getFiyat_tip());

                                    _fiyats.add(fiyats);
                                }
                                fiyat.setFiyatList(_fiyats);
                                ApiResult result = stokRepo.postFiyatList(fiyat);
                                if (result == null) {
                                    Toast.makeText(ActivityTopluFiyatDegistirme.this, "Sistemsel Hata!!", Toast.LENGTH_SHORT).show();
                                    return;
                                }
                                Toast.makeText(ActivityTopluFiyatDegistirme.this, result.getErrorMessage(), Toast.LENGTH_SHORT).show();

                                Intent intent = getIntent();
                                activity.finish();
                                startActivity(intent);

                            }
                        })
                        .show();
            }
        });


    }

    public static void sendData(String resultData) {


     /*   if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {
            Toast.makeText(activity, "Arama kelime giriniz...", Toast.LENGTH_SHORT).show();
            return;
        }
*/
        List<StokEksikListesiView> search = proRepo.getStokEksikArama(resultData,"b");

        if (search.size() == 1) {
            for (StokEksikListesiView ss :
                    search) {
                ss.setYeni_fiyat(0.0);
                _list.add(ss);
            }

            EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, false, false, true);
            exampleRecyclerView.setAdapter(adaptor);
            adaptor.notifyDataSetChanged();
            txtArama.setText("");
            return;
        }

        if (search == null) {
            Toast.makeText(activity, "NULL Bulunamadı!!!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (search.size() == 0) {
            Toast.makeText(activity, "Bulunamadı!!!", Toast.LENGTH_SHORT).show();
            return;
        }

        final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
        dialog.setContentView(R.layout.custom_dailog_stok_listesi);

        Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
        Button btnTamam = (Button) dialog.findViewById(R.id.btnTamam);
        btnTamam.setVisibility(View.VISIBLE);
        ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
        StokListesiAdapter adaptor = new StokListesiAdapter(activity, search, context, false, false);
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
                StokEksikListesiView _views = search.get(i);

                if (_views.isSelected()) {
                    _views.setSelected(false);
                } else {
                    _views.setSelected(true);
                }

                adaptor.notifyDataSetChanged();
            }
        });

        btnTamam.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                for (StokEksikListesiView ss :
                        search) {
                    if (ss.isSelected()) {
                        ss.setYeni_fiyat(0.0);
                        _list.add(ss);
                    }
                }

                dialog.dismiss();
                EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, false, false, true);
                exampleRecyclerView2.setAdapter(adaptor);
                txtArama.setText("");
            }
        });


        dialog.show();

    }

    private static ArrayList<String> getCDizaynList() {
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

    private static ArrayList<String> getCA4DizaynList() {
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