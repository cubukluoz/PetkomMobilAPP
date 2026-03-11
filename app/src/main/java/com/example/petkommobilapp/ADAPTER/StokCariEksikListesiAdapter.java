package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.drawerlayout.widget.DrawerLayout;

import com.example.petkommobilapp.ActivityCariStokEksikListesi;
import com.example.petkommobilapp.ActivityStokEksikHareketListesi;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.CariRepository;
import com.example.petkommobilapp.REPOSITORY.StokEksikRepository;
import com.example.petkommobilapp.VIEW.CariBakiyeView;
import com.example.petkommobilapp.VIEW.viewStokCariEksikListesi;

import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class StokCariEksikListesiAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<viewStokCariEksikListesi> list;
    Activity activity;
    Context context;

    public StokCariEksikListesiAdapter(Activity activity, List<viewStokCariEksikListesi> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_stok_cari_eksik_list_adapter, null);

        TextView txtCariKod = (TextView) satirView.findViewById(R.id.txtCariKod);
        TextView txtCariUnvan = (TextView) satirView.findViewById(R.id.txtCariUnvan);
        TextView txtTel = (TextView) satirView.findViewById(R.id.txtTel);
        TextView txtEmail = (TextView) satirView.findViewById(R.id.txtEmail);
        TextView txtPaket = (TextView) satirView.findViewById(R.id.txtPaket);
        Button btnDuzenle = (Button) satirView.findViewById(R.id.btnDuzenle);
        Button btnSil = (Button) satirView.findViewById(R.id.btnSil);


        viewStokCariEksikListesi cari = list.get(i);


        txtCariKod.setText(cari.getCari_kod());
        txtCariUnvan.setText(cari.getCari_unvan());
        txtTel.setText(cari.getCari_tel1());
        txtEmail.setText(cari.getCari_email());
        if (cari.getPaket() == 0) {
            txtPaket.setText(cari.getPaket_str());
            txtPaket.setTextColor(Color.RED);
        } else if (cari.getPaket() == 1) {
            txtPaket.setText(cari.getPaket_str());
            txtPaket.setTextColor(Color.BLUE);
        } else if (cari.getPaket() == 2) {
            txtPaket.setText(cari.getPaket_str());
            txtPaket.setTextColor(Color.GREEN);
        }

        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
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
                                StokEksikRepository repo = new StokEksikRepository();

                                repo.bekleyen_delete(cari.getCari_kod());

                                list.remove(i);
                                notifyDataSetChanged();
                            }
                        })
                        .show();

            }
        });

        btnDuzenle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(activity, ActivityStokEksikHareketListesi.class);
                intent.putExtra("cariKod", cari.getCari_kod());
                intent.putExtra("cariUnvan", cari.getCari_unvan());
                activity.startActivity(intent);
            }
        });

        return satirView;
    }
}
