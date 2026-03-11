package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;


import com.example.petkommobilapp.DATA.STALTGRUP;
import com.example.petkommobilapp.DATA.STALTGRUP2;
import com.example.petkommobilapp.DATA.STGRUP;
import com.example.petkommobilapp.DATA.STREYON;
import com.example.petkommobilapp.SERVICE.IKategori;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.KategoriView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class KategoriRepository {


    public List<KategoriView> getKategoriList(String search) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IKategori service = ServiceGenerator2.createService(IKategori.class);

        // Calling '/api/users/2'
        Call<List<KategoriView>> callSync = service.getKategoriList(search);

        try {
            Response<List<KategoriView>> response = callSync.execute();
            List<KategoriView> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public Api2Result post(STREYON cari) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IKategori service = ServiceGenerator2.createService(IKategori.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.post(cari);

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
    public Api2Result postGrup(STGRUP cari) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IKategori service = ServiceGenerator2.createService(IKategori.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.post(cari);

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
    public Api2Result postAltGrup(STALTGRUP cari) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IKategori service = ServiceGenerator2.createService(IKategori.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.post(cari);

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
    public Api2Result postAltGrup2(STALTGRUP2 cari) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IKategori service = ServiceGenerator2.createService(IKategori.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.post(cari);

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

    public Api2Result remove(String stok_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IKategori service = ServiceGenerator2.createService(IKategori.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.remove(stok_recno);

        try {
            Response<Api2Result> response = callSync.execute();
            Api2Result apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            Api2Result rr = new Api2Result();
            rr.setMessage(ex.getMessage());
            rr.setStatus("error");
            return rr;
        }
    }
    public Api2Result remove_grup(String stok_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IKategori service = ServiceGenerator2.createService(IKategori.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.remove_grup(stok_recno);

        try {
            Response<Api2Result> response = callSync.execute();
            Api2Result apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            Api2Result rr = new Api2Result();
            rr.setMessage(ex.getMessage());
            rr.setStatus("error");
            return rr;
        }
    }
    public Api2Result remove_alt_grup(String stok_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IKategori service = ServiceGenerator2.createService(IKategori.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.remove_alt_grup(stok_recno);

        try {
            Response<Api2Result> response = callSync.execute();
            Api2Result apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            Api2Result rr = new Api2Result();
            rr.setMessage(ex.getMessage());
            rr.setStatus("error");
            return rr;
        }
    }
    public Api2Result remove_alt_grup2(String stok_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IKategori service = ServiceGenerator2.createService(IKategori.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.remove_alt_grup2(stok_recno);

        try {
            Response<Api2Result> response = callSync.execute();
            Api2Result apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            Api2Result rr = new Api2Result();
            rr.setMessage(ex.getMessage());
            rr.setStatus("error");
            return rr;
        }
    }

}
