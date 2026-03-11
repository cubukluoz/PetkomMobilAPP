package com.example.petkommobilapp.FRAGMENT;

import android.os.StrictMode;


import com.example.petkommobilapp.SERVICE.IFatura;
import com.example.petkommobilapp.SERVICE.IFis;
import com.example.petkommobilapp.ServiceGenerator;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.SatisFaturaView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class FisRepository {


    public List<SatisFaturaView> getSatislar() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFis service = ServiceGenerator2.createService(IFis.class);

        // Calling '/api/users/2'
        Call<List<SatisFaturaView>> callSync = service.getSatislar();

        try {
            Response<List<SatisFaturaView>> response = callSync.execute();
            List<SatisFaturaView> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<SatisFaturaView> getSatislarV2() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFis service = ServiceGenerator2.createService(IFis.class);

        // Calling '/api/users/2'
        Call<List<SatisFaturaView>> callSync = service.getSatislarV2();

        try {
            Response<List<SatisFaturaView>> response = callSync.execute();
            List<SatisFaturaView> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public String getFisPdf(String fat_no) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFis service = ServiceGenerator.createService(IFis.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getFisPdfV2(fat_no);

        try {
            Response<String> response = callSync.execute();
            String apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<SatisFaturaView> getSatislar(String startDate, String endDate, String fisNo) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFis service = ServiceGenerator2.createService(IFis.class);

        // Calling '/api/users/2'
        Call<List<SatisFaturaView>> callSync = service.getSatislarByTarihv2(startDate, endDate, fisNo);

        try {
            Response<List<SatisFaturaView>> response = callSync.execute();
            List<SatisFaturaView> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


    public EtiketResult fisYazdir(String fat_no) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFatura service = ServiceGenerator.createService(IFatura.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.fis_yazdir(fat_no);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


    public EtiketResult fisYazdirV2(String fat_no) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFatura service = ServiceGenerator.createService(IFatura.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.fis_yazdirV2(fat_no);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


}
