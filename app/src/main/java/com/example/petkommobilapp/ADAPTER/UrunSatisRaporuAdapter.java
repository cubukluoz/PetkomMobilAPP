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
import com.example.petkommobilapp.VIEW.UrunSatisRaporu;

import java.util.List;

public class UrunSatisRaporuAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<UrunSatisRaporu> list;
    Activity activity;
    Context context;


    public UrunSatisRaporuAdapter(Activity activity, List<UrunSatisRaporu> mlist, Context mContext) {
        layoutInflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        list = mlist;
        this.activity = activity;


    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public UrunSatisRaporu getItem(int i) {
        return list.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        final View satirView;
        satirView = layoutInflater.inflate(R.layout.custom_urun_satis_raporu_list_adapter, null);

        TextView txtTarih = (TextView) satirView.findViewById(R.id.txtTarih);
        TextView txtSaat = (TextView) satirView.findViewById(R.id.txtSaat);
        TextView txtStokKod = (TextView) satirView.findViewById(R.id.txtStokKod);
        TextView txtUrunAdi = (TextView) satirView.findViewById(R.id.txtUrunAdi);
        TextView txtReyon = (TextView) satirView.findViewById(R.id.txtReyon);
        TextView txtMiktar = (TextView) satirView.findViewById(R.id.txtMiktar);
        TextView txtToplam = (TextView) satirView.findViewById(R.id.txtSatis);
        TextView txtBarkod = (TextView) satirView.findViewById(R.id.txtBarkod);

        UrunSatisRaporu cari = list.get(i);

        try {
            String[] vs = cari.getTarih().split("T");
            txtTarih.setText(vs[0]);
            txtSaat.setText(vs[1]);
        } catch (Exception e) {
            txtTarih.setText(cari.getTarih().trim());
        }



        txtStokKod.setText(cari.getStok_kod().trim());
        txtUrunAdi.setText(String.valueOf(cari.getStok_adi()));
        txtReyon.setText(String.valueOf(cari.getReyon()));
        txtBarkod.setText(String.valueOf(cari.getBarkod()).trim());
        txtMiktar.setText("Miktar :" + String.valueOf(cari.getMiktar()));
        txtToplam.setText("Tutar :" + String.valueOf(cari.getTutar()));
        return satirView;
    }
}
