package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.ActivitySayim;
import com.example.petkommobilapp.DATA.SAYIM_HAREKET;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.FaturaHareketView;

import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class SayimAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<SAYIM_HAREKET> list;
    Activity activity;
    Context context;


    public SayimAdapter(Activity activity, List<SAYIM_HAREKET> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_sayim_adapter, null);


        LoadFormControl(satirView);

        SAYIM_HAREKET cari = list.get(i);

        TextView txtStokCinsi;
        TextView txtStokKod;
        TextView txtReyon;
        TextView txtBakiye;
        EditText txtMiktar;
        Button btnEksi;
        Button btnArti;
        Button btnSil;
        Button btnDuzenle;

        txtStokCinsi = (TextView) satirView.findViewById(R.id.txtStokCinsi);
        txtStokKod = (TextView) satirView.findViewById(R.id.txtStokKod);
        txtMiktar = (EditText) satirView.findViewById(R.id.txtMiktar);
        txtReyon = (TextView) satirView.findViewById(R.id.txtReyon);
        txtBakiye = (TextView) satirView.findViewById(R.id.txtBakiye);


        btnEksi = (Button) satirView.findViewById(R.id.btnEksi);
        btnArti = (Button) satirView.findViewById(R.id.btnArti);
        btnSil = (Button) satirView.findViewById(R.id.btnSil);
        btnDuzenle = (Button) satirView.findViewById(R.id.btnDuzenle);

        btnArti.setBackgroundColor(Color.TRANSPARENT);
        btnEksi.setBackgroundColor(Color.TRANSPARENT);

        FaturaHareketView hareketView = new FaturaHareketView();

        btnArti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double miktar = Double.parseDouble(txtMiktar.getText().toString());
                miktar = miktar + 1;
                cari.setSayha_sayilan(miktar);
                txtMiktar.setText(String.valueOf(miktar));


            }
        });


        btnEksi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double miktar = Double.parseDouble(txtMiktar.getText().toString());
                if (miktar <= 1) {
                    Toast.makeText(activity, "Miktar 1 den küçük olamaz!", Toast.LENGTH_SHORT).show();
                    return;
                }
                miktar = miktar - 1;
                cari.setSayha_sayilan(miktar);
                txtMiktar.setText(String.valueOf(miktar));


            }
        });


        txtStokCinsi.setText(cari.getSayha_stokcinsi());
        txtStokKod.setText(cari.getSayha_stokkodu());
        txtMiktar.setText(String.valueOf(cari.getSayha_sayilan()));


        btnSil.setOnClickListener(new View.OnClickListener() {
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
                                list.remove(cari);
                                new SweetAlertDialog(activity, SweetAlertDialog.SUCCESS_TYPE)
                                        .setTitleText("Ürün silindi")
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

        txtMiktar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (isEmptyString(txtMiktar.getText().toString()))
                    return;


                cari.setSayha_sayilan(Double.valueOf(txtMiktar.getText().toString()));

            }
        });

        btnDuzenle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final EditText input = new EditText(activity);
                //input.setText(txtMiktar.getText().toString());
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(activity);
                alertDialog.setPositiveButton("Tamam",
                        new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface arg0, int arg1) {
                                if (HelpersRepository.isEmptyString(input.getText().toString())) {
                                    Toast.makeText(activity, "Miktar giriniz....", Toast.LENGTH_SHORT).show();
                                    return;
                                }
                                cari.setSayha_sayilan(Double.parseDouble(input.getText().toString()));
                                //txtMiktar.setText(String.valueOf(cari.getSayha_sayilan()));
                                notifyDataSetChanged();
                                ActivitySayim.hideKeyboard(activity);
                            }
                        });

                alertDialog.setNegativeButton("Vazgeç",
                        new DialogInterface.OnClickListener() {

                            @Override
                            public void onClick(DialogInterface arg0, int arg1) {


                            }
                        });

                input.setHint("Miktar giriniz...");
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.MATCH_PARENT);
                input.setLayoutParams(lp);
                alertDialog.setView(input);
                alertDialog.show();
            }
        });

        txtMiktar.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                txtMiktar.setSelectAllOnFocus(true);
                return false;
            }
        });


        txtMiktar.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            ActivitySayim.hideKeyboard(activity);
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }
        });


        txtReyon.setText(cari.getReyon());
        txtBakiye.setText(String.valueOf(cari.getSayha_son_bakiye()));

        return satirView;
    }


    private void LoadFormControl(View satirView) {

    }


    public static boolean isEmptyString(String string) {
        return string == null || string.isEmpty();
    }


    private void SetFormData(FaturaHareketView hareket) {

    }

    private void GetFormData(FaturaHareketView hareket) {


    }

}
