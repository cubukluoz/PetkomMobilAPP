package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;

import com.example.petkommobilapp.DATA.KULLANICI;
import com.example.petkommobilapp.DATA.PIYASA;
import com.example.petkommobilapp.SERVICE.ILogin;
import com.example.petkommobilapp.SERVICE.IPiyasa;
import com.example.petkommobilapp.SERVICE.IStokIade;
import com.example.petkommobilapp.ServiceGenerator;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.CariEFTListesi;
import com.example.petkommobilapp.VIEW.PiyasaHareketView;
import com.example.petkommobilapp.VIEW.PiyasaListView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class PiyasaRepository {


    public Api2Result post(PIYASA piyasa) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IPiyasa service = ServiceGenerator2.createService(IPiyasa.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.post(piyasa);

        try {
            Response<Api2Result> response = callSync.execute();
            Api2Result apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public List<PiyasaListView> getListV2() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IPiyasa service = ServiceGenerator2.createService(IPiyasa.class);

        // Calling '/api/users/2'
        Call<List<PiyasaListView>> callSync = service.getListV2();

        try {
            Response<List<PiyasaListView>> response = callSync.execute();
            List<PiyasaListView> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public PIYASA get(String tarih) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IPiyasa service = ServiceGenerator2.createService(IPiyasa.class);

        // Calling '/api/users/2'
        Call<PIYASA> callSync = service.get(tarih);

        try {
            Response<PIYASA> response = callSync.execute();
            PIYASA apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public List<PiyasaHareketView> getHareket(String tarih) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IPiyasa service = ServiceGenerator2.createService(IPiyasa.class);

        // Calling '/api/users/2'
        Call<List<PiyasaHareketView>> callSync = service.getHareket(tarih);

        try {
            Response<List<PiyasaHareketView>> response = callSync.execute();
            List<PiyasaHareketView> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public Api2Result remove(String tarih) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IPiyasa service = ServiceGenerator2.createService(IPiyasa.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.delete(tarih);

        try {
            Response<Api2Result> response = callSync.execute();
            Api2Result apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    public List<CariEFTListesi> getEftList(String bas_tarih, String bit_tarih) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IPiyasa service = ServiceGenerator2.createService(IPiyasa.class);

        // Calling '/api/users/2'
        Call<List<CariEFTListesi>> callSync = service.geteft(bas_tarih, bit_tarih);

        try {
            Response<List<CariEFTListesi>> response = callSync.execute();
            List<CariEFTListesi> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public String pdf(String bas_tarih, String bit_tarih, String type) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IPiyasa service = ServiceGenerator.createService(IPiyasa.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getPdf(bas_tarih, bit_tarih, type);

        try {
            Response<String> response = callSync.execute();
            String apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            return ex.getMessage();
        }
    }

}
