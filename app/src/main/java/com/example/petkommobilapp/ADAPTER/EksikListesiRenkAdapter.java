package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.DATA.RENKLER;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.List;

public class EksikListesiRenkAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<RENKLER> list;
    Activity activity;
    Context context;

    public EksikListesiRenkAdapter(Activity activity, List<RENKLER> mlist, Context mContext) {
        layoutInflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        list = mlist;
        this.activity = activity;
        context = mContext;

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
        satirView = layoutInflater.inflate(R.layout.custom_eksik_list_renk_adapter, null);

        TextView txtRenkAdi = (TextView) satirView.findViewById(R.id.txtRenk);
        EditText txtMiktar = (EditText) satirView.findViewById(R.id.txtMiktar);
        TextView txtRenkKod = (TextView) satirView.findViewById(R.id.txtRenkKod);
        Button btnArti = (Button) satirView.findViewById(R.id.btnArti);
        Button btnEksi = (Button) satirView.findViewById(R.id.btnEksi);
        RadioButton rdAdet = (RadioButton) satirView.findViewById(R.id.radioButtonAdet);
        RadioButton rdKoli = (RadioButton) satirView.findViewById(R.id.radioButtonKoli);
        RadioButton rdDuzine = (RadioButton) satirView.findViewById(R.id.radioButtonDuzine);
        RadioButton rdPaket = (RadioButton) satirView.findViewById(R.id.radioButtonPaket);

        //txtRenkKod.setEnabled(false);

        btnArti.setBackgroundColor(Color.WHITE);
        btnEksi.setBackgroundColor(Color.WHITE);


        RENKLER cari = list.get(i);


        txtRenkAdi.setText(cari.getRenk());
        txtMiktar.setText(String.valueOf(cari.getMiktar()));


        String hexColor = cari.getRenk_rgb();
        if (!HelpersRepository.isEmptyString(hexColor)) {

            int r = Integer.valueOf(hexColor.substring(1, 3), 16);
            int g = Integer.valueOf(hexColor.substring(3, 5), 16);
            int b = Integer.valueOf(hexColor.substring(5, 7), 16);

            int color = Color.rgb(r, g, b);
            txtRenkKod.setBackgroundColor(Color.parseColor(cari.getRenk_rgb()));


        }

        if (cari.getBirim() != null)
            if (cari.getBirim().equals("Koli")) {
                rdKoli.setChecked(true);
            } else if (cari.getBirim().equals("Adet")) {
                rdAdet.setChecked(true);
            }else if (cari.getBirim().equals("Düzine")) {
                rdDuzine.setChecked(true);
            }else if (cari.getBirim().equals("Paket")) {
                rdPaket.setChecked(true);
            }


        rdKoli.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cari.setBirim("Koli");
            }
        });

        rdAdet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cari.setBirim("Adet");
            }
        });

        rdDuzine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cari.setBirim("Düzine");
            }
        });

        rdPaket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cari.setBirim("Paket");
            }
        });

        btnArti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int miktar = cari.getMiktar() + 1;
                cari.setMiktar(miktar);
                txtMiktar.setText(String.valueOf(miktar));
            }
        });


        btnEksi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (cari.getMiktar() < 1)
                    return;
                int miktar = cari.getMiktar() - 1;
                cari.setMiktar(miktar);
                txtMiktar.setText(String.valueOf(miktar));
            }
        });

        return satirView;
    }
}
