package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;

import com.example.petkommobilapp.ActivityPiyasaHareket;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.PiyasaRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.PetkomStokHareket;
import com.example.petkommobilapp.VIEW.PiyasaListView;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class PiyasaListAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<PiyasaListView> list;
    Activity activity;
    Context context;
    static boolean _edit, _miktar;
    PiyasaRepository piyasaRepo;

    public PiyasaListAdapter(Activity activity, List<PiyasaListView> mlist, Context mContext) {
        layoutInflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        list = mlist;
        this.activity = activity;
        piyasaRepo = new PiyasaRepository();

    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int i) {
        return list.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        final View satirView;
        satirView = layoutInflater.inflate(R.layout.custom_piyasa_list_adapter, null);

        TextView txtTarih = (TextView) satirView.findViewById(R.id.txtTarih);
        TextView txtTutar = (TextView) satirView.findViewById(R.id.txtTutar);
        TextView txtEFT = (TextView) satirView.findViewById(R.id.txtEFT);
        TextView txtOdenen = (TextView) satirView.findViewById(R.id.txtOdenen);
        TextView txtAlinan = (TextView) satirView.findViewById(R.id.txtAlinan);
        TextView txtZiyaret = (TextView) satirView.findViewById(R.id.txtZiyaret);
        TextView txtKalan = (TextView) satirView.findViewById(R.id.txtKalan);
        Button btnSil = (Button) satirView.findViewById(R.id.btnSil);
        Button btnDuzenle = (Button) satirView.findViewById(R.id.btnEdit);

        txtZiyaret.setVisibility(View.GONE);

        PiyasaListView cari = list.get(i);
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault());

        // Set maximum and minimum fraction digits to 2
        currencyFormat.setMinimumFractionDigits(2);
        currencyFormat.setMaximumFractionDigits(2);

        String tutar = currencyFormat.format(cari.getTutar());
        String odenen = currencyFormat.format(cari.getOdenen());
        String alinan = currencyFormat.format(cari.getAlinan());
        String kalan = currencyFormat.format(cari.getKalan());
        String eft = currencyFormat.format(cari.getEft());

        txtTarih.setText(String.valueOf(cari.getTarih()));
        txtTutar.setText("GİRİŞ TUTARI: " + tutar);
        txtEFT.setText("EFT ÖDENEN: " + eft);
        txtOdenen.setText("NAKİT ÖDENEN: " + odenen);
        txtAlinan.setText("ALINAN MAL: " + alinan);
        txtZiyaret.setText("ZİYARET EDİLEN FİRMA SAYISI: " + String.valueOf(cari.getZiyaret()));
        txtKalan.setText("KALAN: " + kalan);


        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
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

                                sweetAlertDialog.cancel();


                                Api2Result result = piyasaRepo.remove(cari.getTarih());
                                if (result.getStatus().equals("success")) {
                                    new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                            .setTitleText("İşlem")
                                            .setContentText("İşlem tamamlandı")
                                            .setConfirmText("Tamam")
                                            .showCancelButton(false)
                                            .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                                @Override
                                                public void onClick(SweetAlertDialog sweetAlertDialog) {
                                                    sweetAlertDialog.cancel();
                                                    list.remove(cari);
                                                    notifyDataSetChanged();
                                                }
                                            })
                                            .show();


                                    return;
                                }


                                new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                                        .setTitleText("Hata!")
                                        .setContentText(result.getMessage())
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
                        })
                        .show();

            }
        });

        btnDuzenle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                ActivityPiyasaHareket.send(cari);
                Intent intent = new Intent(activity, ActivityPiyasaHareket.class);
                activity.startActivity(intent);

            }
        });

        return satirView;
    }
}
