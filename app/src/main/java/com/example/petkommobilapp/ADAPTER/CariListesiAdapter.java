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
import com.example.petkommobilapp.R;

import java.util.List;

public class CariListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<CARI_HESAPLAR> list;
    Activity activity;
    Context context;

    public CariListesiAdapter(Activity activity, List<CARI_HESAPLAR> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_cari_list_adapter, null);

        TextView txtStokCinsi = (TextView) satirView.findViewById(R.id.txtCariAdi);
        TextView txtStokKod = (TextView) satirView.findViewById(R.id.txtCariKod);
        TextView txtAciklama = (TextView) satirView.findViewById(R.id.txtAciklama);

        CARI_HESAPLAR cari = list.get(i);

        txtStokCinsi.setText(cari.getCari_unvan1());
        txtStokKod.setText(cari.getCari_kod());
        txtAciklama.setText(cari.getAciklama());

        return satirView;
    }
}
