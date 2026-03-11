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
import com.example.petkommobilapp.VIEW.FaturaHareketView;

import java.util.List;

public class PcPOSListAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<FaturaHareketView> list;
    Activity activity;
    Context context;


    public PcPOSListAdapter(Activity activity, List<FaturaHareketView> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_pcpos_list_adapter, null);

        TextView txtUrunAdi = (TextView) satirView.findViewById(R.id.txtUrunAdi);
        TextView txtMiktar = (TextView) satirView.findViewById(R.id.txtMiktar);
        TextView txtSatis = (TextView) satirView.findViewById(R.id.txtSatisFiyat);
        TextView txtIskonto = (TextView) satirView.findViewById(R.id.txtIskontoYuzde);
        TextView txtToplam = (TextView) satirView.findViewById(R.id.txtToplam);

        FaturaHareketView cari = list.get(i);


        String satisfiyat = String.format("%.2f", cari.getFth_fiyati());
        String toplamFiyat = String.format("%.2f", cari.getFth_tutari2());


        if (cari.getFth_iskonto1() != 0) {
            String yuzdeIskonto = String.valueOf(cari.getFth_iskonto1());
            txtIskonto.setText(yuzdeIskonto);
        }


        txtUrunAdi.setText(cari.getFth_stokcinsi().trim());
        txtMiktar.setText(String.valueOf(cari.getFth_miktar()));
        txtSatis.setText(satisfiyat);

        txtToplam.setText(toplamFiyat);
        return satirView;
    }
}
