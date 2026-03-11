package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;


import com.example.petkommobilapp.DATA.BANKA_KARTLARI;
import com.example.petkommobilapp.SERVICE.IBanka;
import com.example.petkommobilapp.ServiceGenerator2;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class BankaRepository {

    public List<BANKA_KARTLARI> getBankaList(){
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IBanka service = ServiceGenerator2.createService(IBanka.class);

        // Calling '/api/users/2'
        Call<List<BANKA_KARTLARI>> callSync = service.getBankaList();

        try {
            Response<List<BANKA_KARTLARI>> response = callSync.execute();
            List<BANKA_KARTLARI> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }
}
