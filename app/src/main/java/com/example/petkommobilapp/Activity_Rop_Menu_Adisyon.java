package com.example.petkommobilapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petkommobilapp.DATA.ADISYON;
import com.example.petkommobilapp.DATA.Fatura;
import com.example.petkommobilapp.DATA.MASA_AKIS;
import com.example.petkommobilapp.DATA.MENU_ADLARI;
import com.example.petkommobilapp.DATA.MENU_URUNLER;
import com.example.petkommobilapp.REPOSITORY.FaturaRepository;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.RopRepository;
import com.example.petkommobilapp.VIEW.FaturaHareketView;
import com.example.petkommobilapp.VIEW.Kullanicilar;

import java.sql.Date;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Activity_Rop_Menu_Adisyon extends AppCompatActivity {
    private static String masa_adi;
    private static int masa_recno;
    private static String menu_adi;
    private static List<MENU_ADLARI> menuList;
    private static List<MENU_URUNLER> menuUrunList;
    public static double toplam_tutar;
    Button btnAdisyon, btnMasalar;
    private static TextView txtToplamTutar, txtMasaAdi;

    private Fatura faturaKart;
    private static List<FaturaHareketView> faturahareketlist;
    private ADISYON adisyon;
    private MASA_AKIS masa_akis;
    private RopRepository ropRepo = new RopRepository();
    private FaturaRepository fatRepo = new FaturaRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);

        setContentView(R.layout.activity_rop_menu_adisyon);


        txtToplamTutar = (TextView) findViewById(R.id.txtToplamTutar);
        txtMasaAdi = (TextView) findViewById(R.id.txtMasaAdi);
        btnMasalar = (Button) findViewById(R.id.btnMasalar);
        btnAdisyon = (Button) findViewById(R.id.btnAdisyon);
        btnAdisyon.setId(masa_recno);

        txtToplamTutar.setText(NumberFormat.getCurrencyInstance().format(toplam_tutar));
        txtMasaAdi.setText(masa_adi);

        menuList = ropRepo.getMenuAdlari();
        addMenu();
        if (adisyon != null && adisyon.getAdisyon_fatno() != 0) {
            //faturaKart = fatRepo.getFatura(String.valueOf(adisyon.getAdisyon_fatno()));
            faturahareketlist = fatRepo.getFatura(String.valueOf(adisyon.getAdisyon_fatno()));
        } else {
            faturaKart = new Fatura();
            faturahareketlist = new ArrayList<>();
        }

        btnMasalar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(Activity_Rop_Menu_Adisyon.this, ActivityRop.class);
                startActivity(intent);
            }
        });
    }

    public static void sendDataMasaRecno(int _masa_recno) {
        masa_recno = _masa_recno;
    }

    public static void sendDataMasaAd(String _masa_adi) {
        masa_adi = _masa_adi;
    }

    public static void sendDataMenuAd(String _menu_adi) {
        menu_adi = _menu_adi;
    }

    public static void sendToplamTutar(double _toplam_tutar) {
        toplam_tutar = _toplam_tutar;
    }

    public void addMenu() {
        final LinearLayout linearLayout = (LinearLayout) findViewById(R.id.lnMenuler);

        for (MENU_ADLARI rr :
                menuList) {
            final Button btnShow = new Button(this);
            btnShow.setText(rr.getMenu_adi());
            btnShow.setId(rr.getMenu_recno());
            btnShow.setTextColor(Color.rgb(0, 0, 0));
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    0.5F
            );
            params.setMargins(30, 20, 30, 20);
            btnShow.setLayoutParams(params);

            linearLayout.addView(btnShow);

            btnShow.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    int count = linearLayout.getChildCount();
                    View view = null;
                    for (int i = 0; i < count; i++) {
                        view = linearLayout.getChildAt(i);
                        //do something with your child element
                        view.setSelected(false);
                    }

                    btnShow.setSelected(true);
                    int id = btnShow.getId();

                    addMenuUrun(id);


                }
            });
        }

    }

    public void addMenuUrun(int id) {
        final LinearLayout linearLayout = (LinearLayout) findViewById(R.id.lnUrunler);
        menuUrunList = ropRepo.getMenuUrunList(id);
        linearLayout.removeAllViews();
        LinearLayout panel = new LinearLayout(this);
        panel.setLayoutParams(
                new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        panel.setOrientation(LinearLayout.HORIZONTAL);
        int count = 1;
        int size = menuUrunList.size();
        boolean mod = (size % 2 == 0);
        for (MENU_URUNLER mm :
                menuUrunList) {

            if (count % 2 == 0) {

                final Button btnShow = new Button(this);
                btnShow.setText(mm.getMenu2_stok_cinsi().trim() + "\n" + String.valueOf(""));

                btnShow.setId(mm.getStok_recno());
                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        0.5F
                );
                params.setMargins(15, 20, 15, 5);

                btnShow.setTextColor(Color.rgb(0, 0, 0));
                btnShow.setLayoutParams(params);


                btnShow.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        //setButtonAdisyonDialog(btnShow.getId());

                    }
                });
                panel.addView(btnShow);

                if (linearLayout != null) {
                    linearLayout.addView(panel);

                    panel = null;
                    panel = new LinearLayout(this);
                    panel.setLayoutParams(
                            new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                    panel.setOrientation(LinearLayout.HORIZONTAL);

                }
            } else {
                final Button btnShow2 = new Button(this);
                btnShow2.setText(mm.getMenu2_stok_cinsi().trim() + "\n" + String.valueOf(""));
                LinearLayout.LayoutParams params2 = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        0.5F
                );
                params2.setMargins(15, 20, 15, 1);
                btnShow2.setTextColor(Color.rgb(0, 0, 0));
                btnShow2.setId(mm.getStok_recno());
                btnShow2.setLayoutParams(params2);

                btnShow2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        //setButtonAdisyonDialog(btnShow2.getId());
                    }
                });


                panel.addView(btnShow2);


            }
            if (mod == false) {
                if (size == count) {

                    panel = null;
                    panel = new LinearLayout(this);
                    panel.setLayoutParams(
                            new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                    panel.setOrientation(LinearLayout.HORIZONTAL);

                    final Button btnShow2 = new Button(this);
                    btnShow2.setText(mm.getMenu2_stok_cinsi().trim() + "\n" + String.valueOf(""));
                    LinearLayout.LayoutParams params2 = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            0.5F
                    );
                    params2.setMargins(30, 20, 30, 20);
                    btnShow2.setTextColor(Color.rgb(0, 0, 0));
                    btnShow2.setId(mm.getStok_recno());
                    btnShow2.setLayoutParams(params2);

                    btnShow2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            //setButtonAdisyonDialog(btnShow2.getId());
                        }
                    });


                    panel.addView(btnShow2);
                    linearLayout.addView(panel);


                }
            }

            count++;


        }
    }
}