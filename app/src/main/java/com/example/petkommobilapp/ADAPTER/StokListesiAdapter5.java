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
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.FaturaHareketView;

import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class StokListesiAdapter5 extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<FaturaHareketView> list;
    Activity activity;
    Context context;


    public StokListesiAdapter5(Activity activity, List<FaturaHareketView> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_stok_list_adapter5, null);


        LoadFormControl(satirView);

        FaturaHareketView cari = list.get(i);

        TextView txtStokCinsi;
        TextView txtStokKod;
        EditText txtMiktar;
        TextView txtStokMiktar;
        ImageView imageView;
        Button btnEksi;
        Button btnArti;
        Button btnSil;

        txtStokCinsi = (TextView) satirView.findViewById(R.id.txtStokCinsi);
        txtStokKod = (TextView) satirView.findViewById(R.id.txtStokKod);
        txtMiktar = (EditText) satirView.findViewById(R.id.txtMiktar);
        txtStokMiktar = (TextView) satirView.findViewById(R.id.txtStokMiktari);


        imageView = (ImageView) satirView.findViewById(R.id.imageView);
        btnEksi = (Button) satirView.findViewById(R.id.btnEksi);
        btnArti = (Button) satirView.findViewById(R.id.btnArti);
        btnSil = (Button) satirView.findViewById(R.id.btnSil);

        btnArti.setBackgroundColor(Color.TRANSPARENT);
        btnEksi.setBackgroundColor(Color.TRANSPARENT);

        FaturaHareketView hareketView = new FaturaHareketView();

        btnArti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                double miktar = Double.parseDouble(txtMiktar.getText().toString());
                miktar = miktar + 1;
                cari.setFth_miktar(miktar);
                txtMiktar.setText(String.valueOf(miktar));

                if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString()))
                    cari.setFth_miktar(Double.parseDouble(txtMiktar.getText().toString()));


                cari.hesaplama();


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
                cari.setFth_miktar(miktar);
                txtMiktar.setText(String.valueOf(miktar));


                if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString()))
                    cari.setFth_miktar(Double.parseDouble(txtMiktar.getText().toString()));


            }
        });


        cari.hesaplama();

        txtStokCinsi.setText(cari.getFth_stokcinsi());
        txtStokKod.setText(cari.getFth_stokkodu());
        txtMiktar.setText(String.valueOf(cari.getFth_miktar()));
        txtStokMiktar.setText("Bakiye:" + String.valueOf(cari.getStok_bakiye()));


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
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.toString().endsWith(".")) return;
                if (charSequence.toString().contains("\n")) {
                    String miktar = txtMiktar.getText().toString().replace("\n", "");
                    cari.setFth_miktar(Integer.valueOf(miktar));
                    HelpersRepository.hideKeyboard(activity);
                } else {

                    try {
                        String miktar = txtMiktar.getText().toString().replace("\n", "");
                        cari.setFth_miktar(Integer.valueOf(miktar));
                        notifyDataSetChanged();
                        //HelpersRepository.hideKeyboard(activity);

                    } catch (Exception ex) {

                    }
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        txtMiktar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                txtMiktar.selectAll();
            }
        });


        return satirView;
    }


    private void LoadFormControl(View satirView) {

    }

    private void SetFormData(FaturaHareketView hareket) {

    }

    private void GetFormData(FaturaHareketView hareket) {


    }

    private void HesaplaVeFormaYaz(FaturaHareketView hareket) {
        GetFormData(hareket);
        hareket.hesaplama();
        SetFormData(hareket);
    }

}
