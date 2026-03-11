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
import com.example.petkommobilapp.VIEW.StokDegisimViewList;

import java.util.List;

public class StokDegisimTalepListAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<StokDegisimViewList> list;
    Activity activity;
    Context context;


    public StokDegisimTalepListAdapter(Activity activity, List<StokDegisimViewList> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_stok_degisim_talepleri, null);

        TextView txtKullanici = (TextView) satirView.findViewById(R.id.txtKullanici);
        TextView txtAdet = (TextView) satirView.findViewById(R.id.txtAdet);

        StokDegisimViewList cari = list.get(i);


        txtKullanici.setText(cari.getKullanici());
        txtAdet.setText(String.valueOf(cari.getAdet() + " Adet"));
        return satirView;
    }
}
