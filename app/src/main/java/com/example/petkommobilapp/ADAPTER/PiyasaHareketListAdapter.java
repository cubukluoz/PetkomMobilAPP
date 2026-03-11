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
import com.example.petkommobilapp.VIEW.PiyasaHareketView;
import com.example.petkommobilapp.VIEW.PiyasaListView;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class PiyasaHareketListAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<PiyasaHareketView> list;
    Activity activity;
    Context context;
    static boolean _edit, _miktar;

    public PiyasaHareketListAdapter(Activity activity, List<PiyasaHareketView> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_piyasa_hareket_list_adapter, null);

        TextView txtCari = (TextView) satirView.findViewById(R.id.txtCari);
        TextView txtNakitVerilen = (TextView) satirView.findViewById(R.id.txtNakitVerilen);
        TextView txtAlinanMal = (TextView) satirView.findViewById(R.id.txtAlinanMal);
        TextView txtEft = (TextView) satirView.findViewById(R.id.txtEFT);


        PiyasaHareketView cari = list.get(i);
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault());

        // Set maximum and minimum fraction digits to 2
        currencyFormat.setMinimumFractionDigits(2);
        currencyFormat.setMaximumFractionDigits(2);

        String nakit_v = currencyFormat.format(cari.getVerilen_nakit());
        String alinan = currencyFormat.format(cari.getAlinan_mal());
        String eft = currencyFormat.format(cari.getEft());

        txtCari.setText(cari.getFircek_cari_unvan1());
        txtNakitVerilen.setText("NAKİT VERİLEN: " + nakit_v);
        txtEft.setText("EFT: " + eft);
        txtAlinanMal.setText("ALINAN MAL: " + alinan);


        return satirView;
    }
}
