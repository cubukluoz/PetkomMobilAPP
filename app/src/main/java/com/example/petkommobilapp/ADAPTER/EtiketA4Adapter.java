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


import com.example.petkommobilapp.ActivityA4Etiket;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.VIEW.FaturaHareketView;

import java.util.List;

public class EtiketA4Adapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<STOK_KARTLARI> list;
    Activity activity;
    Context context;


    public EtiketA4Adapter(Activity activity, List<STOK_KARTLARI> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_etiket_a4_list_adapter, null);


        LoadFormControl(satirView);

        STOK_KARTLARI cari = list.get(i);

        TextView txtStokCinsi;
        TextView txtStokKod;
        TextView txtBarkod;
        TextView txtSatis;
        TextView txtID;
        Button btnSil;
        Button btnEkle;

        txtStokCinsi = (TextView) satirView.findViewById(R.id.txtStokCinsi);
        txtStokKod = (TextView) satirView.findViewById(R.id.txtStokKod);
        txtBarkod = (TextView) satirView.findViewById(R.id.txtBarkod);
        txtSatis = (TextView) satirView.findViewById(R.id.txtSatis);
        txtID = (TextView) satirView.findViewById(R.id.txtID);
        btnSil = (Button) satirView.findViewById(R.id.btnSil);
        btnEkle = (Button) satirView.findViewById(R.id.btnEkle);

        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                list.remove(i);
                notifyDataSetChanged();
                ActivityA4Etiket.updateData();
            }
        });

        btnEkle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                list.add(i + 1, cari);
                notifyDataSetChanged();
                ActivityA4Etiket.updateData();
            }
        });

        txtStokCinsi.setText(cari.getStok_cinsi1());
        txtStokKod.setText(cari.getStok_kod());
        txtBarkod.setText(cari.getStok_barkod1());
        txtSatis.setText(String.valueOf(cari.getStok_fiyati1()));
        txtID.setText(cari.getStok_not());

        return satirView;
    }


    private void LoadFormControl(View satirView) {

    }

    private void SetFormData(FaturaHareketView hareket) {

    }

    private void GetFormData(FaturaHareketView hareket) {


    }

    private void HesaplaVeFormaYaz(FaturaHareketView hareket) {
        GetFormData(hareket);
        hareket.hesaplama();
        SetFormData(hareket);
    }

}
