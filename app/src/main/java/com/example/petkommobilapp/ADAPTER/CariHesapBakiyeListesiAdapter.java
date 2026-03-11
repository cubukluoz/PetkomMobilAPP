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
import com.example.petkommobilapp.VIEW.CariHesapBakiye;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class CariHesapBakiyeListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<CariHesapBakiye> list;
    Activity activity;
    Context context;

    public CariHesapBakiyeListesiAdapter(Activity activity, List<CariHesapBakiye> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_cari_hesap_bakiye_list_adapter, null);

        TextView txtCariKod = (TextView) satirView.findViewById(R.id.txtCariKod);
        TextView txtCariUnvan = (TextView) satirView.findViewById(R.id.txtCariUnvan);
        TextView txtTelefon = (TextView) satirView.findViewById(R.id.txtTelefon);
        TextView txtBorc = (TextView) satirView.findViewById(R.id.txtBorc);
        TextView txtAlacak = (TextView) satirView.findViewById(R.id.txtAlacak);
        TextView txtBakiye = (TextView) satirView.findViewById(R.id.txtBakiye);

        CariHesapBakiye cari = list.get(i);

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.getDefault());

        // Set maximum and minimum fraction digits to 2
        currencyFormat.setMinimumFractionDigits(2);
        currencyFormat.setMaximumFractionDigits(2);
        String borc = currencyFormat.format(cari.getCari_borc());
        String alacak = currencyFormat.format(cari.getCari_alacak());
        String bakiye = currencyFormat.format(cari.getCari_bakiye());

        txtCariKod.setText(cari.getCari_kod());
        txtCariUnvan.setText(cari.getCari_unvan1());
        txtTelefon.setText(cari.getCari_ceptel());
        txtBorc.setText("Borç: " + borc);
        txtAlacak.setText("Alacak: " + alacak);
        txtBakiye.setText("Bakiye : " + bakiye+ " " + cari.getCari_durum());

        txtCariKod.setVisibility(View.GONE);

        return satirView;
    }
}
