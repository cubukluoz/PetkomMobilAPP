package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;


import com.example.petkommobilapp.DATA.PCTUS_REYON;
import com.example.petkommobilapp.DATA.PCTUS_URUN;
import com.example.petkommobilapp.SERVICE.IPluService;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.Api2Result;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class PluRepository {



    public List<PCTUS_REYON> getPluReyonList(){
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IPluService service = ServiceGenerator2.createService(IPluService.class);

        // Calling '/api/users/2'
        Call<List<PCTUS_REYON>> callSync = service.getPluReyon();

        try {
            Response<List<PCTUS_REYON>> response = callSync.execute();
            List<PCTUS_REYON> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


    public List<PCTUS_URUN> getPluUrunList(int plu_recno){
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IPluService service = ServiceGenerator2.createService(IPluService.class);

        // Calling '/api/users/2'
        Call<List<PCTUS_URUN>> callSync = service.getPluUrun(plu_recno);

        try {
            Response<List<PCTUS_URUN>> response = callSync.execute();
            List<PCTUS_URUN> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<PCTUS_URUN> getPluUrunListAll(){
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IPluService service = ServiceGenerator2.createService(IPluService.class);

        // Calling '/api/users/2'
        Call<List<PCTUS_URUN>> callSync = service.getPluUrunAll();

        try {
            Response<List<PCTUS_URUN>> response = callSync.execute();
            List<PCTUS_URUN> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


    public Api2Result PctusUrunSil(int plu_recno, int pctus_reyon_recno){
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IPluService service = ServiceGenerator2.createService(IPluService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.PctusUrunSil(plu_recno,pctus_reyon_recno);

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


    public Api2Result PluSiraNoUpdate(List<PCTUS_URUN> uruns){
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IPluService service = ServiceGenerator2.createService(IPluService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.PluSiraNoUpdate(uruns);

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

    public Api2Result getQueryReyon(){
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IPluService service = ServiceGenerator2.createService(IPluService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.getQueryReyon();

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

    public Api2Result getQueryUrun(){
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IPluService service = ServiceGenerator2.createService(IPluService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.getQueryUrun();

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
