package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;


import com.example.petkommobilapp.DATA.KULLANICI;
import com.example.petkommobilapp.SERVICE.ILogin;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.YetkiView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class LoginRepository {

    public KULLANICI getKullanici(String kullanici_adi, String sifre) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ILogin service = ServiceGenerator2.createService(ILogin.class);

        // Calling '/api/users/2'
        Call<KULLANICI> callSync = service.getKullanici(kullanici_adi,sifre);

        try {
            Response<KULLANICI> response = callSync.execute();
            KULLANICI apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public KULLANICI getKullaniciLogout(String kullanici_adi) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ILogin service = ServiceGenerator2.createService(ILogin.class);

        // Calling '/api/users/2'
        Call<KULLANICI> callSync = service.getKullaniciLogout(kullanici_adi);

        try {
            Response<KULLANICI> response = callSync.execute();
            KULLANICI apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public List<YetkiView> getKullaniciYetki(String kullanici_id) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ILogin service = ServiceGenerator2.createService(ILogin.class);

        // Calling '/api/users/2'
        Call<List<YetkiView>> callSync = service.getKullaniciYetki(kullanici_id);

        try {
            Response<List<YetkiView>> response = callSync.execute();
            List<YetkiView> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }
}
