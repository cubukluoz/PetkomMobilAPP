package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.FRAGMENT.FisRepository;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.SatisFaturaView;

import java.util.List;

public class FisListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<SatisFaturaView> list;
    Activity activity;
    Context context;

    public FisListesiAdapter(Activity activity, List<SatisFaturaView> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_fis_list_adapter, null);

        TextView txtTarih = (TextView) satirView.findViewById(R.id.txtTarih);
        TextView txtMiktar = (TextView) satirView.findViewById(R.id.txtToplamMiktar);
        TextView txtToplamTutar = (TextView) satirView.findViewById(R.id.txtToplamTutar);
        Button btnPrint = (Button) satirView.findViewById(R.id.btnYazdir);
        Button btnPDF = (Button) satirView.findViewById(R.id.btnPdf);

        SatisFaturaView cari = list.get(i);

        txtTarih.setText(cari.getKayit_zamani_str());
        txtMiktar.setText(String.valueOf(cari.getToplam_miktar()));
        txtToplamTutar.setText(String.valueOf(cari.getGenel_toplam()));

        btnPrint.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FisRepository fisRepo = new FisRepository();
                SatisFaturaView model = cari;
                EtiketResult value = fisRepo.fisYazdir(String.valueOf(model.getFat_recno()));
                if (value != null) {
                    Toast.makeText(activity, value.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnPDF.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FisRepository fisRepo = new FisRepository();
                SatisFaturaView model = cari;
                String value = fisRepo.getFisPdf(String.valueOf(model.getFat_recno()));
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(value));

                // start activity
                activity.startActivity(intent);
            }
        });

        return satirView;
    }
}
