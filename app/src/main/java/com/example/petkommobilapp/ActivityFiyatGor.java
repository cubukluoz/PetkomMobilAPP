package com.example.petkommobilapp;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;


import com.example.petkommobilapp.ADAPTER.FiyatGorAdapter;
import com.example.petkommobilapp.ADAPTER.StokListesiAdapter;
import com.example.petkommobilapp.FRAGMENT.FragmentStok;
import com.example.petkommobilapp.FRAGMENT.Fragment_Dialog_Barcode;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.StokEksikRepository;
import com.example.petkommobilapp.VIEW.Kullanicilar;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;

import java.util.ArrayList;
import java.util.List;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityFiyatGor extends AppCompatActivity {

    static Activity activity;
    static Context context;
    Button btnOkut, btnAra;
    EditText txtArama;
    static StokEksikRepository proRepo;
    static List<StokEksikListesiView> _list;
    private static ListView exampleRecyclerView;
    static CheckBox chkIceren;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fiyat_gor);


        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        activity = this;
        context = getApplicationContext();
        proRepo = new StokEksikRepository();
        _list = new ArrayList<>();

        btnOkut = (Button) findViewById(R.id.btnOkut);
        btnAra = (Button) findViewById(R.id.btnAra);
        btnOkut.setBackgroundColor(Color.TRANSPARENT);
        exampleRecyclerView = (ListView) findViewById(R.id.list_item);
        txtArama = (EditText) findViewById(R.id.txtArama);
        chkIceren = (CheckBox) findViewById(R.id.chkIceren);


        btnOkut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DialogFragment dialogFragment = new Fragment_Dialog_Barcode();
                Fragment_Dialog_Barcode.ARG_PARAM3 = "ActivityFiyatGor";
                dialogFragment.show(getSupportFragmentManager(), "dialog");
            }
        });


        txtArama.setImeActionLabel("Ara", KeyEvent.KEYCODE_ENTER);
        txtArama.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View view, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() == KeyEvent.ACTION_DOWN) {
                    switch (i) {
                        case KeyEvent.KEYCODE_DPAD_CENTER:
                        case KeyEvent.KEYCODE_ENTER:
                            sendData(txtArama.getText().toString());
                            txtArama.setText("");
                            return true;
                        default:
                            break;
                    }
                }
                return false;
            }


        });


        btnAra.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sendData2(txtArama.getText().toString());
                txtArama.setText("");
            }
        });


        txtArama.requestFocus();
        txtArama.selectAll();

    }


    public static void sendData(String resultData) {


        StokEksikListesiView result = proRepo.getStokEksikBarkod(resultData);
        if (result != null) {
            _list.add(0, result);
            //Toast.makeText(activity, String.valueOf(result.getStok_fiyati1()), Toast.LENGTH_SHORT).show();
            FiyatGorAdapter adaptor = new FiyatGorAdapter(activity, _list, context, false, false);
            exampleRecyclerView.setAdapter(adaptor);
            HelpersRepository.hideKeyboard(activity);
        } else {
            Toast.makeText(activity, "Stok Bulunamadı", Toast.LENGTH_SHORT).show();
            Kullanicilar _plasiyer = HelpersRepository.isLogin();
            if (_plasiyer.getYetki() == 1) {

                new SweetAlertDialog(activity, SweetAlertDialog.WARNING_TYPE)
                        .setTitleText("Dikkat!")
                        .setContentText(resultData + " " + "Ürün bulunamadı yeni kayıt açmak ister misiniz?")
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
                                Intent intent = new Intent(activity, ActivityStok.class);
                                FragmentStok.ARG_PARAM3 = "FIYAT_GOR";
                                activity.startActivity(intent);

                            }
                        })
                        .show();

            }
        }

    }

    public static void sendData2(String resultData) {
        String aramaTip = "b";
        if (chkIceren.isChecked())
            aramaTip = "i";
        List<StokEksikListesiView> search = proRepo.getStokEksikArama(resultData, aramaTip);
        final Dialog dialog = new Dialog(activity, android.R.style.Theme_Light_NoTitleBar_Fullscreen);
        dialog.setContentView(R.layout.custom_dailog_stok_listesi);

        Button btnKapat = (Button) dialog.findViewById(R.id.btnKapat);
        Button btnTamam = (Button) dialog.findViewById(R.id.btnTamam);
        btnTamam.setVisibility(View.VISIBLE);
        ListView exampleRecyclerView2 = (ListView) dialog.findViewById(R.id.list_item);
        StokListesiAdapter adaptor = new StokListesiAdapter(activity, search, context, false, false);
        exampleRecyclerView2.setAdapter(adaptor);

        btnKapat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        exampleRecyclerView2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                StokEksikListesiView _views = search.get(i);

                if (_views.isSelected()) {
                    _views.setSelected(false);
                } else {
                    _views.setSelected(true);
                }

                adaptor.notifyDataSetChanged();

            }
        });

        btnTamam.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                for (StokEksikListesiView ss :
                        search) {
                    if (ss.isSelected()) {

                        ss.setMiktar(1);
                        _list.add(0, ss);

                    }
                }

                dialog.dismiss();
                FiyatGorAdapter adaptor = new FiyatGorAdapter(activity, _list, context, false, false);
                exampleRecyclerView.setAdapter(adaptor);
                HelpersRepository.hideKeyboard(activity);
            }
        });


        dialog.show();
    }
}