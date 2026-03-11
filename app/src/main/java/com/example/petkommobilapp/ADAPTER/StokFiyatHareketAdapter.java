package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.DATA.FIY_DEGISIMLERI;
import com.example.petkommobilapp.R;

import java.util.List;

public class StokFiyatHareketAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<FIY_DEGISIMLERI> list;
    Activity activity;
    Context context;
    static boolean _edit, _miktar;

    public StokFiyatHareketAdapter(Activity activity, List<FIY_DEGISIMLERI> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_fiyat_hareket_list_adapter, null);

        TextView txtTarih = (TextView) satirView.findViewById(R.id.txtTarih);
        TextView txtKod = (TextView) satirView.findViewById(R.id.txtDepoKodu);
        TextView txtKullaniciAdi = (TextView) satirView.findViewById(R.id.txtKullaniciAdi);
        TextView txtFiyat = (TextView) satirView.findViewById(R.id.txtFiyat);

        FIY_DEGISIMLERI cari = list.get(i);

        txtTarih.setText(String.valueOf(cari.getFiydeg_tarih()));
        txtKod.setText(String.valueOf(cari.getFiydeg_depokodu()));
        txtKullaniciAdi.setText(String.valueOf(cari.getFiydeg_kuladi()));
        txtFiyat.setText("Fiyat: "+String.valueOf(cari.getFiydeg_satis()));

        return satirView;
    }
}
