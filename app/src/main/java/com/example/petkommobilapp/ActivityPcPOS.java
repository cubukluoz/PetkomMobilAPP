package com.example.petkommobilapp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.petkommobilapp.FRAGMENT.AnaFragmentPcPOS;
import com.example.petkommobilapp.FRAGMENT.FragmentPcPos;


public class ActivityPcPOS extends AppCompatActivity {


    @Override
    public void onBackPressed() {
        super.onBackPressed();
        super.onBackPressed();

    }

    static FragmentManager fragmentManager;
    static FragmentTransaction transaction;
    private static Activity activity;


    @Override
    protected void onResume() {
        View decorView = getWindow().getDecorView();
        int uiOptions = View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_FULLSCREEN;
        decorView.setSystemUiVisibility(uiOptions);
        super.onResume();
    }

    @Override
    protected void onResumeFragments() {
        View decorView = getWindow().getDecorView();
        int uiOptions = View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_FULLSCREEN;
        decorView.setSystemUiVisibility(uiOptions);
        super.onResumeFragments();
    }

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
        setContentView(R.layout.activity_pc_pos);
        View decorView = getWindow().getDecorView();
        int uiOptions = View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_FULLSCREEN;
        decorView.setSystemUiVisibility(uiOptions);

        activity = this;

        fragmentManager = getSupportFragmentManager();
        transaction = fragmentManager.beginTransaction();

        AnaFragmentPcPOS fragment = new AnaFragmentPcPOS();
        transaction.add(R.id.frameLayout, fragment);
        transaction.addToBackStack(null);
        transaction.commit();

    }

    public static void replace() {
        FragmentTransaction tx = fragmentManager.beginTransaction();
        tx.replace(R.id.frameLayout, new FragmentPcPos()).addToBackStack("tag").commit();
    }

    public static void setFragment(Fragment fragment) {
        fragmentManager.popBackStack("pcpos",0);
    }
}