package com.example.petkommobilapp.ADAPTER;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.petkommobilapp.ActivityHizliTahsilat;
import com.example.petkommobilapp.ActivityPetkomBorcAlacak;
import com.example.petkommobilapp.DATA.CARI_HAREKET;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.KasaRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.PetkomCariViewList;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class BorcAlacakListesidapter2 extends BaseAdapter {

    LayoutInflater layoutInflater;
    List<CARI_HAREKET> list;
    Activity activity;
    Context context;
    PetkomCariViewList petkomCariModel;

    public BorcAlacakListesidapter2(Activity activity, List<CARI_HAREKET> mlist, PetkomCariViewList _petkomCariModel) {
        layoutInflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        list = mlist;
        this.activity = activity;
        petkomCariModel = _petkomCariModel;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @SuppressLint({"ViewHolder", "SetTextI18n"})
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        final View satirView;
        satirView = layoutInflater.inflate(R.layout.custom_list_borc_alacak, null);

        context = activity.getApplicationContext();
        CARI_HAREKET cari = list.get(position);

        TextView txtTip, txtAciklama, txtTarih, txtTutar, txtBakiye;

        Button btnSil = (Button) satirView.findViewById(R.id.btnSil);
        Button btnDuzenle = (Button) satirView.findViewById(R.id.btnDuzenle);


        txtTarih = (TextView) satirView.findViewById(R.id.txtTarih);
        txtTutar = (TextView) satirView.findViewById(R.id.txtTutar);
        txtTip = (TextView) satirView.findViewById(R.id.txtTip);
        txtAciklama = (TextView) satirView.findViewById(R.id.txtAciklama);
        txtBakiye = (TextView) satirView.findViewById(R.id.txtBorcAlacak);

        txtTarih.setText(cari.getChk_tarih_str());

        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (!cari.getChk_tip().equals("TAH") && !cari.getChk_tip().equals("TED")) {
                    Toast.makeText(activity, "Sadece nakit tahsilat veya nakit tediye silebilirsiniz!", Toast.LENGTH_SHORT).show();

                    return;
                }

                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("Silmek istediğinizden emin misiniz?")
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
                                KasaRepository kasaRepo = new KasaRepository();
                                Api2Result result = kasaRepo.remove(String.valueOf(cari.getChk_recno()));
                                if (result == null) {
                                    Toast.makeText(activity, "Bilinmeyen Hata!", Toast.LENGTH_SHORT).show();
                                    return;
                                }
                                sweetAlertDialog.cancel();
                                Toast.makeText(activity, "Tamamlandı", Toast.LENGTH_SHORT).show();
                                ActivityHizliTahsilat.LoadData(petkomCariModel);
                            }
                        })
                        .show();
            }
        });
        btnDuzenle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                ActivityHizliTahsilat.LoadForm(cari);
            }
        });


        txtAciklama.setText(cari.getChk_aciklama());

        txtTarih.setText(cari.getChk_tarih_str());
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault());

        // Set maximum and minimum fraction digits to 2
        currencyFormat.setMinimumFractionDigits(2);
        currencyFormat.setMaximumFractionDigits(2);

        // Format the amount


        if (cari.getChk_borc() > 0) {
            String formatborc = currencyFormat.format(cari.getChk_borc());
            txtBakiye.setText("- " + formatborc);

            if (cari.getChk_tip().trim().equals("TAH"))
                txtTip.setText("ALINAN MAL");
            else if (cari.getChk_tip().trim().equals("TED"))
                txtTip.setText("ALINAN MAL");
            else if (cari.getChk_tip().trim().equals("ALS"))
                txtTip.setText("ALIŞ FATURASI");
            else if (cari.getChk_tip().trim().equals("TSA"))
                txtTip.setText("TOPTAN SATIŞ FATURASI");
            else if (cari.getChk_tip().trim().equals("PSA"))
                txtTip.setText("PERAKENDE SATIŞ FATURASI");
            else if (cari.getChk_tip().trim().equals("KRG"))
                txtTip.setText("KREDİ KARTI GİRİŞ");
            else if (cari.getChk_tip().trim().equals("KRC"))
                txtTip.setText("KREDİ KARTI ÇIKIŞ");
            else
                txtTip.setText(cari.getChk_aciklama());

            txtTip.setTextColor(Color.RED);
            txtBakiye.setTextColor(Color.RED);
            txtTarih.setTextColor(Color.RED);
            txtAciklama.setTextColor(Color.RED);
            Drawable drawableEnd = activity.getResources().getDrawable(R.drawable.ic_baseline_delete_24, null);
            btnSil.setCompoundDrawablesWithIntrinsicBounds(null, null, drawableEnd, null);

            Drawable drawableEndDuzenle = activity.getResources().getDrawable(R.drawable.ic_baseline_delete_24, null);
            btnDuzenle.setCompoundDrawablesWithIntrinsicBounds(null, null, drawableEndDuzenle, null);

        }

        if (cari.getChk_alacak() > 0) {
            String formatalacak = currencyFormat.format(cari.getChk_alacak());
            txtBakiye.setText("+ " + formatalacak);

            if (cari.getChk_tip().trim().equals("TAH"))
                txtTip.setText("NAKİT VERİLEN");
            else if (cari.getChk_tip().trim().equals("TED"))
                txtTip.setText("ALINAN MAL");
            else if (cari.getChk_tip().trim().equals("ALS"))
                txtTip.setText("ALIŞ FATURASI");
            else if (cari.getChk_tip().trim().equals("TSA"))
                txtTip.setText("TOPTAN SATIŞ FATURASI");
            else if (cari.getChk_tip().trim().equals("PSA"))
                txtTip.setText("PERAKENDE SATIŞ FATURASI");
            else if (cari.getChk_tip().trim().equals("KRG"))
                txtTip.setText("KREDİ KARTI GİRİŞ");
            else if (cari.getChk_tip().trim().equals("KRC"))
                txtTip.setText("KREDİ KARTI ÇIKIŞ");
            else
                txtTip.setText(cari.getChk_aciklama());

            txtTip.setTextColor(Color.BLACK);
            txtTarih.setTextColor(Color.BLACK);
            txtBakiye.setTextColor(Color.BLACK);
            txtAciklama.setTextColor(Color.BLACK);

        }
        String formatBakiye = currencyFormat.format(cari.getChk_bakiye());
        txtTutar.setText(formatBakiye);
        txtAciklama.setText(cari.getChk_aciklama());
        if (cari.getChk_bakiye() < 0) {
            txtTutar.setTextColor(Color.BLACK);
        } else {

            txtTutar.setTextColor(Color.RED);
        }


        return satirView;
    }
}
