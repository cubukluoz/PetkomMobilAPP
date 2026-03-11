package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;


import com.example.petkommobilapp.DATA.RENKLER;
import com.example.petkommobilapp.SERVICE.IRenkService;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.Api2Result;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class RenkOperations {

    public Api2Result insert(RENKLER renk) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IRenkService service = ServiceGenerator2.createService(IRenkService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.post(renk);

        try {
            Response<Api2Result> response = callSync.execute();
            Api2Result apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            Api2Result rr = new Api2Result();
            rr.setMessage(ex.getMessage());
            rr.setStatus("");
            return rr;
        }
    }

    public Api2Result update(RENKLER renk) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IRenkService service = ServiceGenerator2.createService(IRenkService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.put(renk);

        try {
            Response<Api2Result> response = callSync.execute();
            Api2Result apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            Api2Result rr = new Api2Result();
            rr.setMessage(ex.getMessage());
            rr.setStatus("");
            return rr;
        }
    }

    public Api2Result remove(String renk) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IRenkService service = ServiceGenerator2.createService(IRenkService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.remove(renk);

        try {
            Response<Api2Result> response = callSync.execute();
            Api2Result apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            Api2Result rr = new Api2Result();
            rr.setMessage(ex.getMessage());
            rr.setStatus("");
            return rr;
        }
    }

    public List<RENKLER> getCariRenkListesi(String cari_id){
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IRenkService service = ServiceGenerator2.createService(IRenkService.class);

        // Calling '/api/users/2'
        Call<List<RENKLER>> callSync = service.getCariRenkListesi(cari_id);

        try {
            Response<List<RENKLER>> response = callSync.execute();
            List<RENKLER> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }
}
