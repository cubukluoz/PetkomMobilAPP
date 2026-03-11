package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.DATA.RENKLER;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;

import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class StokReyonTanimlaAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<StokEksikListesiView> list;
    Activity activity;
    Context context;
    static boolean _edit, _miktar, _fiyat;
    List<RENKLER> _renkListesi = null;

    public StokReyonTanimlaAdapter(Activity activity, List<StokEksikListesiView> mlist, Context mContext, boolean edit, boolean miktar, boolean fiyat) {
        layoutInflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        list = mlist;
        this.activity = activity;
        _edit = edit;
        _miktar = miktar;
        _fiyat = fiyat;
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
        satirView = layoutInflater.inflate(R.layout.custom_stok_reyon_tanimlama_adapter, null);

        TextView txtStokCinsi = (TextView) satirView.findViewById(R.id.txtStokCinsi);
        TextView txtStokKod = (TextView) satirView.findViewById(R.id.txtStokKod);
        TextView txtStokBarkod = (TextView) satirView.findViewById(R.id.txtBarkodR);
        TextView txtReyon = (TextView) satirView.findViewById(R.id.txtReyon);
        TextView txtAltReyon = (TextView) satirView.findViewById(R.id.txtAltReyon);
        Button btnSil = (Button) satirView.findViewById(R.id.btnSil);

        StokEksikListesiView cari = list.get(i);
        txtStokCinsi.setText(cari.getStok_cinsi1());
        txtStokBarkod.setText(cari.getStok_barkod1());
        txtStokKod.setText(cari.getStok_kod());
        txtReyon.setText(cari.getReyon() + " > " + cari.getAlt_reyon()+ " > " + cari.getAlt_reyon2()+ " > " + cari.getAlt_reyon3());
        txtAltReyon.setText(cari.getAlt_reyon());


        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("silmek istediğinizden emin misiniz?")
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
                                list.remove(i);
                                notifyDataSetChanged();
                            }
                        })
                        .show();

            }
        });
        return satirView;
    }
}
