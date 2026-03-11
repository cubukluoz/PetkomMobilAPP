package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;


import androidx.drawerlayout.widget.DrawerLayout;

import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.DATA.TABLET_KATEGORI;
import com.example.petkommobilapp.R;

import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class TabletKategoriListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<TABLET_KATEGORI> list;
    Activity activity;


    public TabletKategoriListesiAdapter(Activity activity, List<TABLET_KATEGORI> mlist, Context mContext) {
        layoutInflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        list = mlist;
        this.activity = activity;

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
        satirView = layoutInflater.inflate(R.layout.custom_tablet_kategori_list_adapter, null);

        TextView txtid = (TextView) satirView.findViewById(R.id.txtPcTusSrRecno);
        TextView txtKategori = (TextView) satirView.findViewById(R.id.txtKategoriAd);

        TABLET_KATEGORI cari = list.get(i);
        txtid.setText(String.valueOf(cari.getId()));
        txtKategori.setText(cari.getAd());


        return satirView;
    }
}
