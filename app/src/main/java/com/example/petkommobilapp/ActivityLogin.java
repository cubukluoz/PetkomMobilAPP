package com.example.petkommobilapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.petkommobilapp.DATA.KULLANICI;
import com.example.petkommobilapp.REPOSITORY.HelpersRepository;
import com.example.petkommobilapp.REPOSITORY.LoginRepository;
import com.example.petkommobilapp.VIEW.Kullanicilar;

import cn.pedant.SweetAlert.SweetAlertDialog;

public class ActivityLogin extends AppCompatActivity {

    EditText txtKullanici, txtSifre;
    Button btnGirisYap;
    LoginRepository loginRepo;
    Activity activity;


    @Override
    public void onBackPressed() {
        //super.onBackPressed();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);


        activity = this;

        loginRepo = new LoginRepository();
        txtKullanici = (EditText) findViewById(R.id.txtKullaniciAdi);
        txtSifre = (EditText) findViewById(R.id.txtSifre);
        btnGirisYap = (Button) findViewById(R.id.btnGirisYap);


        btnGirisYap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                KULLANICI kullanici = loginRepo.getKullanici(txtKullanici.getText().toString(), txtSifre.getText().toString());
                if (kullanici == null) {
                    new SweetAlertDialog(activity, SweetAlertDialog.ERROR_TYPE)
                            .setTitleText("Giriş")
                            .setContentText("Kullanıcı adınızı veya şifrenizi kontrol ediniz")
                            .setConfirmText("Tamam")
                            .showCancelButton(false)
                            .setConfirmButton("Evet", new SweetAlertDialog.OnSweetClickListener() {
                                @Override
                                public void onClick(SweetAlertDialog sweetAlertDialog) {
                                    sweetAlertDialog.cancel();
                                }
                            })
                            .show();

                    return;
                }


                Kullanicilar _kullanici = new Kullanicilar();
                _kullanici.setKullanici(kullanici.getKullanıcı_adi());
                _kullanici.setSifre(kullanici.getSifre());
                _kullanici.setAdSoyad(kullanici.getAd_soyad());
                _kullanici.setYetki(kullanici.getYetki_id());
                _kullanici.setId(kullanici.getId());
                _kullanici.setDepoKodu(kullanici.getDepo_kodu());
                _kullanici.setDizayn(kullanici.getDizayn());
                _kullanici.setFatura_ekrani(kullanici.getFatura_ekrani());


                HelpersRepository.login_insert(_kullanici);

                Intent intent = new Intent(ActivityLogin.this, MainActivity.class);
                startActivity(intent);
            }
        });

    }
}