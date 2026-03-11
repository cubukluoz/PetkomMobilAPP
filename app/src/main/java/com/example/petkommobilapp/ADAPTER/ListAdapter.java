package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;

import com.example.petkommobilapp.R;
import com.example.petkommobilapp.VIEW.EtiketResult;

import java.util.List;

public class ListAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<EtiketResult> list;
    Activity activity;
    Context context;

    public ListAdapter(Activity activity, List<EtiketResult> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_list_adapter, null);

        TextView txtStokCinsi = (TextView) satirView.findViewById(R.id.txtStokCinsi);
        TextView txtStokBarkod = (TextView) satirView.findViewById(R.id.txtBarkod);
        TextView txtDurum = (TextView) satirView.findViewById(R.id.txtMessage);
        TextView txtMessageResult = (TextView) satirView.findViewById(R.id.txtMessageResult);
        TextView txtFiyat = (TextView) satirView.findViewById(R.id.txtFiyat);

        EtiketResult cari = list.get(i);

        txtStokCinsi.setText(cari.getStok_Cinsi());
        txtStokBarkod.setText(cari.getBarkod());
        txtMessageResult.setText(cari.getMessage());
        txtFiyat.setText(cari.getFiyat());

        if (cari.isStatus()) {
            txtDurum.setText("Başarılı");
            txtDurum.setTextColor(Color.GREEN);
        } else {
            txtDurum.setText("Başarısız");
            txtDurum.setTextColor(Color.RED);

        }
        return satirView;
    }
}
