package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;

import com.example.petkommobilapp.SERVICE.IFatura;
import com.example.petkommobilapp.ServiceGenerator;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.FaturaHareketView;
import com.example.petkommobilapp.VIEW.FaturaKartView;
import com.example.petkommobilapp.VIEW.FaturaView;
import com.google.gson.Gson;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class FaturaRepository {

    public Api2Result postFatura(FaturaView faturaView) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFatura service = ServiceGenerator2.createService(IFatura.class);


        Gson gson = new Gson();
        String json = gson.toJson(faturaView);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.postFatura(faturaView);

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

    public Api2Result postTrendyolFatura(FaturaView faturaView) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFatura service = ServiceGenerator2.createService(IFatura.class);


        Gson gson = new Gson();
        String json = gson.toJson(faturaView);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.postTrendyolFatura(faturaView);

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

    public Api2Result postHareket(List<FaturaHareketView> faturaView) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFatura service = ServiceGenerator2.createService(IFatura.class);


        Gson gson = new Gson();
        String json = gson.toJson(faturaView);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.postHareket(faturaView);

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

    public List<FaturaKartView> getFaturaKartList(String startDate, String endDate, String cari_unvan) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFatura service = ServiceGenerator2.createService(IFatura.class);


        // Calling '/api/users/2'
        Call<List<FaturaKartView>> callSync = service.getFaturaList(startDate, endDate, cari_unvan);

        try {
            Response<List<FaturaKartView>> response = callSync.execute();
            List<FaturaKartView> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public List<FaturaHareketView> getFatura(String fat_recno) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFatura service = ServiceGenerator2.createService(IFatura.class);


        // Calling '/api/users/2'
        Call<List<FaturaHareketView>> callSync = service.getFatura(fat_recno);

        try {
            Response<List<FaturaHareketView>> response = callSync.execute();
            List<FaturaHareketView> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public String getFaturaPdf(String fat_recno) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFatura service = ServiceGenerator.createService(IFatura.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getFaturaPdf(fat_recno);

        try {
            Response<String> response = callSync.execute();
            String apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public String getEirsaliye(String fat_recno) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFatura service = ServiceGenerator.createService(IFatura.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getEirsaliye(fat_recno);

        try {
            Response<String> response = callSync.execute();
            String apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public EtiketResult pdfPrint(String fat_recno) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFatura service = ServiceGenerator.createService(IFatura.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.pdfPrint(fat_recno);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public String getPiyasaPdf(String tarih, String type) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFatura service = ServiceGenerator.createService(IFatura.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getPiyasaPdf(tarih, type);

        try {
            Response<String> response = callSync.execute();
            String apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public String getTarihPiyasaPdf(String bas_tarih, String bit_tarih, String type) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IFatura service = ServiceGenerator.createService(IFatura.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getTarihPiyasaPdf(bas_tarih, bit_tarih, type);

        try {
            Response<String> response = callSync.execute();
            String apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }
}
