package com.example.petkommobilapp.ADAPTER;

import android.annotation.SuppressLint;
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

import androidx.drawerlayout.widget.DrawerLayout;

import com.example.petkommobilapp.ActivityStok;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.FRAGMENT.FragmentStok;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.PetkomCariViewList;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;

import java.text.NumberFormat;
import java.util.List;

public class PetkomCariListAdapter extends BaseAdapter {

    private DrawerLayout drawerLayout;
    LayoutInflater layoutInflater;
    List<PetkomCariViewList> list;
    Activity activity;
    Context context;

    public PetkomCariListAdapter(Activity activity, List<PetkomCariViewList> mlist, Context mContext) {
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

    @SuppressLint("SetTextI18n")
    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        final View satirView;
        satirView = layoutInflater.inflate(R.layout.custom_petkom_cari_list_adapter, null);

        TextView txtUnvan = (TextView) satirView.findViewById(R.id.txtUnvan);
        TextView txtAdSoyad = (TextView) satirView.findViewById(R.id.txtAdSoyad);
        TextView txtAylikOdeme = (TextView) satirView.findViewById(R.id.txtAylikOdeme);
        TextView txtAylikOdeme2 = (TextView) satirView.findViewById(R.id.txtAylikOdeme2);
        TextView txtKapora = (TextView) satirView.findViewById(R.id.txtKapora);
        TextView txtKrediLimiti = (TextView) satirView.findViewById(R.id.txtKrediLimiti);
        TextView txtBaslangicTarih = (TextView) satirView.findViewById(R.id.txtBaslangicTarih);
        TextView txtTelefon = (TextView) satirView.findViewById(R.id.txtTelefon);
        TextView txtEmail = (TextView) satirView.findViewById(R.id.txtEmail);
        TextView txtAdres = (TextView) satirView.findViewById(R.id.txtAdres);
        TextView txtAciklama = (TextView) satirView.findViewById(R.id.txtAciklama);
        TextView txtNot = (TextView) satirView.findViewById(R.id.txtNot);
        TextView txtBitisTarih = (TextView) satirView.findViewById(R.id.txtBitisTarih);


        PetkomCariViewList cari = list.get(i);


        txtUnvan.setText(cari.getCari_unvan1());
        txtAdSoyad.setText(String.valueOf(cari.getCari_sahis_adi() + " " + cari.getCari_sahis_soyadi()));
        txtTelefon.setText(cari.getCari_tel1());
        txtEmail.setText(cari.getCari_email());
        txtAdres.setText(cari.getCari_adres1());

        if (cari.getPetkom_cari() != null) {
            txtAciklama.setText(cari.petkom_cari.getAciklama());
            txtNot.setText(cari.petkom_cari.getNot());
            txtBitisTarih.setText("Bitiş Tarih : " + cari.getBitis_tarih_str());
            NumberFormat format = NumberFormat.getCurrencyInstance();
            if (cari.petkom_cari.getAylik_odeme_tutari() != null) {
                String formattedAmount = format.format(cari.petkom_cari.getAylik_odeme_tutari());
                txtAylikOdeme.setText("AYLIK : " + formattedAmount);
                txtAylikOdeme2.setText("AYLIK : " + formattedAmount);
            }else{
                txtAylikOdeme.setText("AYLIK : 0");
                txtAylikOdeme2.setText("AYLIK : 0");
            }

            txtKapora.setText("KAPORA : " + String.valueOf(cari.petkom_cari.getKapora()));
            txtKrediLimiti.setText("K.LİMİT : " + String.valueOf(cari.petkom_cari.getKredi_tutari()));
            txtBaslangicTarih.setText("Bas.Tarih : " + cari.getBaslangic_tarih_str());

            if (cari.isAlindi())
                txtAylikOdeme.setTextColor(Color.RED);
            else
                txtAylikOdeme.setTextColor(Color.GRAY);

            if (cari.getKalan_gun() < 30)
                txtBitisTarih.setTextColor(Color.RED);
        }


        return satirView;
    }
}
