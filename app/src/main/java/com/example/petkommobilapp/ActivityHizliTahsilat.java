package com.example.petkommobilapp;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.petkommobilapp.ADAPTER.BorcAlacakListesidapter;
import com.example.petkommobilapp.ADAPTER.BorcAlacakListesidapter2;
import com.example.petkommobilapp.ADAPTER.CariListesiAdapter;
import com.example.petkommobilapp.DATA.CARI_HAREKET;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.KasaRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.PetkomCariViewList;
import com.example.petkommobilapp.VIEW.TahsilatTediyeView;
import com.google.gson.Gson;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ActivityHizliTahsilat extends AppCompatActivity {

    static EditText txtBorc, txtAlacak, txtAciklama, txtArama;
    static TextView txtSonBakiye, txtAdSoyad;
    static BorcAlacakListesidapter2 adaptor;
    static List<CARI_HAREKET> cari_hareketList;
    static CARI_HAREKET _hareket;
    static PetkomCariViewList petkomCariModel;
    static CariRepository cariRepo;
    static KasaRepository kasaRepo;

    public static int _ac;

    static ListView listView;
    static Double borc = 0.0;
    static Double alacak = 0.0;
    static ImageView imageView;
    static Activity activity;

    static String ozel_kod = "";

    @Override
    public void onBackPressed() {
        petkomCariModel = null;
        ozel_kod = "";
        super.onBackPressed();
    }

    public ActivityHizliTahsilat() {
        cariRepo = new CariRepository();
        kasaRepo = new KasaRepository();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_hizli_tahsilat);

        activity = this;
        imageView = (ImageView) findViewById(R.id.image_view);
        txtAdSoyad = (TextView) findViewById(R.id.txtAdSoyad);
        txtSonBakiye = (TextView) findViewById(R.id.txtSonBakiye);
        txtSonBakiye = (TextView) findViewById(R.id.txtSonBakiye);
        txtBorc = (EditText) findViewById(R.id.txtBorc);
        txtAlacak = (EditText) findViewById(R.id.txtAlacak);
        txtAciklama = (EditText) findViewById(R.id.txtAciklama);
        txtArama = (EditText) findViewById(R.id.txtCariAdi);
        listView = (ListView) findViewById(R.id.list_item);
        Button btnKaydet = (Button) findViewById(R.id.btnKaydet);
        Button btnExcel = (Button) findViewById(R.id.btnExcel);
        Button btnPDF = (Button) findViewById(R.id.btnPDF);
        Button btnCariSec = (Button) findViewById(R.id.btnCariSec);

        txtSonBakiye.setText("");


        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                LinearLayout ln = (LinearLayout) view.findViewById(R.id.lnButton);
                if (ln.getVisibility() == View.GONE)
                    ln.setVisibility(View.VISIBLE);
                else
                    ln.setVisibility(View.GONE);

            }
        });


        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (HelpersRepository.isEmptyString(txtBorc.getText().toString()) && HelpersRepository.isEmptyString(txtAlacak.getText().toString())) {
                    Toast.makeText(ActivityHizliTahsilat.this, "Rakam giriniz", Toast.LENGTH_SHORT).show();
                    return;
                }

                TahsilatTediyeView model = new TahsilatTediyeView();
                if (!HelpersRepository.isEmptyString(txtBorc.getText().toString())) {

                    if (_hareket != null)
                        model.setChK_recno(_hareket.getChk_recno());

                    model.setTip("TAH");
                    model.setOdeme_tip("TAH");
                    model.setAciklama(txtAciklama.getText().toString());
                    model.setBelgeno("");
                    model.setKasa_adi("MERKEZ");
                    model.setKasa_kodu("001");
                    model.setBanka_adi("");
                    model.setBanka_kodu("");
                    model.setCari_kod(petkomCariModel.getCari_kod());
                    model.setCari_recno(petkomCariModel.getCari_recno());
                    model.setCari_unvan(petkomCariModel.getCari_unvan1());
                    model.setDepo_adi("MERKEZ");
                    model.setDepo_kod("001");
                    model.setKullanici_ad("MOB");
                    model.setKullanici_kod("MOB");
                    model.setPlasiyer_adi("");
                    model.setPlasiyer_kod("");
                    model.setOzel_kod(ozel_kod);
                    model.setTutar(Double.valueOf(txtBorc.getText().toString()));
                    String json = new Gson().toJson(model);
                    Api2Result result = kasaRepo.post(model);
                    if (result == null) {
                        Toast.makeText(ActivityHizliTahsilat.this, "Bilinmeyen Hata!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (result.getStatus().equals("success")) {
                        Toast.makeText(ActivityHizliTahsilat.this, "işlem tamamlandı", Toast.LENGTH_SHORT).show();
                        txtBorc.setText("");
                        txtAlacak.setText("");
                        txtAciklama.setText("");
                    }
                }

                if (!HelpersRepository.isEmptyString(txtAlacak.getText().toString())) {
                    if (_hareket != null)
                        model.setChK_recno(_hareket.getChk_recno());

                    model.setTip("TED");
                    model.setOdeme_tip("TED");
                    model.setAciklama(txtAciklama.getText().toString());
                    model.setBelgeno("");
                    model.setKasa_adi("MERKEZ");
                    model.setKasa_kodu("001");
                    model.setBanka_adi("");
                    model.setBanka_kodu("");
                    model.setCari_kod(petkomCariModel.getCari_kod());
                    model.setCari_recno(petkomCariModel.getCari_recno());
                    model.setCari_unvan(petkomCariModel.getCari_unvan1());
                    model.setDepo_adi("MERKEZ");
                    model.setDepo_kod("001");
                    model.setKullanici_ad("MOB");
                    model.setKullanici_kod("MOB");
                    model.setPlasiyer_adi("");
                    model.setPlasiyer_kod("");
                    model.setTutar(Double.valueOf(txtAlacak.getText().toString()));
                    model.setOzel_kod(ozel_kod);
                    Api2Result result = kasaRepo.post(model);
                    if (result == null) {
                        Toast.makeText(ActivityHizliTahsilat.this, "Bilinmeyen Hata!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (result.getStatus().equals("success")) {
                        Toast.makeText(ActivityHizliTahsilat.this, "işlem tamamlandı", Toast.LENGTH_SHORT).show();
                        txtBorc.setText("");
                        txtAlacak.setText("");
                        txtAciklama.setText("");
                        //petkomCariModel = null;
                    }
                }

                LoadData(petkomCariModel);

            }
        });

        btnExcel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String value = cariRepo.getCariExport(petkomCariModel.getCari_recno(), "excel");
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));
                // start activity
                activity.startActivity(intent);
            }
        });

        btnPDF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String value = cariRepo.getCariExport(petkomCariModel.getCari_recno(), "pdf");
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));
                // start activity
                activity.startActivity(intent);
            }
        });

        btnCariSec.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<CARI_HESAPLAR> _carilist = cariRepo.getCariListesiByCariUnvan(txtArama.getText().toString(), "");
                final List<CARI_HESAPLAR>[] cariHesaplars = new List[]{new ArrayList<>()};

                if (_carilist == null) {
                    Toast.makeText(ActivityHizliTahsilat.this, "Cari bulunamadı...!", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (_carilist.size() == 0) {
                    Toast.makeText(ActivityHizliTahsilat.this, "Cari bulunamadı...!", Toast.LENGTH_SHORT).show();
                    return;
                }

                final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog.setContentView(R.layout.custom_dailog_stok_listesi);

                Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
                EditText txtarama = (EditText) dialog.findViewById(R.id.txtAramad);

                ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
                CariListesiAdapter adaptor = new CariListesiAdapter(activity, _carilist, getApplicationContext());
                exampleRecyclerView2.setAdapter(adaptor);


                exampleRecyclerView2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
//                        CARI_HESAPLAR _views = _carilist.get(i);
//                        loadData(_views);

                        CARI_HESAPLAR _views = null;
                        if (cariHesaplars[0].size() != 0) {
                            _views = cariHesaplars[0].get(i);
                        } else {
                            _views = _carilist.get(i);
                        }
                        petkomCariModel = new PetkomCariViewList();
                        petkomCariModel.setCari_recno(_views.getCari_recno());
                        petkomCariModel.setCari_unvan1(_views.getCari_unvan1());
                        LoadData(petkomCariModel);

                        dialog.dismiss();
                    }
                });

                txtarama.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                        if (!HelpersRepository.isEmptyString(txtArama.getText().toString())) {
                            CariListesiAdapter adaptor = new CariListesiAdapter(activity, _carilist, getApplicationContext());
                            exampleRecyclerView2.setAdapter(adaptor);
                            cariHesaplars[0] = new ArrayList<>();
                            return;
                        }

                        cariHesaplars[0] = new ArrayList<>();
                        for (CARI_HESAPLAR ss :
                                _carilist) {

                            if ((ss.getCari_unvan1().toUpperCase())
                                    .contains(txtarama.getText().toString().toUpperCase())) {
                                cariHesaplars[0].add(ss);
                            }

                        }

                        CariListesiAdapter adaptor = new CariListesiAdapter(activity, cariHesaplars[0], getApplicationContext());
                        exampleRecyclerView2.setAdapter(adaptor);
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });


                btnKapat.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    }
                });


                txtarama.requestFocus();
                InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.showSoftInput(txtarama, InputMethodManager.SHOW_IMPLICIT);

                dialog.show();
            }
        });

        if (petkomCariModel != null) {
            LoadData(petkomCariModel);
        } else {
            btnCariSec.performClick();
        }


        if (cari_hareketList == null) {
            imageView.setVisibility(View.VISIBLE);
            listView.setVisibility(View.GONE);
            return;
        }
        if (cari_hareketList == null) {
            imageView.setVisibility(View.VISIBLE);
            listView.setVisibility(View.GONE);
            return;
        }
        if (cari_hareketList.size() == 0) {
            imageView.setVisibility(View.VISIBLE);
            listView.setVisibility(View.GONE);

            return;
        }


    }

    public static void LoadData(PetkomCariViewList _petkomCariModel) {

        if (petkomCariModel != null)
            cari_hareketList = cariRepo.getCariHareket(String.valueOf(petkomCariModel.getCari_recno()));
        else
            cari_hareketList = cariRepo.getCariHareket(String.valueOf(_petkomCariModel.getCari_recno()));


        _hareket = null;
        if (cari_hareketList.size() > 0) {
            imageView.setVisibility(View.GONE);
            listView.setVisibility(View.VISIBLE);
        }
        adaptor = new BorcAlacakListesidapter2(activity, cari_hareketList, petkomCariModel);
        listView.setAdapter(adaptor);


        if (petkomCariModel == null)
            petkomCariModel = _petkomCariModel;

        txtAdSoyad.setText(petkomCariModel.getCari_unvan1().trim());

        borc = 0.0;
        alacak = 0.0;

        for (CARI_HAREKET cc : cari_hareketList) {
            borc += cc.getChk_borc();
            alacak += cc.getChk_alacak();
        }

        Double sonBakiye = borc - alacak;
        if (sonBakiye < 0) {
            sonBakiye = sonBakiye * -1;
            txtSonBakiye.setTextColor(Color.BLACK);
            NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault());

            // Set maximum and minimum fraction digits to 2
            currencyFormat.setMinimumFractionDigits(2);
            currencyFormat.setMaximumFractionDigits(2);
            String formatborc = currencyFormat.format(sonBakiye);
            txtSonBakiye.setText("");
            txtSonBakiye.setText("+ " + formatborc);
        } else {
            txtSonBakiye.setTextColor(Color.RED);
            NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault());

            // Set maximum and minimum fraction digits to 2
            currencyFormat.setMinimumFractionDigits(2);
            currencyFormat.setMaximumFractionDigits(2);
            String formatborc = currencyFormat.format(sonBakiye);
            txtSonBakiye.setText("");
            txtSonBakiye.setText("- " + formatborc);
        }


    }

    public static void LoadForm(CARI_HAREKET hareket) {
        _hareket = hareket;
        if (_hareket.getChk_tip().equals("TAH"))
            txtBorc.setText(String.valueOf(_hareket.getChk_alacak()));
        else if (_hareket.getChk_tip().equals("TED"))
            txtAlacak.setText(String.valueOf(_hareket.getChk_borc()));

        txtAciklama.setText(_hareket.getChk_aciklama());
    }

    public static void cariAc() {
        _ac = 1;
        ozel_kod = "";
    }

    public static void setOzelKod(String ozelKod) {
        ozel_kod = ozelKod;
    }

    public static void SendData(PetkomCariViewList _petkomCariModel) {
        petkomCariModel = _petkomCariModel;
    }
}