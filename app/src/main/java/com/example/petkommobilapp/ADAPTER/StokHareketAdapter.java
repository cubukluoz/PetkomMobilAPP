package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.R;
import com.example.petkommobilapp.VIEW.PetkomStokHareket;

import java.util.List;

public class StokHareketAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<PetkomStokHareket> list;
    Activity activity;
    Context context;
    static boolean _edit, _miktar;

    public StokHareketAdapter(Activity activity, List<PetkomStokHareket> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_stok_hareket_list_adapter, null);

        TextView txtTip = (TextView) satirView.findViewById(R.id.txtTip);
        TextView txtTarih = (TextView) satirView.findViewById(R.id.txtTarih);
        TextView txtCari = (TextView) satirView.findViewById(R.id.txtCari);
        TextView txtAciklama = (TextView) satirView.findViewById(R.id.txtAciklama);
        TextView txtBirim = (TextView) satirView.findViewById(R.id.txtBirim);
        TextView txtFiyat = (TextView) satirView.findViewById(R.id.txtFiyat);
        TextView txtMaliyet = (TextView) satirView.findViewById(R.id.txtMaliyet);
        TextView ToplamTutar = (TextView) satirView.findViewById(R.id.ToplamTutar);
        TextView txtGiren = (TextView) satirView.findViewById(R.id.txtGiren);
        TextView txtCikan = (TextView) satirView.findViewById(R.id.txtCikan);


        PetkomStokHareket cari = list.get(i);


        txtTip.setText(cari.getTip());
        txtTarih.setText(String.valueOf(cari.getTarih()));
        txtCari.setText(String.valueOf(cari.getCari_unvan()));
        txtAciklama.setText(String.valueOf(cari.getAciklama()));
        txtBirim.setText("Birim: "+String.valueOf(cari.getBirim()));
        txtFiyat.setText("Fiyat: "+String.valueOf(cari.getFiyat()));
        txtMaliyet.setText("Maliyet: "+String.valueOf(cari.getMaliyet()));
        ToplamTutar.setText("Tutar: "+String.valueOf(cari.getTutar()));
        txtGiren.setText("Giren: "+String.valueOf(cari.getGiren()));
        txtCikan.setText("Çıkan: "+String.valueOf(cari.getCikan()));


        return satirView;
    }
}
