package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;

import com.example.petkommobilapp.DATA.STALTGRUP;
import com.example.petkommobilapp.DATA.STALTGRUP2;
import com.example.petkommobilapp.R;

import java.util.List;

public class AltKategori3ListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<STALTGRUP2> list;
    Activity activity;
    Context context;

    public AltKategori3ListesiAdapter(Activity activity, List<STALTGRUP2> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_kategori_list_adapter, null);

        TextView txtPath = (TextView) satirView.findViewById(R.id.txtKategoriPath);
        TextView txtKategoriKod = (TextView) satirView.findViewById(R.id.txtKategoriKod);
        TextView txtGrupKod = (TextView) satirView.findViewById(R.id.txtGrupKod);
        TextView txtAltgrupKod = (TextView) satirView.findViewById(R.id.txtAltGrupKod);
        TextView txtAltgrup2Kod = (TextView) satirView.findViewById(R.id.txtAltGrup2Kod);


        STALTGRUP2 cari = list.get(i);

        txtPath.setText(cari.getAltgrup2_adi());
        txtKategoriKod.setText(cari.getAltgrup2_kod());
        txtGrupKod.setText(cari.getAltgrup2_grup_kod());
        txtAltgrupKod.setText("");
        txtAltgrup2Kod.setText("");


        return satirView;
    }

}
