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
import com.example.petkommobilapp.MainActivity;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokDegisimRepository;
import com.example.petkommobilapp.VIEW.CiroSp;
import com.example.petkommobilapp.VIEW.StokDegisimOnayViewList;

import java.util.List;

public class StokDegisimOnayListAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<StokDegisimOnayViewList> list;
    Activity activity;
    Context context;

    static boolean isGosterme;
    static boolean isBarkod;

    public StokDegisimOnayListAdapter(Activity activity, List<StokDegisimOnayViewList> mlist, Context mContext, boolean _isGosterme, boolean _isBarkod) {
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
        satirView = layoutInflater.inflate(R.layout.custom_degisim_onay_list, null);


        LinearLayout lnKod = (LinearLayout) satirView.findViewById(R.id.lnKod);
        LinearLayout lnAd = (LinearLayout) satirView.findViewById(R.id.lnAd);
        LinearLayout lnFiyat = (LinearLayout) satirView.findViewById(R.id.lnFiyat);
        LinearLayout lnItem = (LinearLayout) satirView.findViewById(R.id.lnItem);

        TextView txtEskiKod = (TextView) satirView.findViewById(R.id.txtEskiKod);
        TextView txtYeniKod = (TextView) satirView.findViewById(R.id.txtYeniKod);
        CheckBox chkYeniKod = (CheckBox) satirView.findViewById(R.id.chkYeniKod);

        TextView txtEskiAdi = (TextView) satirView.findViewById(R.id.txtEskiAdi);
        TextView txtYeniAdi = (TextView) satirView.findViewById(R.id.txtYeniAdi);
        CheckBox chkYeniAdi = (CheckBox) satirView.findViewById(R.id.chkYeniAdi);

        TextView txtEskiFiyat = (TextView) satirView.findViewById(R.id.txtEskiFiyat);
        TextView txtYeniFiyat = (TextView) satirView.findViewById(R.id.txtYeniFiyat);
        CheckBox chkYeniFiyat = (CheckBox) satirView.findViewById(R.id.chkYeniFiyat);


        TextView txtBarkod = (TextView) satirView.findViewById(R.id.txtBarkod);
        TextView txtTarih = (TextView) satirView.findViewById(R.id.txtTarihSaat);
        TextView txtEtiketMiktar = (TextView) satirView.findViewById(R.id.txtEtiketMiktar);

        Button btnSil = (Button) satirView.findViewById(R.id.btnSil);
        Button btnDuzenle = (Button) satirView.findViewById(R.id.btnDuzenle);
        Button btnStok = (Button) satirView.findViewById(R.id.btnStokKarti);


        StokDegisimOnayViewList cari = list.get(i);
        if (cari.getStok_degisim_recno() == 0) {
            btnStok.setVisibility(View.VISIBLE);
            btnDuzenle.setVisibility(View.GONE);
        }

        btnStok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(activity, ActivityStok.class);
                FragmentStok.ARG_PARAM3 = "StokDegisimOnayListAdapter";
                intent.putExtra("barkod", cari.getStok_degisim_barkod());
                intent.putExtra("ad", cari.getStok_degisim_adi());
                intent.putExtra("fiyat", cari.getStok_degisim_fiyat());
                intent.putExtra("kod", cari.getStok_degisim_kod());
                activity.startActivity(intent);
            }
        });


        txtEskiKod.setText(cari.getStok_kod());
        txtYeniKod.setText(cari.getStok_degisim_kod());
        chkYeniKod.setChecked(cari.isStok_degisim_kod_yap());

        txtEskiAdi.setText(cari.getStok_cinsi1());
        txtYeniAdi.setText(cari.getStok_degisim_adi());
        chkYeniAdi.setChecked(cari.isStok_degisim_adi_yap());

        txtEskiFiyat.setText(String.valueOf(cari.getStok_fiyati1()));
        txtYeniFiyat.setText(String.valueOf(cari.getStok_degisim_fiyat()));

        chkYeniFiyat.setChecked(cari.isStok_degisim_fiyat_yap());

        txtEtiketMiktar.setText(String.valueOf(cari.getStok_degisim_barkod_miktar()) + " ADET");

        txtBarkod.setText(cari.getStok_barkod1());
        txtTarih.setText(cari.getStok_degisim_tarihi_str());

        if (!cari.isStok_degisim_kod_yap()) {
            txtYeniKod.setTextColor(Color.RED);
        }

        if (!cari.isStok_degisim_adi_yap()) {
            txtYeniAdi.setTextColor(Color.RED);
        }

        if (!cari.isStok_degisim_fiyat_yap()) {
            txtYeniFiyat.setTextColor(Color.RED);
        }

        if(HelpersRepository.isEmptyString(cari.getStok_barkod1())){
            txtBarkod.setText(cari.getStok_degisim_barkod());
        }

        if (isGosterme) {
            if (!cari.isStok_degisim_kod_yap())
                lnKod.setVisibility(View.GONE);


            if (!cari.isStok_degisim_adi_yap())
                lnAd.setVisibility(View.GONE);


            if (!cari.isStok_degisim_fiyat_yap())
                lnFiyat.setVisibility(View.GONE);


            if (!cari.isStok_degisim_kod_yap() && !cari.isStok_degisim_adi_yap() && !cari.isStok_degisim_fiyat_yap()) {

                if (isBarkod) {
                    lnFiyat.setVisibility(View.GONE);
                    lnKod.setVisibility(View.VISIBLE);
                    lnAd.setVisibility(View.VISIBLE);
                    txtEskiKod.setVisibility(View.GONE);
                    txtYeniKod.setVisibility(View.GONE);
                    chkYeniKod.setVisibility(View.GONE);
                    txtYeniAdi.setVisibility(View.GONE);
                    chkYeniAdi.setVisibility(View.GONE);

                } else {
                    lnItem.setVisibility(View.GONE);
                }


            }


        }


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
