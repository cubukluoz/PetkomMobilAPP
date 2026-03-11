package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;

import com.example.petkommobilapp.DATA.STOK_DEGISIM_TALEPLERI;
import com.example.petkommobilapp.SERVICE.IStokDegisimService;
import com.example.petkommobilapp.SERVICE.IStokService;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.StokDegisimOnayViewList;
import com.example.petkommobilapp.VIEW.StokDegisimViewList;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class StokDegisimRepository {

    public Api2Result post(List<STOK_DEGISIM_TALEPLERI> talep) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokDegisimService service = ServiceGenerator2.createService(IStokDegisimService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.post(talep);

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

    public Api2Result update(List<StokDegisimOnayViewList> talep) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokDegisimService service = ServiceGenerator2.createService(IStokDegisimService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.update(talep);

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

    public STOK_DEGISIM_TALEPLERI get(int stok_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokDegisimService service = ServiceGenerator2.createService(IStokDegisimService.class);

        // Calling '/api/users/2'
        Call<STOK_DEGISIM_TALEPLERI> callSync = service.getModel(stok_recno);

        try {
            Response<STOK_DEGISIM_TALEPLERI> response = callSync.execute();
            STOK_DEGISIM_TALEPLERI apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();


            return null;
        }
    }

    public Api2Result remove(int stok_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokDegisimService service = ServiceGenerator2.createService(IStokDegisimService.class);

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
            rr.setStatus("");
            return rr;
        }
    }

    public Api2Result remove(String barkod) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokDegisimService service = ServiceGenerator2.createService(IStokDegisimService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.remove(barkod);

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

    public List<StokDegisimViewList> getList() {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokDegisimService service = ServiceGenerator2.createService(IStokDegisimService.class);

        // Calling '/api/users/2'
        Call<List<StokDegisimViewList>> callSync = service.getList();

        try {
            Response<List<StokDegisimViewList>> response = callSync.execute();
            List<StokDegisimViewList> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();


            return null;
        }
    }
    public List<StokDegisimOnayViewList> getOnayList(String kullanici) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokDegisimService service = ServiceGenerator2.createService(IStokDegisimService.class);

        // Calling '/api/users/2'
        Call<List<StokDegisimOnayViewList>> callSync = service.getOnayList(kullanici);

        try {
            Response<List<StokDegisimOnayViewList>> response = callSync.execute();
            List<StokDegisimOnayViewList> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }


}
