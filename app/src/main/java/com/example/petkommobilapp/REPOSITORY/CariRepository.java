package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;


import com.example.petkommobilapp.DATA.CARI_HAREKET;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.SERVICE.ICariService;
import com.example.petkommobilapp.SERVICE.IFatura;
import com.example.petkommobilapp.ServiceGenerator;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.CariBakiyeView;
import com.example.petkommobilapp.VIEW.CariHesapBakiye;
import com.example.petkommobilapp.VIEW.PetkomCariViewList;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class CariRepository {

    public List<CARI_HESAPLAR> getCariListesiByCariUnvan(String cari_unvan, String kullanici_kodu) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator2.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<List<CARI_HESAPLAR>> callSync = service.getListCariUnvan(cari_unvan, kullanici_kodu);

        try {
            Response<List<CARI_HESAPLAR>> response = callSync.execute();
            List<CARI_HESAPLAR> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


    public List<CARI_HESAPLAR> getCariListesiByCariUnvanV2(String cari_unvan, String kullanici_kodu) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator2.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<List<CARI_HESAPLAR>> callSync = service.getListCariUnvanV2(cari_unvan, kullanici_kodu);

        try {
            Response<List<CARI_HESAPLAR>> response = callSync.execute();
            List<CARI_HESAPLAR> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public Api2Result getCariSonKod() {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator2.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.getCariSonKod();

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

    public Api2Result postCari(CARI_HESAPLAR cari) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator2.createService(ICariService.class);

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

    public Api2Result remove(int cari_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator2.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.remove(cari_recno);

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

    public CariBakiyeView getCariBakiye(String cari_kod) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator2.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<CariBakiyeView> callSync = service.getCariBakiye(cari_kod);

        try {
            Response<CariBakiyeView> response = callSync.execute();
            CariBakiyeView apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<CariHesapBakiye> getCariBakiyeList(String search) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator2.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<List<CariHesapBakiye>> callSync = service.getCariBakiyeList(search);

        try {
            Response<List<CariHesapBakiye>> response = callSync.execute();
            List<CariHesapBakiye> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


    public List<PetkomCariViewList> getPetkomCariViewList(String search) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator2.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<List<PetkomCariViewList>> callSync = service.getPetkomCariViewList(search);

        try {
            Response<List<PetkomCariViewList>> response = callSync.execute();
            List<PetkomCariViewList> apiResponse = response.body();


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
        ICariService service = ServiceGenerator2.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.getQuery();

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

    public Api2Result getQueryV2(String kullanici_kod) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator2.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.getQueryV2(kullanici_kod);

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

    public CARI_HESAPLAR getCariHesap(String cari_recno) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator2.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<CARI_HESAPLAR> callSync = service.getCariByRecno(cari_recno);

        try {
            Response<CARI_HESAPLAR> response = callSync.execute();
            CARI_HESAPLAR apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<CARI_HESAPLAR> getCariStokEksikTanimiList() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator2.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<List<CARI_HESAPLAR>> callSync = service.getCariStokEksikTanimiList();

        try {
            Response<List<CARI_HESAPLAR>> response = callSync.execute();
            List<CARI_HESAPLAR> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<StokEksikListesiView> getStokEksikListesiView(String cari_id) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator2.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<List<StokEksikListesiView>> callSync = service.getCariStokEksikStokListesi(cari_id);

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


    public List<CARI_HAREKET> getCariHareket(String cari_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator2.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<List<CARI_HAREKET>> callSync = service.getCariHareket(cari_recno);

        try {
            Response<List<CARI_HAREKET>> response = callSync.execute();
            List<CARI_HAREKET> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public String getCariExport(int cari_recno, String type) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getCariExport(cari_recno, type);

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

    public String getCariBakiyeExport(String type) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getCariBakiyeExport(type);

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

    public String getPetkomCariViewYilaGoreRapor(int yil, String type) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getCariYilExport(yil, type);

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

    public String getCariAyExport(int yil, int ay, String type) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getCariAyExport(yil, ay, type);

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

    public String getCariTarihAraligiExport(String baslangic, String bitis, String type) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getCariTarihAraligiExport(baslangic, bitis, type);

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

    public String getCariTarihBitisExport(String baslangic, String bitis, String type) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        ICariService service = ServiceGenerator.createService(ICariService.class);

        // Calling '/api/users/2'
        Call<String> callSync = service.getCariTarihBitisExport(baslangic, bitis, type);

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
