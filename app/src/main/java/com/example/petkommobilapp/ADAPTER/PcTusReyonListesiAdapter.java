package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.DATA.PCTUS_REYON;
import com.example.petkommobilapp.R;

import java.util.List;

public class PcTusReyonListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<PCTUS_REYON> list;
    Activity activity;
    Context context;

    public PcTusReyonListesiAdapter(Activity activity, List<PCTUS_REYON> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_pctus_reyon_list_adapter, null);

        TextView txtPcTusrecno = (TextView) satirView.findViewById(R.id.txtPcTusSrRecno);
        TextView txtReyonadi = (TextView) satirView.findViewById(R.id.txtPctusReyonAdi);
        TextView txtPcTusAciklama = (TextView) satirView.findViewById(R.id.txtPcTusAciklama);


        PCTUS_REYON cari = list.get(i);

        txtPcTusrecno.setText(String.valueOf(cari.getPctusr_recno()));
        txtReyonadi.setText(cari.getPctusr_reyon_Adi());
        txtPcTusAciklama.setText(cari.getPctusr_aciklama());

        return satirView;
    }

}
