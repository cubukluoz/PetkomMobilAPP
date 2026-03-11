package com.example.petkommobilapp;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;


import com.example.petkommobilapp.ADAPTER.EksikListesiAdapter;
import com.example.petkommobilapp.ADAPTER.ListAdapter;
import com.example.petkommobilapp.ADAPTER.StokListesiAdapter;
import com.example.petkommobilapp.DATA.DIZAYNLAR;
import com.example.petkommobilapp.FRAGMENT.Fragment_Dialog_Barcode;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokEksikRepository;
import com.example.petkommobilapp.REPOSITORY.StokRepository;
import com.example.petkommobilapp.VIEW.ApiResult;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.StokDegisimOnayViewList;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;
import com.example.petkommobilapp.VIEW.StokFiyat;
import com.example.petkommobilapp.VIEW.UpdateFiyatView;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

public class ActivityTopluEtiketBas extends AppCompatActivity {

    static EksikListesiAdapter adaptor;
    static Button btnAra, btnEtiketBas, btnBarkodOkut;
    static EditText txtMiktar, txtArama;
    static ListView exampleRecyclerView2;
    ListView exampleRecyclerView;
    private static List<StokEksikListesiView> _list;
    static Activity activity;
    static Context context;
    static StokEksikRepository proRepo;
    static StokRepository stokRepo;
    static CheckBox chkIceren, chkPetkomYaz;

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        _list = new ArrayList<>();
    }

    /**/
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_toplu_etiket_bas);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        activity = this;
        context = getApplicationContext();


        proRepo = new StokEksikRepository();
        stokRepo = new StokRepository();
        chkIceren = (CheckBox) findViewById(R.id.chkIceren);
        chkPetkomYaz = (CheckBox) findViewById(R.id.chkPetkomYaz);
        btnAra = (Button) findViewById(R.id.btnAra);
        btnEtiketBas = (Button) findViewById(R.id.btnEtiketBas);
        txtMiktar = (EditText) findViewById(R.id.txtMiktar);
        txtArama = (EditText) findViewById(R.id.txtArama);
        btnBarkodOkut = (Button) findViewById(R.id.btnBarkod);
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);
        final AutoCompleteTextView dizayn = findViewById(R.id.dizaynTextView);

        if (_list == null)
            _list = new ArrayList<>();


        txtArama.requestFocus();
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.showSoftInput(txtArama, InputMethodManager.SHOW_IMPLICIT);

        txtArama.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtArama.requestFocus();
                txtArama.selectAll();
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

        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {
                    Toast.makeText(ActivityTopluEtiketBas.this, "Arama kelime giriniz...", Toast.LENGTH_SHORT).show();
                    return;
                }

                String aramaTip = "b";
                if (chkIceren.isChecked())
                    aramaTip = "i";

                List<StokEksikListesiView> search = proRepo.getStokEksikArama(txtArama.getText().toString(), aramaTip);

                if (search.size() == 0) {
                    Toast.makeText(ActivityTopluEtiketBas.this, txtArama.getText().toString() + " nolu barkod bulunamadı!", Toast.LENGTH_SHORT).show();
                    HelpersRepository.beeep(activity);
                    return;
                }

                if (search.size() == 1) {
                    for (StokEksikListesiView ss :
                            search) {
                        ss.setMiktar(0);
                        _list.add(0, ss);
                    }

                    EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, false, false, false);
                    exampleRecyclerView.setAdapter(adaptor);
                    adaptor.notifyDataSetChanged();
                    txtArama.performClick();
                    return;
                }

                if (search == null) {
                    Toast.makeText(ActivityTopluEtiketBas.this, "Bulunamadı!!!", Toast.LENGTH_SHORT).show();
                    HelpersRepository.beeep(activity);
                    return;
                }

                if (search.size() == 0) {
                    Toast.makeText(ActivityTopluEtiketBas.this, "Bulunamadı!!!", Toast.LENGTH_SHORT).show();
                    HelpersRepository.beeep(activity);
                    return;
                }

                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                Button btnTamam = (Button) dialog.findViewById(R.id.btnTamam);
                btnTamam.setVisibility(View.VISIBLE);
                exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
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
                                ss.setMiktar(0);
                                _list.add(0, ss);
                            }
                        }

                        dialog.dismiss();
                        EksikListesiAdapter adaptor = new EksikListesiAdapter(activity, _list, context, false, false, false);
                        exampleRecyclerView.setAdapter(adaptor);
                        txtArama.setText("");
                    }
                });


                dialog.show();

            }
        });

        btnEtiketBas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (HelpersRepository.isEmptyString(txtMiktar.getText().toString())) {
                    txtMiktar.setError("Miktar giriniz.!");
                    return;
                }


                if (HelpersRepository.isEmptyString(dizayn.getText().toString()) && !chkPetkomYaz.isChecked()) {
                    Toast.makeText(ActivityTopluEtiketBas.this, "Dizayn seçiniz...!", Toast.LENGTH_SHORT).show();
                    return;
                }


                List<StokFiyat> _fiyats = new ArrayList<>();
                UpdateFiyatView fiyat = new UpdateFiyatView();
                fiyat.setEtiketBas(true);
                fiyat.setPetkom_yaz(chkPetkomYaz.isChecked());
                fiyat.setDizaynAdi(dizayn.getText().toString());
                fiyat.setKuladi("MOBIL");
                if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString()))
                    fiyat.setEtiket_miktar(Integer.valueOf(txtMiktar.getText().toString()));
                else
                    fiyat.setEtiket_miktar(0);

                for (StokEksikListesiView ss :
                        _list) {
                    StokFiyat fiyats = new StokFiyat();
                    fiyats.setStok_fiyati1(0);
                    fiyats.setStok_kod(ss.getStok_kod());
                    fiyats.setStok_recno(ss.getStok_recno());
                    fiyats.setMiktar(ss.getMiktar());
                    if (ss.getMiktar() > 0)
                        fiyat.setEtiket_miktar(0);

                    _fiyats.add(fiyats);
                }
                fiyat.setFiyatList(_fiyats);
                Gson gson = new Gson();
                String json = gson.toJson(fiyat);
                ApiResult result = stokRepo.postTopluFiyat(fiyat);
                if (result == null) {
                    Toast.makeText(ActivityTopluEtiketBas.this, "Sistemsel Hata!!", Toast.LENGTH_SHORT).show();
                    return;
                }
                Toast.makeText(ActivityTopluEtiketBas.this, result.getErrorMessage(), Toast.LENGTH_SHORT).show();
                _list.clear();
                Intent intent = getIntent();
                activity.finish();
                startActivity(intent);
            }
        });

        btnBarkodOkut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "ActivityTopluEtiketBas";
                dialogFragment.show(getSupportFragmentManager(), "dialog");
            }
        });

        ArrayList<String> customerList = getCDizaynList();

        //Create adapter
        ArrayAdapter<String> adapter2 = new ArrayAdapter<>(activity, android.R.layout.simple_spinner_item, customerList);

        //Set adapter
        dizayn.setAdapter(adapter2);

        adaptor = new EksikListesiAdapter(activity, _list, context, false, false, false);
        exampleRecyclerView.setAdapter(adaptor);

        Kullanicilar kullanici = HelpersRepository.isLogin();
        if (kullanici != null) {
            if (kullanici.getYetki() == 2) {
                dizayn.setText(kullanici.getDizayn());
                dizayn.setEnabled(false);
            }
        }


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


     /*   if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {
            Toast.makeText(activity, "Arama kelime giriniz...", Toast.LENGTH_SHORT).show();
            return;
        }
*/

        String aramaTip = "b";
        if (chkIceren.isChecked())
            aramaTip = "i";
        List<StokEksikListesiView> search = proRepo.getStokEksikArama(resultData, aramaTip);

        if (search.size() == 1) {
            for (StokEksikListesiView ss :
                    search) {
                _list.add(0, ss);
            }


            adaptor.notifyDataSetChanged();
            txtArama.setText("");
            btnBarkodOkut.performClick();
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
                        _list.add(ss);
                    }
                }

                dialog.dismiss();
                adaptor.notifyDataSetChanged();
                txtArama.setText("");
            }
        });


        dialog.show();

    }

    public static void sendDataV2(String resultData, int miktar) {


     /*   if (HelpersRepository.isEmptyString(txtArama.getText().toString())) {
            Toast.makeText(activity, "Arama kelime giriniz...", Toast.LENGTH_SHORT).show();
            return;
        }
*/

        String aramaTip = "b";
        proRepo = new StokEksikRepository();
        List<StokEksikListesiView> search = proRepo.getStokEksikArama(resultData, aramaTip);

        if (search.size() == 1) {
            for (StokEksikListesiView ss :
                    search) {
                ss.setMiktar(miktar);
                _list.add(ss);
            }
            return;
        }


    }

    public static void sendDataV2(List<StokEksikListesiView> list) {

        _list = new ArrayList<>();

        for (StokEksikListesiView ss :
                list) {
            sendDataV2(ss.getStok_barkod1(), ss.getMiktar());

        }

    }
}