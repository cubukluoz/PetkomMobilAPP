package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;

import com.example.petkommobilapp.DATA.KASA_KARTLARI;
import com.example.petkommobilapp.DATA.STOK_IADE;
import com.example.petkommobilapp.DATA.STOK_IADE_KART;
import com.example.petkommobilapp.SERVICE.IKasa;
import com.example.petkommobilapp.SERVICE.IStokIade;
import com.example.petkommobilapp.ServiceGenerator;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.TahsilatTediyeView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;
import retrofit2.http.Query;

public class StokIadeRepository {


    public Api2Result post(List<STOK_IADE> view) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokIade service = ServiceGenerator2.createService(IStokIade.class);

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


    public Api2Result tamamla(List<STOK_IADE> view) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokIade service = ServiceGenerator2.createService(IStokIade.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.tamamla(view);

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

    public List<STOK_IADE_KART> getlist() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokIade service = ServiceGenerator2.createService(IStokIade.class);

        // Calling '/api/users/2'
        Call<List<STOK_IADE_KART>> callSync = service.getList();

        try {
            Response<List<STOK_IADE_KART>> response = callSync.execute();
            List<STOK_IADE_KART> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<STOK_IADE> getlist(String cari_recno, boolean tamamlandi, String tamamlama_zamani) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokIade service = ServiceGenerator2.createService(IStokIade.class);

        // Calling '/api/users/2'
        Call<List<STOK_IADE>> callSync = service.getListByCariRecno(cari_recno, tamamlandi, tamamlama_zamani);

        try {
            Response<List<STOK_IADE>> response = callSync.execute();
            List<STOK_IADE> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }
    public List<STOK_IADE> getListByKartId(int kart_id) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokIade service = ServiceGenerator2.createService(IStokIade.class);

        // Calling '/api/users/2'
        Call<List<STOK_IADE>> callSync = service.getListByKartId(kart_id);

        try {
            Response<List<STOK_IADE>> response = callSync.execute();
            List<STOK_IADE> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public Api2Result remove(int id) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokIade service = ServiceGenerator2.createService(IStokIade.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.remove(id);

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

    public String pdf(String cari_recno, boolean tamamlandi, String tamamlama_zamani) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokIade service = ServiceGenerator.createService(IStokIade.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getPdf(cari_recno, tamamlandi, tamamlama_zamani);

        try {
            Response<String> response = callSync.execute();
            String apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            return ex.getMessage();
        }
    }

    public String excel(String cari_recno, boolean tamamlandi, String tamamlama_zamani) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokIade service = ServiceGenerator.createService(IStokIade.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getExcel(cari_recno, tamamlandi, tamamlama_zamani);

        try {
            Response<String> response = callSync.execute();
            String apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            return ex.getMessage();
        }
    }

    public STOK_IADE get(String barkod) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokIade service = ServiceGenerator2.createService(IStokIade.class);

        // Calling '/api/users/2'
        Call<STOK_IADE> callSync = service.get(barkod);

        try {
            Response<STOK_IADE> response = callSync.execute();
            STOK_IADE apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public String pdf(int kart_id, int cari_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokIade service = ServiceGenerator.createService(IStokIade.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getPdfV2(kart_id, cari_recno);

        try {
            Response<String> response = callSync.execute();
            String apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            return ex.getMessage();
        }
    }

    public String excel(int kart_id, int cari_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokIade service = ServiceGenerator.createService(IStokIade.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getExcelV2(kart_id, cari_recno);

        try {
            Response<String> response = callSync.execute();
            String apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            return ex.getMessage();
        }
    }


    public Api2Result removeHareket(int id) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokIade service = ServiceGenerator2.createService(IStokIade.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.removeHareket(id);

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
