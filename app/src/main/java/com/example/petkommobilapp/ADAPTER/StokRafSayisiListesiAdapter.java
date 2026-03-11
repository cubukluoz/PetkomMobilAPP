package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.DATA.STOK_RAF_SAYISI;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.StokRepository;

import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class StokRafSayisiListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<STOK_RAF_SAYISI> list;
    Activity activity;
    Context context;

    public StokRafSayisiListesiAdapter(Activity activity, List<STOK_RAF_SAYISI> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_stok_raf_sayisi_list_adapter, null);
        Button btnEksi;
        Button btnArti;
        Button btnSil;
        TextView txtStokKod = (TextView) satirView.findViewById(R.id.txtStokKod);
        TextView txtStokcinsi = (TextView) satirView.findViewById(R.id.txtStokCinsi);
        TextView txtRafMiktar = (TextView) satirView.findViewById(R.id.txtMiktar);

        STOK_RAF_SAYISI cari = list.get(i);

        txtStokKod.setText(cari.getStok_kod());
        txtStokcinsi.setText(cari.getStok_cinsi());
        txtRafMiktar.setText(String.valueOf(cari.getRaf_miktar()));
        btnEksi = (Button) satirView.findViewById(R.id.btnEksi);
        btnArti = (Button) satirView.findViewById(R.id.btnArti);
        btnSil = (Button) satirView.findViewById(R.id.btnSil);

        btnArti.setBackgroundColor(Color.TRANSPARENT);
        btnEksi.setBackgroundColor(Color.TRANSPARENT);


        btnArti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int miktar = Integer.valueOf(txtRafMiktar.getText().toString());
                miktar = miktar + 1;
                cari.setRaf_miktar(miktar);
                txtRafMiktar.setText(String.valueOf(miktar));
            }
        });


        btnEksi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int miktar = Integer.valueOf(txtRafMiktar.getText().toString());
                if (miktar <= 1) {
                    Toast.makeText(activity, "Miktar 1 den küçük olamaz!", Toast.LENGTH_SHORT).show();
                    return;
                }
                miktar = miktar - 1;
                cari.setRaf_miktar(miktar);
                txtRafMiktar.setText(String.valueOf(miktar));


            }
        });


        txtRafMiktar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (isEmptyString(txtRafMiktar.getText().toString()))
                    return;
                cari.setRaf_miktar(Integer.valueOf(txtRafMiktar.getText().toString()));

            }
        });

        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("silmek istediğinizden emin misiniz?")
                        .setCancelText("Hayır")
                        .setConfirmText("Evet")
                        .showCancelButton(true)
                        .setCancelClickListener(new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sDialog) {
                                sDialog.cancel();
                            }
                        })
                        .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                            @Override
                            public void onClick(SweetAlertDialog sweetAlertDialog) {

                                sweetAlertDialog.cancel();
                                StokRepository stokRepo = new StokRepository();
                                stokRepo.removeStokRaf(cari.getStok_kod());
                                list.remove(i);

                                notifyDataSetChanged();
                            }
                        })
                        .show();
            }
        });

        return satirView;
    }

    public static boolean isEmptyString(String string) {
        return string == null || string.isEmpty();
    }
}
