package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.DATA.RENKLER;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.RenkOperations;

import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class RenkListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<RENKLER> list;
    Activity activity;
    Context context;

    public RenkListesiAdapter(Activity activity, List<RENKLER> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_renkler_list_adapter, null);

        TextView txtAdi = (TextView) satirView.findViewById(R.id.txtRenkAdi);
        TextView txtRenk = (TextView) satirView.findViewById(R.id.txtRenkKod);
        Button btnsil = (Button) satirView.findViewById(R.id.btnSil);


        RENKLER cari = list.get(i);

        txtAdi.setText(String.valueOf(cari.getRenk()));

        String hexColor = cari.getRenk_rgb();
        if (!HelpersRepository.isEmptyString(hexColor)) {

            int r = Integer.valueOf(hexColor.substring(1, 3), 16);
            int g = Integer.valueOf(hexColor.substring(3, 5), 16);
            int b = Integer.valueOf(hexColor.substring(5, 7), 16);

            int color = Color.rgb(r, g, b);
            txtRenk.setBackgroundColor(color);

            btnsil.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                            .setTitleText("Dikkat!")
                            .setContentText("Silmek istediğinizden emin misiniz?")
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
                                    RenkOperations renkop = new RenkOperations();
                                    renkop.remove(String.valueOf(cari.getId()));
                                    list.remove(cari);
                                    new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                            .setTitleText("Başarılı")
                                            .setConfirmText("Tamam!")
                                            .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                                @Override
                                                public void onClick(SweetAlertDialog sweetAlertDialog) {

                                                    sweetAlertDialog.cancel();
                                                    notifyDataSetChanged();

                                                }
                                            })
                                            .show();

                                }
                            })
                            .show();
                }
            });
        }

        btnsil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText("Silmek istediğinizden emin misiniz?")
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
                                RenkOperations renkop = new RenkOperations();
                                renkop.remove(String.valueOf(cari.getId()));
                                list.remove(cari);
                                new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                        .setTitleText("Başarılı")
                                        .setConfirmText("Tamam!")
                                        .setConfirmClickListener(new SweetAlertDialog.OnSweetClickListener() {
                                            @Override
                                            public void onClick(SweetAlertDialog sweetAlertDialog) {

                                                sweetAlertDialog.cancel();
                                                notifyDataSetChanged();

                                            }
                                        })
                                        .show();

                            }
                        })
                        .show();
            }
        });


        return satirView;
    }


}
