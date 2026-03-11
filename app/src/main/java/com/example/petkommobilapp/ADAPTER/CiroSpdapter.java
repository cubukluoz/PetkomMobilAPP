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
import com.example.petkommobilapp.VIEW.CiroSp;

import java.util.List;

public class CiroSpdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<CiroSp> list;
    Activity activity;
    Context context;


    public CiroSpdapter(Activity activity, List<CiroSp> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_ciro_sp_list_adapter, null);

        TextView txtKasa = (TextView) satirView.findViewById(R.id.txtKasa);
        TextView txtDepo = (TextView) satirView.findViewById(R.id.txtDepo);
        TextView txtCiro = (TextView) satirView.findViewById(R.id.txtCiro);

        CiroSp cari = list.get(i);


        txtKasa.setText("Kasa :" + cari.getKasa().trim());
        txtDepo.setText("Depo :" + cari.getDepo_adi().trim());
        txtCiro.setText("Ciro :" + String.valueOf(cari.getCiro()));
        return satirView;
    }
}
