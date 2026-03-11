package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;


import com.example.petkommobilapp.DATA.SAYIM_KART;
import com.example.petkommobilapp.SERVICE.ISayim;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.Api2Result;

import retrofit2.Call;
import retrofit2.Response;

public class SayimRepository {

    public Api2Result post(SAYIM_KART sayim) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ISayim service = ServiceGenerator2.createService(ISayim.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.post(sayim);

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
