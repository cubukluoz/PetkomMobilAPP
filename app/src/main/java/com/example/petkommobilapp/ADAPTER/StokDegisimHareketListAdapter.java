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
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;

import com.example.petkommobilapp.ActivityStok;
import com.example.petkommobilapp.ActivityStokDegisim;
import com.example.petkommobilapp.DATA.STOK_DEGISIM_TALEPLERI;
import com.example.petkommobilapp.FRAGMENT.FragmentStok;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokDegisimRepository;
import com.example.petkommobilapp.VIEW.StokDegisimOnayViewList;

import java.util.List;

public class StokDegisimHareketListAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<StokDegisimOnayViewList> list;
    Activity activity;
    Context context;

    static boolean isGosterme;
    static boolean isBarkod;

    public StokDegisimHareketListAdapter(Activity activity, List<StokDegisimOnayViewList> mlist, Context mContext, boolean _isGosterme, boolean _isBarkod) {
        layoutInflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        list = mlist;
        this.activity = activity;
        isGosterme = _isGosterme;
        isBarkod = _isBarkod;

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
        satirView = layoutInflater.inflate(R.layout.custom_stok_degisim_hareket_list_adapter, null);


        TextView txtBarkod = (TextView) satirView.findViewById(R.id.txtBarkod);
        TextView txtStokDegisimKod = (TextView) satirView.findViewById(R.id.txtStokDegisimKod);
        TextView txtStokKod = (TextView) satirView.findViewById(R.id.txtStokKod);
        TextView txtStokDegisimAdi = (TextView) satirView.findViewById(R.id.txtStokDegisimAdi);
        TextView txtStokAdi = (TextView) satirView.findViewById(R.id.txtStokAdi);
        TextView txtDegisimFiyat = (TextView) satirView.findViewById(R.id.txtDegisimFiyat);
        TextView txtFiyat = (TextView) satirView.findViewById(R.id.txtFiyat);
        TextView txtEtiketMiktar = (TextView) satirView.findViewById(R.id.txtEtiketMiktar);

        Button btnDuzenle = (Button) satirView.findViewById(R.id.btnDuzenle);
        Button btnSil = (Button) satirView.findViewById(R.id.btnSil);


        StokDegisimOnayViewList cari = list.get(i);


        txtBarkod.setText(cari.getStok_degisim_barkod());
        txtStokDegisimKod.setText(cari.getStok_degisim_kod());
        txtStokKod.setText(cari.getStok_kod());
        txtStokDegisimAdi.setText(cari.getStok_degisim_adi());
        txtStokAdi.setText(cari.getStok_cinsi1());
        txtDegisimFiyat.setText(String.valueOf(cari.getStok_degisim_fiyat()));
        txtFiyat.setText(String.valueOf(cari.getStok_fiyati1()));
        txtEtiketMiktar.setText(String.valueOf(cari.getStok_degisim_barkod_miktar()));


        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                StokDegisimRepository repo = new StokDegisimRepository();
                repo.remove(cari.getStok_degisim_recno());
                list.remove(cari);
                notifyDataSetChanged();

            }
        });


        btnDuzenle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                STOK_DEGISIM_TALEPLERI talep = new STOK_DEGISIM_TALEPLERI();
                talep.setStok_degisim_kullanici(cari.getStok_degisim_kullanici());
                talep.setStok_degisim_recno(cari.getStok_degisim_recno());
                talep.setStok_degisim_tarihi(cari.getStok_degisim_tarihi());
                talep.setStok_degisim_fiyat(cari.getStok_degisim_fiyat());
                talep.setStok_degisim_barkod_miktar(cari.getStok_degisim_barkod_miktar());
                talep.setStok_degisim_kod(cari.getStok_degisim_kod());


                ActivityStokDegisim.sendData(talep);
                Intent intent = new Intent(activity, ActivityStokDegisim.class);
                activity.startActivity(intent);

            }
        });


        return satirView;
    }
}
