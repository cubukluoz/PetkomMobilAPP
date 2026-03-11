package com.example.petkommobilapp.ADAPTER;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.drawerlayout.widget.DrawerLayout;


import com.example.petkommobilapp.FRAGMENT.SiparisUrunFragment;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.VIEW.FaturaHareketView;

import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class StokListesiAdapter4 extends BaseAdapter {

    private DrawerLayout drawerLayout;

    static EditText txtMiktar1;
    Button btnDuzenle;
    LayoutInflater layoutInflater;
    List<FaturaHareketView> list;
    Activity activity;
    Context context;

    static int edit = 0;

    public StokListesiAdapter4(Activity activity, List<FaturaHareketView> mlist, Context mContext) {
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
        satirView = layoutInflater.inflate(R.layout.custom_stok_list_adapter4, null);


        LoadFormControl(satirView);

        FaturaHareketView cari = list.get(i);

        TextView txtFthRecno;
        TextView txtStokCinsi;
        TextView txtStokKod;
        EditText txtMiktar;
        EditText txtFiyati;
        TextView txtAraToplam;
        TextView txtIskontoToplam;
        TextView txtYekun;
        TextView txtKdvTutari;
        TextView txtToplamFiyat;
        TextView txtiskonto1;
        TextView txtiskonto2;
        TextView txtiskonto3;
        TextView txtiskonto4;
        TextView txtiskonto5;
        TextView txtStokMiktar;
        ImageView imageView;
        Button btnEksi;
        Button btnArti;
        Button btnSil;


        txtFthRecno = (TextView) satirView.findViewById(R.id.txtFthRecno);
        txtStokCinsi = (TextView) satirView.findViewById(R.id.txtStokCinsi);
        txtStokKod = (TextView) satirView.findViewById(R.id.txtStokKod);
        txtMiktar = (EditText) satirView.findViewById(R.id.txtMiktar);
        txtFiyati = (EditText) satirView.findViewById(R.id.txtFiyat);


        txtAraToplam = (TextView) satirView.findViewById(R.id.txtAraToplam);
        txtIskontoToplam = (TextView) satirView.findViewById(R.id.txtIskontoToplam);
        txtYekun = (TextView) satirView.findViewById(R.id.txtYekun);
        txtKdvTutari = (TextView) satirView.findViewById(R.id.txtKdvTutari);
        txtToplamFiyat = (TextView) satirView.findViewById(R.id.txtGenelToplam);

        txtiskonto1 = (TextView) satirView.findViewById(R.id.txtIskonto1);
        txtiskonto2 = (TextView) satirView.findViewById(R.id.txtIskonto2);
        txtiskonto3 = (TextView) satirView.findViewById(R.id.txtIskonto3);
        txtiskonto4 = (TextView) satirView.findViewById(R.id.txtIskonto4);
        txtiskonto5 = (TextView) satirView.findViewById(R.id.txtIskonto5);

        txtStokMiktar = (TextView) satirView.findViewById(R.id.txtStokMiktari);


        imageView = (ImageView) satirView.findViewById(R.id.imageView);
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
                cari.setFth_miktar(miktar);
                txtMiktar.setText(String.valueOf(miktar));


                if (!HelpersRepository.isEmptyString(txtiskonto1.getText().toString()))
                    cari.setFth_iskonto1(Double.parseDouble(txtiskonto1.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtiskonto2.getText().toString()))
                    cari.setFth_iskonto2(Double.parseDouble(txtiskonto2.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtiskonto3.getText().toString()))
                    cari.setFth_iskonto3(Double.parseDouble(txtiskonto3.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtiskonto4.getText().toString()))
                    cari.setFth_iskonto4(Double.parseDouble(txtiskonto4.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtiskonto5.getText().toString()))
                    cari.setFth_iskonto5(Double.parseDouble(txtiskonto5.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString()))
                    cari.setFth_miktar(Double.parseDouble(txtMiktar.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtFiyati.getText().toString()))
                    cari.setFth_fiyati(Double.parseDouble(txtFiyati.getText().toString()));

                cari.hesaplama();

                txtToplamFiyat.setText("Toplam Fiyat :" + String.valueOf(cari.getFth_tutari2()));
                txtIskontoToplam.setText("İskonto Tutarı:" + String.valueOf(cari.getFth_iskonto_tutari()));
                txtYekun.setText("Yekün:" + String.valueOf(cari.getFth_tutari3()));
                txtKdvTutari.setText("Kdv Tutarı:" + String.valueOf(cari.getFth_kdv_tutari()));
                txtAraToplam.setText("Ara Toplam:" + String.valueOf(cari.getFth_tutari3()));

                txtiskonto1.setText(String.valueOf(cari.getFth_iskonto1()));
                txtiskonto2.setText(String.valueOf(cari.getFth_iskonto2()));
                txtiskonto3.setText(String.valueOf(cari.getFth_iskonto3()));
                txtiskonto4.setText(String.valueOf(cari.getFth_iskonto4()));
                txtiskonto5.setText(String.valueOf(cari.getFth_iskonto5()));

                SiparisUrunFragment.SendDataOzet();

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

                if (!HelpersRepository.isEmptyString(txtiskonto1.getText().toString()))
                    cari.setFth_iskonto1(Double.parseDouble(txtiskonto1.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtiskonto2.getText().toString()))
                    cari.setFth_iskonto2(Double.parseDouble(txtiskonto2.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtiskonto3.getText().toString()))
                    cari.setFth_iskonto3(Double.parseDouble(txtiskonto3.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtiskonto4.getText().toString()))
                    cari.setFth_iskonto4(Double.parseDouble(txtiskonto4.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtiskonto5.getText().toString()))
                    cari.setFth_iskonto5(Double.parseDouble(txtiskonto5.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtMiktar.getText().toString()))
                    cari.setFth_miktar(Double.parseDouble(txtMiktar.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtFiyati.getText().toString()))
                    cari.setFth_fiyati(Double.parseDouble(txtFiyati.getText().toString()));

                cari.hesaplama();

                txtToplamFiyat.setText("Toplam Fiyat :" + String.valueOf(cari.getFth_tutari2()));
                txtIskontoToplam.setText("İskonto Tutarı:" + String.valueOf(cari.getFth_iskonto_tutari()));
                txtYekun.setText("Yekün:" + String.valueOf(cari.getFth_tutari3()));
                txtKdvTutari.setText("Kdv Tutarı:" + String.valueOf(cari.getFth_kdv_tutari()));
                txtAraToplam.setText("Ara Toplam:" + String.valueOf(cari.getFth_tutari3()));

                txtiskonto1.setText(String.valueOf(cari.getFth_iskonto1()));
                txtiskonto2.setText(String.valueOf(cari.getFth_iskonto2()));
                txtiskonto3.setText(String.valueOf(cari.getFth_iskonto3()));
                txtiskonto4.setText(String.valueOf(cari.getFth_iskonto4()));
                txtiskonto5.setText(String.valueOf(cari.getFth_iskonto5()));

                SiparisUrunFragment.SendDataOzet();

            }
        });


        cari.hesaplama();

        txtStokCinsi.setText(cari.getFth_stokcinsi());
        txtStokKod.setText(cari.getFth_stokkodu());
        txtMiktar.setText(String.valueOf(cari.getFth_miktar()));
        txtFiyati.setText(String.valueOf(cari.getFth_fiyati()));

        txtToplamFiyat.setText("Toplam Fiyat :" + String.valueOf(cari.getFth_tutari2()));
        txtIskontoToplam.setText("İskonto Tutarı:" + String.valueOf(cari.getFth_iskonto_tutari()));
        txtYekun.setText("Yekün:" + String.valueOf(cari.getFth_tutari3()));
        txtKdvTutari.setText("Kdv Tutarı:" + String.valueOf(cari.getFth_kdv_tutari()));
        txtAraToplam.setText("Ara Toplam:" + String.valueOf(cari.getFth_tutari3()));

        txtStokMiktar.setText("Bakiye:" + String.valueOf(cari.getStok_bakiye()));

        txtFthRecno.setText(String.valueOf(cari.getFth_recno()));

        txtiskonto1.setText(String.valueOf(cari.getFth_iskonto1()));
        txtiskonto2.setText(String.valueOf(cari.getFth_iskonto2()));
        txtiskonto3.setText(String.valueOf(cari.getFth_iskonto3()));
        txtiskonto4.setText(String.valueOf(cari.getFth_iskonto4()));
        txtiskonto5.setText(String.valueOf(cari.getFth_iskonto5()));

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

                                                SiparisUrunFragment.AdapterUpdate();
                                                SiparisUrunFragment.SendDataOzet();
                                                sweetAlertDialog.cancel();

                                            }
                                        })
                                        .show();

                            }
                        })
                        .show();
            }
        });

        btnDuzenle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                final Dialog dialog1 = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
                dialog1.setContentView(R.layout.custom_dailog_fatura_fiyat_degistir);

                EditText txtFiyat1 = (EditText) dialog1.findViewById(R.id.txtFiyat1);
                EditText txtMiktar1 = (EditText) dialog1.findViewById(R.id.txtMiktar1);
                EditText txtAlisFiyat = (EditText) dialog1.findViewById(R.id.txtAlisFiyat);
                EditText txtMaliyetFiyat = (EditText) dialog1.findViewById(R.id.txtMaliyetFiyat);
                EditText txtIskonto11 = (EditText) dialog1.findViewById(R.id.txtIskonto11);
                EditText txtIskonto21 = (EditText) dialog1.findViewById(R.id.txtIskonto21);
                EditText txtIskonto31 = (EditText) dialog1.findViewById(R.id.txtIskonto31);
                EditText txtIskonto41 = (EditText) dialog1.findViewById(R.id.txtIskonto41);
                EditText txtIskonto51 = (EditText) dialog1.findViewById(R.id.txtIskonto51);

                Button btnTamamla = (Button) dialog1.findViewById(R.id.btnTamam);

                txtFiyat1.setText(String.valueOf(cari.getFth_fiyati()));
                txtMiktar1.setText(String.valueOf(cari.getFth_miktar()));
                txtIskonto11.setText(String.valueOf(cari.getFth_iskonto1()));
                txtIskonto21.setText(String.valueOf(cari.getFth_iskonto2()));
                txtIskonto31.setText(String.valueOf(cari.getFth_iskonto3()));
                txtIskonto41.setText(String.valueOf(cari.getFth_iskonto4()));
                txtIskonto51.setText(String.valueOf(cari.getFth_iskonto5()));
                txtAlisFiyat.setText(String.valueOf(cari.getAlis_fiyat()));
                txtMaliyetFiyat.setText(String.valueOf(cari.getMaliyet_fiyat()));


                TextView txtYekun1 = (TextView) dialog1.findViewById(R.id.txtYekun1);
                TextView txtIskontoToplam1 = (TextView) dialog1.findViewById(R.id.txtIskontoToplam1);
                TextView txtAraToplam1 = (TextView) dialog1.findViewById(R.id.txtAraToplam1);
                TextView txtKdvTutari1 = (TextView) dialog1.findViewById(R.id.txtKdvTutari1);
                TextView txtGenelToplam1 = (TextView) dialog1.findViewById(R.id.txtGenelToplam1);


                if (!HelpersRepository.isEmptyString(txtIskonto11.getText().toString()))
                    cari.setFth_iskonto1(Double.parseDouble(txtIskonto11.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtIskonto21.getText().toString()))
                    cari.setFth_iskonto2(Double.parseDouble(txtIskonto21.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtIskonto31.getText().toString()))
                    cari.setFth_iskonto3(Double.parseDouble(txtIskonto31.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtIskonto41.getText().toString()))
                    cari.setFth_iskonto4(Double.parseDouble(txtIskonto41.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtIskonto51.getText().toString()))
                    cari.setFth_iskonto5(Double.parseDouble(txtIskonto51.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtMiktar1.getText().toString()))
                    cari.setFth_miktar(Double.parseDouble(txtMiktar1.getText().toString()));

                if (!HelpersRepository.isEmptyString(txtFiyat1.getText().toString()))
                    cari.setFth_fiyati(Double.parseDouble(txtFiyat1.getText().toString()));

                cari.hesaplama();

                txtGenelToplam1.setText("Toplam Fiyat :" + String.valueOf(cari.getFth_tutari2()));
                txtIskontoToplam1.setText("İskonto Tutarı:" + String.valueOf(cari.getFth_iskonto_tutari()));
                txtYekun1.setText("Yekün:" + String.valueOf(cari.getFth_tutari3()));
                txtKdvTutari1.setText("Kdv Tutarı:" + String.valueOf(cari.getFth_kdv_tutari()));
                txtAraToplam1.setText("Ara Toplam:" + String.valueOf(cari.getFth_tutari3()));

                txtiskonto1.setText(String.valueOf(cari.getFth_iskonto1()));
                txtiskonto2.setText(String.valueOf(cari.getFth_iskonto2()));
                txtiskonto3.setText(String.valueOf(cari.getFth_iskonto3()));
                txtiskonto4.setText(String.valueOf(cari.getFth_iskonto4()));
                txtiskonto5.setText(String.valueOf(cari.getFth_iskonto5()));

                btnTamamla.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {


                        //SiparisUrunFragment.AdapterUpdate();
                        txtiskonto1.setText(String.valueOf(cari.getFth_iskonto1()));
                        txtiskonto2.setText(String.valueOf(cari.getFth_iskonto2()));
                        txtiskonto3.setText(String.valueOf(cari.getFth_iskonto3()));
                        txtiskonto4.setText(String.valueOf(cari.getFth_iskonto4()));
                        txtiskonto5.setText(String.valueOf(cari.getFth_iskonto5()));

                        cari.hesaplama();

                        SiparisUrunFragment.SendDataOzet();
                        dialog1.dismiss();
                    }
                });


                txtFiyat1.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if (!HelpersRepository.isEmptyString(txtIskonto11.getText().toString()))
                            cari.setFth_iskonto1(Double.parseDouble(txtIskonto11.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto21.getText().toString()))
                            cari.setFth_iskonto2(Double.parseDouble(txtIskonto21.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto31.getText().toString()))
                            cari.setFth_iskonto3(Double.parseDouble(txtIskonto31.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto41.getText().toString()))
                            cari.setFth_iskonto4(Double.parseDouble(txtIskonto41.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto51.getText().toString()))
                            cari.setFth_iskonto5(Double.parseDouble(txtIskonto51.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtMiktar1.getText().toString()))
                            cari.setFth_miktar(Double.parseDouble(txtMiktar1.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtFiyat1.getText().toString()))
                            cari.setFth_fiyati(Double.parseDouble(txtFiyat1.getText().toString()));

                        cari.hesaplama();

                        txtGenelToplam1.setText("Toplam Fiyat :" + String.valueOf(cari.getFth_tutari2()));
                        txtIskontoToplam1.setText("İskonto Tutarı:" + String.valueOf(cari.getFth_iskonto_tutari()));
                        txtYekun1.setText("Yekün:" + String.valueOf(cari.getFth_tutari3()));
                        txtKdvTutari1.setText("Kdv Tutarı:" + String.valueOf(cari.getFth_kdv_tutari()));
                        txtAraToplam1.setText("Ara Toplam:" + String.valueOf(cari.getFth_tutari3()));
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });

                txtMiktar1.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if (!HelpersRepository.isEmptyString(txtIskonto11.getText().toString()))
                            cari.setFth_iskonto1(Double.parseDouble(txtIskonto11.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto21.getText().toString()))
                            cari.setFth_iskonto2(Double.parseDouble(txtIskonto21.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto31.getText().toString()))
                            cari.setFth_iskonto3(Double.parseDouble(txtIskonto31.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto41.getText().toString()))
                            cari.setFth_iskonto4(Double.parseDouble(txtIskonto41.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto51.getText().toString()))
                            cari.setFth_iskonto5(Double.parseDouble(txtIskonto51.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtMiktar1.getText().toString()))
                            cari.setFth_miktar(Double.parseDouble(txtMiktar1.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtFiyat1.getText().toString()))
                            cari.setFth_fiyati(Double.parseDouble(txtFiyat1.getText().toString()));

                        cari.hesaplama();

                        txtGenelToplam1.setText("Toplam Fiyat :" + String.valueOf(cari.getFth_tutari2()));
                        txtIskontoToplam1.setText("İskonto Tutarı:" + String.valueOf(cari.getFth_iskonto_tutari()));
                        txtYekun1.setText("Yekün:" + String.valueOf(cari.getFth_tutari3()));
                        txtKdvTutari1.setText("Kdv Tutarı:" + String.valueOf(cari.getFth_kdv_tutari()));
                        txtAraToplam1.setText("Ara Toplam:" + String.valueOf(cari.getFth_tutari3()));
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });

                txtIskonto11.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if (!HelpersRepository.isEmptyString(txtIskonto11.getText().toString()))
                            cari.setFth_iskonto1(Double.parseDouble(txtIskonto11.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto21.getText().toString()))
                            cari.setFth_iskonto2(Double.parseDouble(txtIskonto21.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto31.getText().toString()))
                            cari.setFth_iskonto3(Double.parseDouble(txtIskonto31.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto41.getText().toString()))
                            cari.setFth_iskonto4(Double.parseDouble(txtIskonto41.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto51.getText().toString()))
                            cari.setFth_iskonto5(Double.parseDouble(txtIskonto51.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtMiktar1.getText().toString()))
                            cari.setFth_miktar(Double.parseDouble(txtMiktar1.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtFiyat1.getText().toString()))
                            cari.setFth_fiyati(Double.parseDouble(txtFiyat1.getText().toString()));

                        cari.hesaplama();

                        txtGenelToplam1.setText("Toplam Fiyat :" + String.valueOf(cari.getFth_tutari2()));
                        txtIskontoToplam1.setText("İskonto Tutarı:" + String.valueOf(cari.getFth_iskonto_tutari()));
                        txtYekun1.setText("Yekün:" + String.valueOf(cari.getFth_tutari3()));
                        txtKdvTutari1.setText("Kdv Tutarı:" + String.valueOf(cari.getFth_kdv_tutari()));
                        txtAraToplam1.setText("Ara Toplam:" + String.valueOf(cari.getFth_tutari3()));

                        txtiskonto1.setText(String.valueOf(cari.getFth_iskonto1()));
                        txtiskonto2.setText(String.valueOf(cari.getFth_iskonto2()));
                        txtiskonto3.setText(String.valueOf(cari.getFth_iskonto3()));
                        txtiskonto4.setText(String.valueOf(cari.getFth_iskonto4()));
                        txtiskonto5.setText(String.valueOf(cari.getFth_iskonto5()));
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });

                txtIskonto21.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if (!HelpersRepository.isEmptyString(txtIskonto11.getText().toString()))
                            cari.setFth_iskonto1(Double.parseDouble(txtIskonto11.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto21.getText().toString()))
                            cari.setFth_iskonto2(Double.parseDouble(txtIskonto21.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto31.getText().toString()))
                            cari.setFth_iskonto3(Double.parseDouble(txtIskonto31.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto41.getText().toString()))
                            cari.setFth_iskonto4(Double.parseDouble(txtIskonto41.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto51.getText().toString()))
                            cari.setFth_iskonto5(Double.parseDouble(txtIskonto51.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtMiktar1.getText().toString()))
                            cari.setFth_miktar(Double.parseDouble(txtMiktar1.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtFiyat1.getText().toString()))
                            cari.setFth_fiyati(Double.parseDouble(txtFiyat1.getText().toString()));

                        cari.hesaplama();

                        txtGenelToplam1.setText("Toplam Fiyat :" + String.valueOf(cari.getFth_tutari2()));
                        txtIskontoToplam1.setText("İskonto Tutarı:" + String.valueOf(cari.getFth_iskonto_tutari()));
                        txtYekun1.setText("Yekün:" + String.valueOf(cari.getFth_tutari3()));
                        txtKdvTutari1.setText("Kdv Tutarı:" + String.valueOf(cari.getFth_kdv_tutari()));
                        txtAraToplam1.setText("Ara Toplam:" + String.valueOf(cari.getFth_tutari3()));

                        txtiskonto1.setText(String.valueOf(cari.getFth_iskonto1()));
                        txtiskonto2.setText(String.valueOf(cari.getFth_iskonto2()));
                        txtiskonto3.setText(String.valueOf(cari.getFth_iskonto3()));
                        txtiskonto4.setText(String.valueOf(cari.getFth_iskonto4()));
                        txtiskonto5.setText(String.valueOf(cari.getFth_iskonto5()));
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });

                txtIskonto31.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if (!HelpersRepository.isEmptyString(txtIskonto11.getText().toString()))
                            cari.setFth_iskonto1(Double.parseDouble(txtIskonto11.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto21.getText().toString()))
                            cari.setFth_iskonto2(Double.parseDouble(txtIskonto21.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto31.getText().toString()))
                            cari.setFth_iskonto3(Double.parseDouble(txtIskonto31.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto41.getText().toString()))
                            cari.setFth_iskonto4(Double.parseDouble(txtIskonto41.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto51.getText().toString()))
                            cari.setFth_iskonto5(Double.parseDouble(txtIskonto51.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtMiktar1.getText().toString()))
                            cari.setFth_miktar(Double.parseDouble(txtMiktar1.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtFiyat1.getText().toString()))
                            cari.setFth_fiyati(Double.parseDouble(txtFiyat1.getText().toString()));

                        cari.hesaplama();

                        txtGenelToplam1.setText("Toplam Fiyat :" + String.valueOf(cari.getFth_tutari2()));
                        txtIskontoToplam1.setText("İskonto Tutarı:" + String.valueOf(cari.getFth_iskonto_tutari()));
                        txtYekun1.setText("Yekün:" + String.valueOf(cari.getFth_tutari3()));
                        txtKdvTutari1.setText("Kdv Tutarı:" + String.valueOf(cari.getFth_kdv_tutari()));
                        txtAraToplam1.setText("Ara Toplam:" + String.valueOf(cari.getFth_tutari3()));

                        txtiskonto1.setText(String.valueOf(cari.getFth_iskonto1()));
                        txtiskonto2.setText(String.valueOf(cari.getFth_iskonto2()));
                        txtiskonto3.setText(String.valueOf(cari.getFth_iskonto3()));
                        txtiskonto4.setText(String.valueOf(cari.getFth_iskonto4()));
                        txtiskonto5.setText(String.valueOf(cari.getFth_iskonto5()));
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });

                txtIskonto41.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if (!HelpersRepository.isEmptyString(txtIskonto11.getText().toString()))
                            cari.setFth_iskonto1(Double.parseDouble(txtIskonto11.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto21.getText().toString()))
                            cari.setFth_iskonto2(Double.parseDouble(txtIskonto21.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto31.getText().toString()))
                            cari.setFth_iskonto3(Double.parseDouble(txtIskonto31.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto41.getText().toString()))
                            cari.setFth_iskonto4(Double.parseDouble(txtIskonto41.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto51.getText().toString()))
                            cari.setFth_iskonto5(Double.parseDouble(txtIskonto51.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtMiktar1.getText().toString()))
                            cari.setFth_miktar(Double.parseDouble(txtMiktar1.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtFiyat1.getText().toString()))
                            cari.setFth_fiyati(Double.parseDouble(txtFiyat1.getText().toString()));

                        cari.hesaplama();

                        txtGenelToplam1.setText("Toplam Fiyat :" + String.valueOf(cari.getFth_tutari2()));
                        txtIskontoToplam1.setText("İskonto Tutarı:" + String.valueOf(cari.getFth_iskonto_tutari()));
                        txtYekun1.setText("Yekün:" + String.valueOf(cari.getFth_tutari3()));
                        txtKdvTutari1.setText("Kdv Tutarı:" + String.valueOf(cari.getFth_kdv_tutari()));
                        txtAraToplam1.setText("Ara Toplam:" + String.valueOf(cari.getFth_tutari3()));

                        txtiskonto1.setText(String.valueOf(cari.getFth_iskonto1()));
                        txtiskonto2.setText(String.valueOf(cari.getFth_iskonto2()));
                        txtiskonto3.setText(String.valueOf(cari.getFth_iskonto3()));
                        txtiskonto4.setText(String.valueOf(cari.getFth_iskonto4()));
                        txtiskonto5.setText(String.valueOf(cari.getFth_iskonto5()));
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });

                txtIskonto51.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        if (!HelpersRepository.isEmptyString(txtIskonto11.getText().toString()))
                            cari.setFth_iskonto1(Double.parseDouble(txtIskonto11.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto21.getText().toString()))
                            cari.setFth_iskonto2(Double.parseDouble(txtIskonto21.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto31.getText().toString()))
                            cari.setFth_iskonto3(Double.parseDouble(txtIskonto31.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto41.getText().toString()))
                            cari.setFth_iskonto4(Double.parseDouble(txtIskonto41.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtIskonto51.getText().toString()))
                            cari.setFth_iskonto5(Double.parseDouble(txtIskonto51.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtMiktar1.getText().toString()))
                            cari.setFth_miktar(Double.parseDouble(txtMiktar1.getText().toString()));

                        if (!HelpersRepository.isEmptyString(txtFiyat1.getText().toString()))
                            cari.setFth_fiyati(Double.parseDouble(txtFiyat1.getText().toString()));

                        cari.hesaplama();

                        txtGenelToplam1.setText("Toplam Fiyat :" + String.valueOf(cari.getFth_tutari2()));
                        txtIskontoToplam1.setText("İskonto Tutarı:" + String.valueOf(cari.getFth_iskonto_tutari()));
                        txtYekun1.setText("Yekün:" + String.valueOf(cari.getFth_tutari3()));
                        txtKdvTutari1.setText("Kdv Tutarı:" + String.valueOf(cari.getFth_kdv_tutari()));
                        txtAraToplam1.setText("Ara Toplam:" + String.valueOf(cari.getFth_tutari3()));

                        txtiskonto1.setText(String.valueOf(cari.getFth_iskonto1()));
                        txtiskonto2.setText(String.valueOf(cari.getFth_iskonto2()));
                        txtiskonto3.setText(String.valueOf(cari.getFth_iskonto3()));
                        txtiskonto4.setText(String.valueOf(cari.getFth_iskonto4()));
                        txtiskonto5.setText(String.valueOf(cari.getFth_iskonto5()));
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {

                    }
                });


                txtMiktar1.setText("");
                txtMiktar1.requestFocus();
                txtMiktar1.performClick();
                dialog1.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);



                dialog1.show();
            }
        });

        txtMiktar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.toString().contains("\n")) {
                    String miktar = txtMiktar.getText().toString().replace("\n", "");
                    cari.setFth_miktar(Double.valueOf(miktar));
                    cari.hesaplama();
                    HelpersRepository.hideKeyboard(activity);
                    SiparisUrunFragment.SendDataOzet();
                    txtFiyati.setFocusable(false);
                    txtMiktar.setFocusable(false);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        txtFiyati.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (charSequence.toString().contains("\n")) {
                    String fiyat = txtFiyati.getText().toString().replace("\n", "");
                    cari.setFth_fiyati(Double.valueOf(fiyat));
                    cari.hesaplama();
                    HelpersRepository.hideKeyboard(activity);
                    SiparisUrunFragment.SendDataOzet();
                    txtFiyati.setFocusable(false);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        //btnDuzenle.performClick();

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

    public void showEdit() {
        btnDuzenle.performClick();
        //txtMiktar1.requestFocus();
    }

}
