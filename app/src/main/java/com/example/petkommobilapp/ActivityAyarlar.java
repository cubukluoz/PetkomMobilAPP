package com.example.petkommobilapp;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.petkommobilapp.DATA.AYARLAR;
import com.example.petkommobilapp.DATA.KULLANICI;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;

import java.util.List;

public class ActivityAyarlar extends AppCompatActivity {


    Handler mHandler = new Handler(); //listener
    Button btnKaydet;
    EditText txtIcIp, txtDisIp;
    Switch fatOff, chkBuTelefonAnons, swIcIp, swDisIp;

    static Activity activity;
    List<KULLANICI> userList;
    List<String> user_names;

    @Override
    public void onBackPressed() {
        System.exit(0);
        super.onBackPressed();

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ayarlar);


        activity = this;

        btnKaydet = (Button) findViewById(R.id.btnKaydet);
        txtIcIp = (EditText) findViewById(R.id.txtIcIP);
        txtDisIp = (EditText) findViewById(R.id.txtDisIP);
        fatOff = (Switch) findViewById(R.id.fatOffline);
        chkBuTelefonAnons = (Switch) findViewById(R.id.chkAnons);
        swDisIp = (Switch) findViewById(R.id.swDisIP);
        swIcIp = (Switch) findViewById(R.id.swIcIP);

        swDisIp.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {

                if (swDisIp.isChecked()) {
                    swIcIp.setChecked(false);
                } else {
                    swIcIp.setChecked(true);
                }

            }
        });

        swIcIp.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {

                if (swIcIp.isChecked()) {
                    swDisIp.setChecked(false);
                } else {
                    swDisIp.setChecked(true);
                }

            }
        });

        AYARLAR ayar = HelpersRepository.getAyarlar();
        if (ayar != null) {
            txtIcIp.setText(ayar.getIcIp());
            txtDisIp.setText(ayar.getDisIp());
            fatOff.setChecked(ayar.isFatOffline());
            String select = ayar.getSeciliIP();
            if (select.equals("ic")) {
                swIcIp.setChecked(true);
                swDisIp.setChecked(false);
            } else if (select.equals("dis")) {
                swDisIp.setChecked(true);
                swIcIp.setChecked(false);
            }
            //chkBuTelefonAnons.setChecked(ayar.isChkAnons());
        }

        if (!swIcIp.isChecked() && !swDisIp.isChecked()) {
            swIcIp.setChecked(true);
        }

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (HelpersRepository.isEmptyString(txtIcIp.getText().toString())) {
                    Toast.makeText(ActivityAyarlar.this, "İç İP Giriniz", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (HelpersRepository.isEmptyString(txtDisIp.getText().toString())) {
                    Toast.makeText(ActivityAyarlar.this, "Dış İP Giriniz", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean ss = fatOff.isChecked();
                String selected = "";
                if (swDisIp.isChecked())
                    selected = "dis";
                else if (swIcIp.isChecked())
                    selected = "ic";
                HelpersRepository.ayarlar(txtDisIp.getText().toString(), txtIcIp.getText().toString(), selected, "", "", fatOff.isChecked(), chkBuTelefonAnons.isChecked());
                Toast.makeText(ActivityAyarlar.this, "Kayıt tamamlandı", Toast.LENGTH_SHORT).show();

                Intent intent = getIntent();
                finish();
                startActivity(intent);
            }
        });

        if (ServisCalisiyorMu()) {
            chkBuTelefonAnons.setChecked(true);
        } else {
            chkBuTelefonAnons.setChecked(false);
        }

        chkBuTelefonAnons.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {

                /*if (chkBuTelefonAnons.isChecked()) {
                    *//*startService(new Intent(getApplicationContext(), AnonsService.class));*//*
                    Intent i = new Intent(getApplicationContext(), AnonsService.class);
                    i.putExtra("KEY1", "Value to be used by the service");
                    getApplicationContext().startService(i);
                } else
                    stopService(new Intent(getApplicationContext(), AnonsService.class));*/
            }
        });


    }

    public boolean ServisCalisiyorMu() {
        ActivityManager servisYoneticisi = (ActivityManager) getSystemService(ACTIVITY_SERVICE);
        for (ActivityManager.RunningServiceInfo servis : servisYoneticisi.getRunningServices(Integer.MAX_VALUE)) {
            if (getApplicationContext().getPackageName().equals(servis.service.getPackageName()))
                return true;
        }
        return false;
    }
}