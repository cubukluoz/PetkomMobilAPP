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
import com.example.petkommobilapp.VIEW.StokEksikEnvanterView;

import java.util.List;

public class StokEksikEnvanterListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<StokEksikEnvanterView> list;
    Activity activity;
    Context context;

    public StokEksikEnvanterListesiAdapter(Activity activity, List<StokEksikEnvanterView> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_stok_eksik_envanter_list_adapter, null);

        TextView txtStokKod = (TextView) satirView.findViewById(R.id.txtStokKod);
        TextView txtStokCinsi = (TextView) satirView.findViewById(R.id.txtStokCinsi);
        TextView txtBarkod = (TextView) satirView.findViewById(R.id.txtBarkod);
        TextView txtAlis = (TextView) satirView.findViewById(R.id.txtAlis);
        TextView txtSonAlinanMiktar = (TextView) satirView.findViewById(R.id.txtSonAlinanMiktar);
        TextView txtToplamAlinanMiktar = (TextView) satirView.findViewById(R.id.txtToplamAlinanMiktar);
        TextView txtBakiye = (TextView) satirView.findViewById(R.id.txtBakiye);

        StokEksikEnvanterView cari = list.get(i);

        txtStokCinsi.setText(cari.getStok_cinsi1());
        txtStokKod.setText(cari.getStok_kod());
        txtBarkod.setText(cari.getStok_barkod1());
        txtAlis.setText("Alış Fiyat:" + String.valueOf(cari.getStok_alis()) + " TL");
        txtSonAlinanMiktar.setText("Son Alınan Miktar :" + cari.getSon_alinan_miktar());
        txtToplamAlinanMiktar.setText("Toplam Alınan Miktar :" + cari.getToplam_alinan_miktar());
        txtBakiye.setText("Bakiye :" + cari.getStok_bakiye());

        return satirView;
    }
}
