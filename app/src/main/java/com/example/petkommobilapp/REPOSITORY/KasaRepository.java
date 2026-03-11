package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;


import com.example.petkommobilapp.DATA.KASA_KARTLARI;
import com.example.petkommobilapp.SERVICE.IKasa;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.TahsilatTediyeView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class KasaRepository {

    public List<KASA_KARTLARI> getKasaList(){
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IKasa service = ServiceGenerator2.createService(IKasa.class);

        // Calling '/api/users/2'
        Call<List<KASA_KARTLARI>> callSync = service.getKasaListesi();

        try {
            Response<List<KASA_KARTLARI>> response = callSync.execute();
            List<KASA_KARTLARI> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public Api2Result post(TahsilatTediyeView view) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IKasa service = ServiceGenerator2.createService(IKasa.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.post(view);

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

    public Api2Result remove(String id) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IKasa service = ServiceGenerator2.createService(IKasa.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.tahsilat_remove(id);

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
}
