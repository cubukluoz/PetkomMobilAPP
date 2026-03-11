package com.example.petkommobilapp;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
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
import com.example.petkommobilapp.DATA.CARI_HAREKET;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.KasaRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.PetkomCariViewList;
import com.example.petkommobilapp.VIEW.TahsilatTediyeView;
import com.google.gson.Gson;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityPetkomBorcAlacak extends AppCompatActivity {

    static EditText txtBorc, txtAlacak, txtAciklama;
    static TextView txtSonBakiye, txtAlinmasiGereken;
    static BorcAlacakListesidapter adaptor;
    static List<CARI_HAREKET> cari_hareketList;
    static CARI_HAREKET _hareket;
    static PetkomCariViewList petkomCariModel;
    static CariRepository cariRepo;
    static KasaRepository kasaRepo;

    static ListView listView;
    static Double borc = 0.0;
    static Double alacak = 0.0;
    static ImageView imageView;
    static Activity activity;

    public ActivityPetkomBorcAlacak() {
        cariRepo = new CariRepository();
        kasaRepo = new KasaRepository();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_petkom_borc_alacak);

        activity = this;

        borc = 0.0;
        alacak = 0.0;

        imageView = (ImageView) findViewById(R.id.image_view);
        TextView txtAdSoyad = (TextView) findViewById(R.id.txtAdSoyad);
        txtSonBakiye = (TextView) findViewById(R.id.txtSonBakiye);
        txtBorc = (EditText) findViewById(R.id.txtBorc);
        txtAlacak = (EditText) findViewById(R.id.txtAlacak);
        txtAciklama = (EditText) findViewById(R.id.txtAciklama);
        txtAlinmasiGereken = (TextView) findViewById(R.id.txtAlinmasiGereken);
        listView = (ListView) findViewById(R.id.list_item);
        Button btnKaydet = (Button) findViewById(R.id.btnKaydet);
        Button btnExcel = (Button) findViewById(R.id.btnExcel);
        Button btnPDF = (Button) findViewById(R.id.btnPDF);

        txtSonBakiye.setText("");

        if (petkomCariModel != null) {
            txtAdSoyad.setText(petkomCariModel.getCari_unvan1().trim());
        }

        cari_hareketList = cariRepo.getCariHareket(String.valueOf(petkomCariModel.getCari_recno()));
        adaptor = new BorcAlacakListesidapter(ActivityPetkomBorcAlacak.this, cari_hareketList, petkomCariModel);
        listView.setAdapter(adaptor);


        for (CARI_HAREKET cc : cari_hareketList) {
            borc += cc.getChk_borc();
            alacak += cc.getChk_alacak();
        }

        Double sonBakiye = borc - alacak;

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault());

        // Set maximum and minimum fraction digits to 2
        currencyFormat.setMinimumFractionDigits(2);
        currencyFormat.setMaximumFractionDigits(2);
        String formatborc = currencyFormat.format(sonBakiye);
        if (petkomCariModel.getPetkom_cari() != null) {
            String alinmasiGereken = currencyFormat.format(petkomCariModel.getPetkom_cari().getAylik_odeme_tutari());
            txtAlinmasiGereken.setText("Aylık Ödenmesi Gereken: " + alinmasiGereken);
        }

        txtSonBakiye.setText(formatborc);
        if (sonBakiye < 0) {
            txtSonBakiye.setTextColor(Color.RED);
        } else {

            txtSonBakiye.setTextColor(Color.BLACK);
            txtSonBakiye.setText("+" + formatborc);
        }

        imageView.setVisibility(View.GONE);
        listView.setVisibility(View.VISIBLE);
        adaptor = new BorcAlacakListesidapter(ActivityPetkomBorcAlacak.this, cari_hareketList, petkomCariModel);
        listView.setAdapter(adaptor);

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
                    Toast.makeText(ActivityPetkomBorcAlacak.this, "Rakam giriniz", Toast.LENGTH_SHORT).show();
                    return;
                }

                TahsilatTediyeView model = new TahsilatTediyeView();
                if (!HelpersRepository.isEmptyString(txtAlacak.getText().toString())) {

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
                    model.setTutar(Double.valueOf(txtAlacak.getText().toString()));
                    String json = new Gson().toJson(model);
                    Api2Result result = kasaRepo.post(model);
                    if (result == null) {
                        Toast.makeText(ActivityPetkomBorcAlacak.this, "Bilinmeyen Hata!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (result.getStatus().equals("success")) {
                        Toast.makeText(ActivityPetkomBorcAlacak.this, "işlem tamamlandı", Toast.LENGTH_SHORT).show();
                        txtBorc.setText("");
                        txtAlacak.setText("");
                        txtAciklama.setText("");
                    }
                }

                if (!HelpersRepository.isEmptyString(txtBorc.getText().toString())) {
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
                    model.setTutar(Double.valueOf(txtBorc.getText().toString()));

                    Api2Result result = kasaRepo.post(model);
                    if (result == null) {
                        Toast.makeText(ActivityPetkomBorcAlacak.this, "Bilinmeyen Hata!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (result.getStatus().equals("success")) {
                        Toast.makeText(ActivityPetkomBorcAlacak.this, "işlem tamamlandı", Toast.LENGTH_SHORT).show();
                        txtBorc.setText("");
                        txtAlacak.setText("");
                        txtAciklama.setText("");
                    }
                }

                LoadData();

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


    public static void SendData(PetkomCariViewList _petkomCariModel) {
        petkomCariModel = _petkomCariModel;
    }

    public static void LoadData() {
        cari_hareketList = cariRepo.getCariHareket(String.valueOf(petkomCariModel.getCari_recno()));

        _hareket = null;
        if (cari_hareketList.size() > 0) {
            imageView.setVisibility(View.GONE);
            listView.setVisibility(View.VISIBLE);
        }
        adaptor = new BorcAlacakListesidapter(activity, cari_hareketList, petkomCariModel);
        listView.setAdapter(adaptor);

        borc = 0.0;
        alacak = 0.0;

        for (CARI_HAREKET cc : cari_hareketList) {
            borc += cc.getChk_borc();
            alacak += cc.getChk_alacak();
        }

        Double sonBakiye = borc - alacak;

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault());

        // Set maximum and minimum fraction digits to 2
        currencyFormat.setMinimumFractionDigits(2);
        currencyFormat.setMaximumFractionDigits(2);
        String formatborc = currencyFormat.format(sonBakiye);
        txtSonBakiye.setText("");


        if (sonBakiye < 0) {
            txtSonBakiye.setTextColor(Color.RED);
            txtSonBakiye.setText(formatborc);
        } else {

            txtSonBakiye.setTextColor(Color.BLACK);
            txtSonBakiye.setText("+" + formatborc);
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
}