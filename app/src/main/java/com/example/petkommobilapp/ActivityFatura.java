package com.example.petkommobilapp;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;


import com.example.petkommobilapp.FRAGMENT.MainFragment2;
import com.example.petkommobilapp.FRAGMENT.SiparisCariFragment;
import com.example.petkommobilapp.FRAGMENT.SiparisOzetFragment;
import com.example.petkommobilapp.FRAGMENT.SiparisUrunFragment;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityFatura extends AppCompatActivity {
    static Activity activity;
    static Context context;

    public static final int PERMISSION_BLUETOOTH = 1;
    public static final int PERMISSION_BLUETOOTH_ADMIN = 2;
    public static final int PERMISSION_BLUETOOTH_CONNECT = 3;
    public static final int PERMISSION_BLUETOOTH_SCAN = 4;



    private static final int INDEX_PRINT_STATUS = 1;
    private static final int INDEX_PRINT_SCRIPT = 2;


    protected void handleError(Exception e) {
        Log.e("BaseActivity", "Error occurred", e);
        Toast.makeText(this, "An error occurred", Toast.LENGTH_SHORT).show();
    }


    @Override
    public void onBackPressed() {
        //super.onBackPressed();

        if (SiparisCariFragment.cariHesap != null) {
            new SweetAlertDialog(this, SweetAlertDialog.WARNING_TYPE)
                    .setTitleText("Dikkat!")
                    .setContentText("Sayfadan ayrılıyorsunuz\n yaptığınız işlemler kaybolacaktır.?")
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
                            SiparisUrunFragment._hareket = null;
                            SiparisCariFragment.cariHesap = null;
                            SiparisCariFragment.tip = "";
                            SiparisCariFragment.belgeNo = "";
                            SiparisCariFragment.fat_recno = "0";
                            ActivityFatura.super.onBackPressed();
                            ActivityFatura.super.onBackPressed();

                        }
                    })
                    .show();
        } else {
            ActivityFatura.super.onBackPressed();
            ActivityFatura.super.onBackPressed();
            SiparisCariFragment.fat_recno = "0";
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fatura);

        activity = this;
        context = getApplicationContext();
        SiparisOzetFragment.activity_ = activity;
        androidx.appcompat.app.ActionBar actionBar = getSupportActionBar();

        //actionBar.setDisplayShowTitleEnabled(false);
        setTitle("Fatura İşlemleri");

        //SiparisUrunFragment._hareket = null;





        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        MainFragment2 fragment = new MainFragment2();
        transaction.add(R.id.frameLayout, fragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }
}