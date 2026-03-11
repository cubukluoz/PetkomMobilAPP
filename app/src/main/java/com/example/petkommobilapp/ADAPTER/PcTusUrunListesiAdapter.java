package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.DATA.PCTUS_URUN;
import com.example.petkommobilapp.R;

import java.util.List;

public class PcTusUrunListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<PCTUS_URUN> list;
    Activity activity;
    Context context;

    public PcTusUrunListesiAdapter(Activity activity, List<PCTUS_URUN> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_pctus_urun_list_adapter, null);

        TextView txtPcTusrecno = (TextView) satirView.findViewById(R.id.txtPcTusSrRecno);
        TextView txtUrunadi = (TextView) satirView.findViewById(R.id.txtPctusUrunAdi);
        TextView txtPcTusBarkod = (TextView) satirView.findViewById(R.id.txtPcTusBarkod);



        PCTUS_URUN cari = list.get(i);

        txtPcTusrecno.setText(String.valueOf(cari.getPctus_recno()));
        txtUrunadi.setText(cari.getPctus_stokcinsi());
        txtPcTusBarkod.setText(cari.getPctus_barkod());

        return satirView;
    }

}
