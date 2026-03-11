package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.drawerlayout.widget.DrawerLayout;

import com.example.petkommobilapp.ActivityUrunIade;
import com.example.petkommobilapp.ActivityUrunIadeList;
import com.example.petkommobilapp.DATA.STOK_IADE;
import com.example.petkommobilapp.DATA.STOK_IADE_KART;
import com.example.petkommobilapp.FRAGMENT.FisRepository;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokIadeRepository;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.SatisFaturaView;

import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class UrunIadeListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<STOK_IADE_KART> list;
    Activity activity;
    Context context;

    StokIadeRepository iadeRepo;

    public UrunIadeListesiAdapter(Activity activity, List<STOK_IADE_KART> mlist) {
        layoutInflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        list = mlist;
        this.activity = activity;
        iadeRepo = new StokIadeRepository();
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
        satirView = layoutInflater.inflate(R.layout.custom_urun_iade_list_adapter, null);

        TextView txtCariKod = (TextView) satirView.findViewById(R.id.txtCariKod);
        TextView txtCariUnvan = (TextView) satirView.findViewById(R.id.txtCariUnvan);
        TextView txtTarih = (TextView) satirView.findViewById(R.id.txtTarih);
        TextView txtDurum = (TextView) satirView.findViewById(R.id.txtDurum);
        Button btnExcel = (Button) satirView.findViewById(R.id.btnExcel);
        Button btnPDF = (Button) satirView.findViewById(R.id.btnPdf);
        Button btnDuzenle = (Button) satirView.findViewById(R.id.btnDuzenle);
        Button btnDelete = (Button) satirView.findViewById(R.id.btnSil);

        STOK_IADE_KART cari = list.get(i);

        txtCariKod.setText(cari.getCari_kod());
        txtCariUnvan.setText(cari.getCari_unvan());
        txtTarih.setText(cari.getKayit_zamani());

        if (cari.isTamamlandi()) {
            txtDurum.setText("TAMAMLANDI");
            txtDurum.setTextColor(Color.GREEN);
        } else {
            txtDurum.setText("BEKLENİYOR");
            txtDurum.setTextColor(Color.RED);
        }


        btnPDF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String value = iadeRepo.pdf(cari.getId(), cari.getCari_id());
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));
                // start activity
                activity.startActivity(intent);
            }
        });

        btnExcel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String value = iadeRepo.excel(cari.getId(), cari.getCari_id());

                // Create an Intent to open the browser
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));
                activity.startActivity(intent);
                // Check if there's a browser available and then start the intent

            }
        });

        btnDuzenle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                ActivityUrunIade.sendDataCKartId(cari.getId());
                Intent intent = new Intent(activity, ActivityUrunIade.class);
                activity.startActivity(intent);
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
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
                                Api2Result result = iadeRepo.removeHareket(cari.getId());
                                if (result.getStatus().equals("success")) {
                                    new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                            .setTitleText("İşlem")
                                            .setContentText("Kayıt tamamlandı")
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
                            }
                        })
                        .show();
            }
        });

        Kullanicilar _plasiyer = HelpersRepository.isLogin();

        if (_plasiyer != null) {
            if (_plasiyer.getYetki() == 2) {
                btnPDF.setVisibility(View.GONE);
                btnExcel.setVisibility(View.GONE);

            }

        }

        if (cari.getId() == 0) {
            btnPDF.setVisibility(View.GONE);
            btnExcel.setVisibility(View.GONE);
        }

        return satirView;
    }
}
