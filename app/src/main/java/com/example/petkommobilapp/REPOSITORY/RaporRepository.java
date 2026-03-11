package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;


import com.example.petkommobilapp.SERVICE.IRaporlar;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.CiroSp;
import com.example.petkommobilapp.VIEW.Dashboard;
import com.example.petkommobilapp.VIEW.UrunCiroSp;
import com.example.petkommobilapp.VIEW.UrunSatisRaporu;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class RaporRepository {


    public List<CiroSp> getCiro(String startDate, String endDate) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IRaporlar service = ServiceGenerator2.createService(IRaporlar.class);

        // Calling '/api/users/2'
        Call<List<CiroSp>> callSync = service.getCiro(startDate, endDate);

        try {
            Response<List<CiroSp>> response = callSync.execute();
            List<CiroSp> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<UrunCiroSp> getUrunCiro(String startDate, String endDate, String urunAdi) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IRaporlar service = ServiceGenerator2.createService(IRaporlar.class);

        // Calling '/api/users/2'
        Call<List<UrunCiroSp>> callSync = service.getCiroUrun(startDate, endDate, urunAdi);

        try {
            Response<List<UrunCiroSp>> response = callSync.execute();
            List<UrunCiroSp> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<UrunSatisRaporu> getUrunSatisRaporu(String startDate, String endDate) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IRaporlar service = ServiceGenerator2.createService(IRaporlar.class);

        // Calling '/api/users/2'
        Call<List<UrunSatisRaporu>> callSync = service.getUrunSatisRaporu(startDate, endDate);

        try {
            Response<List<UrunSatisRaporu>> response = callSync.execute();
            List<UrunSatisRaporu> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public Dashboard getDashboard() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IRaporlar service = ServiceGenerator2.createService(IRaporlar.class);

        // Calling '/api/users/2'
        Call<Dashboard> callSync = service.getDashboard();

        try {
            Response<Dashboard> response = callSync.execute();
            Dashboard apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }
}
