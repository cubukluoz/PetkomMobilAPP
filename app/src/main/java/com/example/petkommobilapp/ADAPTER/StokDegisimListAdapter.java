package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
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

import com.example.petkommobilapp.ActivityAyarlar;
import com.example.petkommobilapp.ActivitySayim;
import com.example.petkommobilapp.ActivityStokDegisim;
import com.example.petkommobilapp.DATA.STOK_DEGISIM_TALEPLERI;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.MainActivity;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.StokDegisimViewList;

import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class StokDegisimListAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<STOK_DEGISIM_TALEPLERI> list;
    Activity activity;
    Context context;


    public StokDegisimListAdapter(Activity activity, List<STOK_DEGISIM_TALEPLERI> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_stok_degisim, null);

        TextView txtStokAdi = (TextView) satirView.findViewById(R.id.txtStokAdi);
        TextView txtKod = (TextView) satirView.findViewById(R.id.txtKod);
        TextView txtbarkod = (TextView) satirView.findViewById(R.id.txtBarkod);
        Button btnEksi = (Button) satirView.findViewById(R.id.btnEksi);
        Button btnArti = (Button) satirView.findViewById(R.id.btnArti);
        Button btnSil = (Button) satirView.findViewById(R.id.btnSil);
        Button btnDuzenle = (Button) satirView.findViewById(R.id.btnDuzenle);
        EditText txtMiktar = (EditText) satirView.findViewById(R.id.txtMiktar);


        STOK_DEGISIM_TALEPLERI cari = list.get(i);

        txtStokAdi.setText(cari.getStok_degisim_adi());
        txtKod.setText(cari.getStok_degisim_kod());
        txtbarkod.setText(cari.getStok_degisim_barkod());

        txtMiktar.setText(String.valueOf(cari.getStok_degisim_barkod_miktar()));


        btnArti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int miktar = Integer.parseInt(txtMiktar.getText().toString());
                miktar = miktar + 5;
                cari.setStok_degisim_barkod_miktar(miktar);
                txtMiktar.setText(String.valueOf(miktar));


            }
        });


        btnEksi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int miktar = Integer.parseInt((txtMiktar.getText().toString()));
                if (miktar <= 1) {
                    Toast.makeText(activity, "Miktar 1 den küçük olamaz!", Toast.LENGTH_SHORT).show();
                    return;
                }
                miktar = miktar - 5;
                cari.setStok_degisim_barkod_miktar(miktar);
                txtMiktar.setText(String.valueOf(miktar));


            }
        });


        txtStokAdi.setText(cari.getStok_degisim_adi());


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


                cari.setStok_degisim_barkod_miktar(Integer.valueOf(txtMiktar.getText().toString()));

            }
        });

        btnDuzenle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ActivityStokDegisim.sendDataBarkod(cari.getStok_degisim_barkod());
                ActivityStokDegisim.sendIndex(i);
                ActivityStokDegisim.sendData(cari);
                list.remove(cari);
                notifyDataSetChanged();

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
        return satirView;
    }

    public static boolean isEmptyString(String string) {
        return string == null || string.isEmpty();
    }

}
