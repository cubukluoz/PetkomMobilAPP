package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.ActivityStok;
import com.example.petkommobilapp.FRAGMENT.FragmentStok;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;

import java.util.List;

public class FiyatGorAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<StokEksikListesiView> list;
    Activity activity;
    Context context;
    static boolean _edit, _miktar;

    public FiyatGorAdapter(Activity activity, List<StokEksikListesiView> mlist, Context mContext, boolean edit, boolean miktar) {
        layoutInflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        list = mlist;
        this.activity = activity;
        _edit = edit;
        _miktar = miktar;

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
        satirView = layoutInflater.inflate(R.layout.custom_fiyat_gor_list_adapter, null);

        TextView txtStokCinsi = (TextView) satirView.findViewById(R.id.txtStokCinsi);
        TextView txtFiyat = (TextView) satirView.findViewById(R.id.txtFiyat);
        TextView txtStokKod = (TextView) satirView.findViewById(R.id.txtStokKod);
        TextView txtBarkod = (TextView) satirView.findViewById(R.id.txtBarkod);

        Button btnDuzenle = (Button) satirView.findViewById(R.id.btnDuzenle);

        StokEksikListesiView cari = list.get(i);


        txtStokCinsi.setText(cari.getStok_cinsi1());
        txtFiyat.setText(String.valueOf(cari.getStok_fiyati1()));
        txtStokKod.setText(cari.getStok_kod());
        txtBarkod.setText(cari.getStok_barkod1());

        if (HelpersRepository.isEmptyString(cari.getStok_barkod2())) {
            txtBarkod.setTextColor(Color.BLUE);
        } else {
            txtBarkod.setTextColor(Color.GREEN);
        }


        Kullanicilar _plasiyer = HelpersRepository.isLogin();
        if (_plasiyer.getYetki() == 2)
            btnDuzenle.setVisibility(View.GONE);

        btnDuzenle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(activity, ActivityStok.class);
                FragmentStok.ARG_PARAM3 = "FIYAT_GOR";
                activity.startActivity(intent);
            }
        });


        return satirView;
    }
}
