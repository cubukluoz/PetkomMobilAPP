package com.example.petkommobilapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.petkommobilapp.DATA.MASA_ADLARI;
import com.example.petkommobilapp.DATA.REST_KATLARI;
import com.example.petkommobilapp.REPOSITORY.RopRepository;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class ActivityRop extends AppCompatActivity {


    RopRepository ropRepo;
    TextView txtSaat;
    private static int bolum_recno;
    private static String menu_adi;
    List<REST_KATLARI> rest_kat;
    List<MASA_ADLARI> masalar;
    Button btnKapat;

    /*List<MASA_AKIS> masaAkis;
    List<ADISYONLAR> adisyonList;*/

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
        setContentView(R.layout.activity_rop);

        btnKapat = (Button) findViewById(R.id.btnKapat);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        ropRepo = new RopRepository();

        txtSaat = (TextView) findViewById(R.id.txtSaat);

        final Handler handler = new Handler();
        Timer timer;

        txtSaat = findViewById(R.id.txtSaat);
        TimerTask timerTask = new TimerTask() {
            @Override
            public void run() {

                handler.post(new Runnable() {
                    @Override
                    public void run() {

                        Calendar takvim = Calendar.getInstance();
                        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
                        txtSaat.setText(sdf.format(takvim.getTime()));

                    }
                });
            }
        };

        timer = new Timer();

        timer.schedule(timerTask, 1000, 1000);
        final LinearLayout linearLayout = (LinearLayout) findViewById(R.id.lnBolumler);
        List<REST_KATLARI> rest_kat = ropRepo.getRestKatlari();
        for (REST_KATLARI rr :
                rest_kat) {
            final Button btnShow = new Button(this);
            btnShow.setText(rr.getKatlar_adi());
            btnShow.setId(rr.getKatlar_recno());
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
                    bolum_recno = id;
                    menu_adi = btnShow.getText().toString();
                    masalar = ropRepo.getMasaAdlariByKatRecno(id);
                    addViewMasa(masalar, id);

                }
            });
        }


        btnKapat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ActivityRop.super.onBackPressed();
            }
        });

    }

    private void addViewMasa(List<MASA_ADLARI> masa, int id) {


        final LinearLayout linearLayout = (LinearLayout) findViewById(R.id.lnMasalar);
        linearLayout.removeAllViews();
        LinearLayout panel = new LinearLayout(this);
        panel.setLayoutParams(
                new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        panel.setOrientation(LinearLayout.HORIZONTAL);
        int count = 1;
        int size = masa.size();
        boolean mod = (size % 2 == 0);
        for (MASA_ADLARI mm :
                masa) {

            if (id != mm.getMasa2_kat_recno())
                continue;

            if (count % 2 == 0) {

                final Button btnShow = new Button(this);
                btnShow.setText(mm.getMasa2_adi() + "\n" + String.valueOf(mm.getTutar()));
                double tutar = mm.getMasa2_tutar();

                /*if (mm.getMasa2_tutar() != 0.0) {
                    btnShow.setBackgroundResource(R.drawable.red_button_background);
                } else {
                    btnShow.setBackgroundResource(R.drawable.blue_button_background);
                }*/
                btnShow.setId(mm.getMasa2_recno());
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

                        String[] value = btnShow.getText().toString().split("\n");

                        setActivityMenuAdisyon(btnShow.getId(), value[0], Double.valueOf(value[1]));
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
                btnShow2.setText(mm.getMasa2_adi() + "\n" + String.valueOf(mm.getTutar()));
                LinearLayout.LayoutParams params2 = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        0.5F
                );
                params2.setMargins(15, 20, 15, 1);
                btnShow2.setTextColor(Color.rgb(0, 0, 0));
                btnShow2.setId(mm.getMasa2_recno());
                btnShow2.setLayoutParams(params2);

                btnShow2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String[] value = btnShow2.getText().toString().split("\n");

                        setActivityMenuAdisyon(btnShow2.getId(), value[0], Double.valueOf(value[1]));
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
                    btnShow2.setText(mm.getMasa2_adi() + "\n" + String.valueOf(mm.getTutar()));
                    LinearLayout.LayoutParams params2 = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            0.5F
                    );
                    params2.setMargins(30, 20, 30, 20);
                    btnShow2.setTextColor(Color.rgb(0, 0, 0));
                    btnShow2.setId(mm.getMasa2_recno());
                    btnShow2.setLayoutParams(params2);

                    btnShow2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            String[] value = btnShow2.getText().toString().split("\n");

                            setActivityMenuAdisyon(btnShow2.getId(), value[0], Double.valueOf(value[1]));
                        }
                    });


                    panel.addView(btnShow2);

                    linearLayout.addView(panel);
                }
            }
            count++;


        }

        /*adisyonList = ropop.getAdisyonlar(getApplicationContext());
        isControl = ropop.getMasaIsControl(adisyonList);
        setIsControlMasa(isControl);*/

    }

    private void setActivityMenuAdisyon(int masa_recno, String masa_ad, double toplam_tutar) {
        Activity_Rop_Menu_Adisyon.sendDataMasaAd(masa_ad);
        Activity_Rop_Menu_Adisyon.sendDataMasaRecno(masa_recno);
        Activity_Rop_Menu_Adisyon.sendToplamTutar(toplam_tutar);
        Activity_Rop_Menu_Adisyon.sendDataMenuAd(menu_adi);
        Intent intent = new Intent(ActivityRop.this, Activity_Rop_Menu_Adisyon.class);
        startActivity(intent);
    }
}