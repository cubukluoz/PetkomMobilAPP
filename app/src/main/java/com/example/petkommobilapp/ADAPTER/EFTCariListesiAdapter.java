package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;

import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.VIEW.CariEFTListesi;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class EFTCariListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<CariEFTListesi> list;
    Activity activity;
    Context context;

    public EFTCariListesiAdapter(Activity activity, List<CariEFTListesi> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_eft_cari_list_adapter, null);

        TextView txtTarih = (TextView) satirView.findViewById(R.id.txtTarih);
        TextView txtCariAdi = (TextView) satirView.findViewById(R.id.txtCariAdi);
        TextView txtAciklama = (TextView) satirView.findViewById(R.id.txtAciklama);
        TextView txtTutar = (TextView) satirView.findViewById(R.id.txtTutar);

        CariEFTListesi cari = list.get(i);

        txtTarih.setText(cari.getTarih());
        txtCariAdi.setText(cari.getUnvan());
        txtAciklama.setText("");

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault());

        // Set maximum and minimum fraction digits to 2
        currencyFormat.setMinimumFractionDigits(2);
        currencyFormat.setMaximumFractionDigits(2);
        String tutar = currencyFormat.format(cari.getTutar());
        txtTutar.setText(tutar);

        return satirView;
    }
}
