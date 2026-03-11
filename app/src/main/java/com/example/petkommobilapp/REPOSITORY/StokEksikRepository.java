package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;


import com.example.petkommobilapp.DATA.RENKLER;
import com.example.petkommobilapp.DATA.STOK_EKSIK_KART;
import com.example.petkommobilapp.SERVICE.IEksikListesiService;
import com.example.petkommobilapp.ServiceGenerator;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.ApiResult;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;
import com.example.petkommobilapp.VIEW.viewStokCariEksikListesi;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class StokEksikRepository {

    public StokEksikListesiView getStokEksikBarkod(String barkod) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IEksikListesiService service = ServiceGenerator2.createService(IEksikListesiService.class);

        // Calling '/api/users/2'
        Call<StokEksikListesiView> callSync = service.getEksikListesiBarkod(barkod);

        try {
            Response<StokEksikListesiView> response = callSync.execute();
            StokEksikListesiView apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


    public List<StokEksikListesiView> getStokEksikArama(String arama, String tip) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IEksikListesiService service = ServiceGenerator2.createService(IEksikListesiService.class);

        // Calling '/api/users/2'
        Call<List<StokEksikListesiView>> callSync = service.getEksikListesiArama(arama, tip);

        try {
            Response<List<StokEksikListesiView>> response = callSync.execute();
            List<StokEksikListesiView> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<RENKLER> getRenkListesi(int cari_id) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IEksikListesiService service = ServiceGenerator2.createService(IEksikListesiService.class);

        // Calling '/api/users/2'
        Call<List<RENKLER>> callSync = service.getRenkListesi(cari_id);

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


    public ApiResult setStokEksik(List<StokEksikListesiView> eksik) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IEksikListesiService service = ServiceGenerator2.createService(IEksikListesiService.class);

        // Calling '/api/users/2'
        Call<ApiResult> callSync = service.post(eksik);

        try {
            Response<ApiResult> response = callSync.execute();
            ApiResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public List<viewStokCariEksikListesi> getStokCariEksikListesi() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IEksikListesiService service = ServiceGenerator2.createService(IEksikListesiService.class);

        // Calling '/api/users/2'
        Call<List<viewStokCariEksikListesi>> callSync = service.getCariStokEksikListesi();

        try {
            Response<List<viewStokCariEksikListesi>> response = callSync.execute();
            List<viewStokCariEksikListesi> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }

    }

    public List<StokEksikListesiView> getStokEksikHareketListesi(String cari_kod) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IEksikListesiService service = ServiceGenerator2.createService(IEksikListesiService.class);

        // Calling '/api/users/2'
        Call<List<StokEksikListesiView>> callSync = service.getEksikListesiHareket(cari_kod);

        try {
            Response<List<StokEksikListesiView>> response = callSync.execute();
            List<StokEksikListesiView> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }

    }

    public ApiResult stokEksikTamamla(List<StokEksikListesiView> eksik) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IEksikListesiService service = ServiceGenerator.createService(IEksikListesiService.class);

        // Calling '/api/users/2'
        Call<ApiResult> callSync = service.postEksikListesi(eksik);

        try {
            Response<ApiResult> response = callSync.execute();
            ApiResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public List<STOK_EKSIK_KART> getStokEksikKartListesi() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IEksikListesiService service = ServiceGenerator2.createService(IEksikListesiService.class);

        // Calling '/api/users/2'
        Call<List<STOK_EKSIK_KART>> callSync = service.getEksikKartList();

        try {
            Response<List<STOK_EKSIK_KART>> response = callSync.execute();
            List<STOK_EKSIK_KART> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }

    }

    public ApiResult remove(int id) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IEksikListesiService service = ServiceGenerator2.createService(IEksikListesiService.class);

        // Calling '/api/users/2'
        Call<ApiResult> callSync = service.remove(id);

        try {
            Response<ApiResult> response = callSync.execute();
            ApiResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }


    public ApiResult bekleyen_delete(String id) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IEksikListesiService service = ServiceGenerator2.createService(IEksikListesiService.class);

        // Calling '/api/users/2'
        Call<ApiResult> callSync = service.bekleyen_delete(id);

        try {
            Response<ApiResult> response = callSync.execute();
            ApiResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public ApiResult bekleyen_stok_delete(String id) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IEksikListesiService service = ServiceGenerator2.createService(IEksikListesiService.class);

        // Calling '/api/users/2'
        Call<ApiResult> callSync = service.bekleyen_stok_delete(id);

        try {
            Response<ApiResult> response = callSync.execute();
            ApiResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;

    }

    public String geteksikpdf(String cari_recno, String tip, String dtip) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IEksikListesiService service = ServiceGenerator.createService(IEksikListesiService.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getEksikListesiPdf(cari_recno, tip, dtip);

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
