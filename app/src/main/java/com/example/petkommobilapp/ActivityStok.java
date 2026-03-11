package com.example.petkommobilapp;

import android.os.Bundle;
import android.view.KeyEvent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.petkommobilapp.FRAGMENT.AnaFragment2;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;

public class ActivityStok extends AppCompatActivity {


    @Override
    public void onBackPressed() {
        //super.onBackPressed();
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        //return super.onKeyDown(keyCode, event);
        if (keyCode == KeyEvent.KEYCODE_BACK) {



            return super.onKeyDown(keyCode, event);
        } else {
            return super.onKeyDown(keyCode, event);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_stok);


        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String activity = extras.getString("activity");


            if (!HelpersRepository.isEmptyString(activity)) {

            }
        }

        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();

        AnaFragment2 fragment = new AnaFragment2();
        transaction.add(R.id.frameLayout, fragment);
        transaction.addToBackStack(null);
        transaction.commit();


    }
}