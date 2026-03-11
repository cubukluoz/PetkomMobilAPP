package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;


import com.example.petkommobilapp.DATA.DEPO_KART;
import com.example.petkommobilapp.SERVICE.IDepo;
import com.example.petkommobilapp.SERVICE.IStokService;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.Api2Result;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class DepoRepository {

    public List<DEPO_KART> getDepoListesi() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IDepo service = ServiceGenerator2.createService(IDepo.class);

        // Calling '/api/users/2'
        Call<List<DEPO_KART>> callSync = service.getDepoListesi();

        try {
            Response<List<DEPO_KART>> response = callSync.execute();
            List<DEPO_KART> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


    public DEPO_KART getDepo(String depo_kod) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IDepo service = ServiceGenerator2.createService(IDepo.class);

        // Calling '/api/users/2'
        Call<DEPO_KART> callSync = service.getDepoKod(depo_kod);

        try {
            Response<DEPO_KART> response = callSync.execute();
            DEPO_KART apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public Api2Result getQuery() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IDepo service = ServiceGenerator2.createService(IDepo.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.getquery();

        try {
            Response<Api2Result> response = callSync.execute();
            Api2Result apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
}
