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
import com.example.petkommobilapp.VIEW.UrunCiroSp;

import java.util.List;

public class UrunCiroSpdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<UrunCiroSp> list;
    Activity activity;
    Context context;


    public UrunCiroSpdapter(Activity activity, List<UrunCiroSp> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_urun_ciro_sp_list_adapter, null);

        TextView txtStokKodu = (TextView) satirView.findViewById(R.id.txtStokKodu);
        TextView txtStokAdi = (TextView) satirView.findViewById(R.id.txtStokAdi);
        TextView txtMiktar = (TextView) satirView.findViewById(R.id.txtMiktar);
        TextView txtCiro = (TextView) satirView.findViewById(R.id.txtCiro);

        UrunCiroSp cari = list.get(i);


        txtStokKodu.setText("Stok Kod :" + cari.getFth_stokkodu().trim());
        txtStokAdi.setText(cari.getFth_stokcinsi().trim());
        txtMiktar.setText("Miktar :" + String.valueOf(cari.getMiktar()));
        txtCiro.setText("Tutar :" + String.valueOf(cari.getTutar()));
        return satirView;
    }
}
