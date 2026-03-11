package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;

import com.example.petkommobilapp.DATA.DIZAYNLAR;
import com.example.petkommobilapp.DATA.FIY_DEGISIMLERI;
import com.example.petkommobilapp.DATA.PCTUS_REYON;
import com.example.petkommobilapp.DATA.STALTGRUP;
import com.example.petkommobilapp.DATA.STALTGRUP2;
import com.example.petkommobilapp.DATA.STGRUP;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.DATA.STOK_RAF_SAYISI;
import com.example.petkommobilapp.DATA.STREYON;
import com.example.petkommobilapp.SERVICE.IStokService;
import com.example.petkommobilapp.ServiceGenerator;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.ApiResult;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.KategoriView;
import com.example.petkommobilapp.VIEW.PetkomStokHareket;
import com.example.petkommobilapp.VIEW.PostEtiketView;
import com.example.petkommobilapp.VIEW.StokEksikEnvanterView;
import com.example.petkommobilapp.VIEW.StokKategoriGuncellemeView;
import com.example.petkommobilapp.VIEW.StokModelView;
import com.example.petkommobilapp.VIEW.UpdateFiyatView;
import com.google.gson.Gson;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class StokRepository {


    public Api2Result getSonStokKod() {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.getSonStokKod();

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

    public Api2Result getSonBarkod() {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.getSonBarkod();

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

    public Api2Result getSonTeraziBarkod() {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.getSonTeraziBarkod();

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

    public List<KategoriView> getKategoriList() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<KategoriView>> callSync = service.getKategoriList();

        try {
            Response<List<KategoriView>> response = callSync.execute();
            List<KategoriView> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


    public List<STREYON> getKategori() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<STREYON>> callSync = service.getKategori();

        try {
            Response<List<STREYON>> response = callSync.execute();
            List<STREYON> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<STGRUP> getAltKategori(String kod) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<STGRUP>> callSync = service.getAltKategori(kod);

        try {
            Response<List<STGRUP>> response = callSync.execute();
            List<STGRUP> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<STALTGRUP> getAltKategori2(String kod) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<STALTGRUP>> callSync = service.getAltKategori2(kod);

        try {
            Response<List<STALTGRUP>> response = callSync.execute();
            List<STALTGRUP> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


    public List<STALTGRUP2> getAltKategori3(String kod) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<STALTGRUP2>> callSync = service.getAltKategori3(kod);

        try {
            Response<List<STALTGRUP2>> response = callSync.execute();
            List<STALTGRUP2> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


    public List<DIZAYNLAR> getDizaynList() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<DIZAYNLAR>> callSync = service.getDizaynList();

        try {
            Response<List<DIZAYNLAR>> response = callSync.execute();
            List<DIZAYNLAR> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


    public List<DIZAYNLAR> getA4DizaynList() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<DIZAYNLAR>> callSync = service.getA4DizaynList();

        try {
            Response<List<DIZAYNLAR>> response = callSync.execute();
            List<DIZAYNLAR> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<DIZAYNLAR> getDizaynEksikList() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<DIZAYNLAR>> callSync = service.getEksikDizaynList();

        try {
            Response<List<DIZAYNLAR>> response = callSync.execute();
            List<DIZAYNLAR> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<STOK_KARTLARI> getStokList(String arama, String tip) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<STOK_KARTLARI>> callSync = service.getStokList(arama, tip);

        try {
            Response<List<STOK_KARTLARI>> response = callSync.execute();
            List<STOK_KARTLARI> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


    public List<STOK_KARTLARI> getStokListV2(String arama) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<STOK_KARTLARI>> callSync = service.getStokListV2(arama);

        try {
            Response<List<STOK_KARTLARI>> response = callSync.execute();
            List<STOK_KARTLARI> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public STOK_KARTLARI getStokByStokRecno(String stok_recno) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<STOK_KARTLARI> callSync = service.getStokByStokRecno(stok_recno);

        try {
            Response<STOK_KARTLARI> response = callSync.execute();
            STOK_KARTLARI apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<STOK_KARTLARI> getStokList(String pageSize, String pageNo, String stok_cinsi) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<STOK_KARTLARI>> callSync = service.getStokList(pageNo, pageSize, stok_cinsi);

        try {
            Response<List<STOK_KARTLARI>> response = callSync.execute();
            List<STOK_KARTLARI> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<STOK_KARTLARI> getStokList(String pageSize, String pageNo, String stok_cinsi, String status) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<STOK_KARTLARI>> callSync = service.getStokList(pageNo, pageSize, stok_cinsi, status);

        try {
            Response<List<STOK_KARTLARI>> response = callSync.execute();
            List<STOK_KARTLARI> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public EtiketResult etiketBas20x10(String barkod, String miktar) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.EtiketBas20x10(barkod, miktar);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            EtiketResult rr = new EtiketResult();
            rr.setMessage(ex.getMessage());
            rr.setBarkod(barkod);
            rr.setStatus(false);
            rr.setStok_Cinsi("");
            return rr;
        }
    }


    public EtiketResult etiketBasV2(String barkod, String dizaynAdi, String miktar) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.EtiketBasV2(barkod, dizaynAdi, miktar);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            EtiketResult rr = new EtiketResult();
            rr.setMessage(ex.getMessage());
            rr.setBarkod(barkod);
            rr.setStatus(false);
            rr.setStok_Cinsi("");
            return rr;
        }
    }

    public EtiketResult etiketBasPDF(String barkod, String dizaynAdi, String miktar) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.EtiketBasPDF(barkod, dizaynAdi, miktar);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            EtiketResult rr = new EtiketResult();
            rr.setMessage(ex.getMessage());
            rr.setBarkod(barkod);
            rr.setStatus(false);
            rr.setStok_Cinsi("");
            return rr;
        }
    }

    public EtiketResult etiketBasV3(String kullanici_id, String barkod, String dizaynAdi, String miktar) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.EtiketBasV3(kullanici_id, barkod, dizaynAdi, miktar);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            EtiketResult rr = new EtiketResult();
            rr.setMessage(ex.getMessage());
            rr.setBarkod(barkod);
            rr.setStatus(false);
            rr.setStok_Cinsi("");
            return rr;
        }
    }


    public EtiketResult etiketBasV4(PostEtiketView view) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.EtiketBasV4(view);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            EtiketResult rr = new EtiketResult();
            rr.setMessage(ex.getMessage());
            rr.setBarkod("");
            rr.setStatus(false);
            rr.setStok_Cinsi("");
            return rr;
        }
    }

    public EtiketResult etiketBasV5(PostEtiketView view) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.EtiketBasV5(view);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            EtiketResult rr = new EtiketResult();
            rr.setMessage(ex.getMessage());
            rr.setBarkod("");
            rr.setStatus(false);
            rr.setStok_Cinsi("");
            return rr;
        }
    }

    public EtiketResult etiketBasDefault(String barkod, String miktar) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.EtiketBasDefault(barkod, miktar);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            EtiketResult rr = new EtiketResult();
            rr.setMessage(ex.getMessage());
            rr.setBarkod(barkod);
            rr.setStatus(false);
            rr.setStok_Cinsi("");
            return rr;
        }
    }

    public EtiketResult etiketBas20x20(String barkod, String miktar) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.EtiketBas20x20(barkod, miktar);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            EtiketResult rr = new EtiketResult();
            rr.setMessage(ex.getMessage());
            rr.setBarkod(barkod);
            rr.setStatus(false);
            rr.setStok_Cinsi("");
            return rr;
        }
    }

    public EtiketResult etiketBas20x202(String barkod, String miktar) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.EtiketBas20x202(barkod, miktar);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            EtiketResult rr = new EtiketResult();
            rr.setMessage(ex.getMessage());
            rr.setBarkod(barkod);
            rr.setStatus(false);
            rr.setStok_Cinsi("");
            return rr;
        }
    }

    public EtiketResult etiketBas20x203(String barkod, String miktar) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.EtiketBas20x203(barkod, miktar);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            EtiketResult rr = new EtiketResult();
            rr.setMessage(ex.getMessage());
            rr.setBarkod(barkod);
            rr.setStatus(false);
            rr.setStok_Cinsi("");
            return rr;
        }
    }

    public EtiketResult a4Tekli(String barkod, String miktar) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.EtiketBasA4(barkod, miktar);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            EtiketResult rr = new EtiketResult();
            rr.setMessage(ex.getMessage());
            rr.setBarkod(barkod);
            rr.setStatus(false);
            rr.setStok_Cinsi("");
            return rr;
        }
    }


    public EtiketResult a4Ikili(String barkod, String miktar) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.EtiketBasA42(barkod, miktar);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            EtiketResult rr = new EtiketResult();
            rr.setMessage(ex.getMessage());
            rr.setBarkod(barkod);
            rr.setStatus(false);
            rr.setStok_Cinsi("");
            return rr;
        }
    }


    public EtiketResult a4Dortlu(String barkod, String miktar) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.EtiketBasA43(barkod, miktar);

        try {
            Response<EtiketResult> response = callSync.execute();
            EtiketResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            EtiketResult rr = new EtiketResult();
            rr.setMessage(ex.getMessage());
            rr.setBarkod(barkod);
            rr.setStatus(false);
            rr.setStok_Cinsi("");
            return rr;
        }
    }

    public Api2Result postStok(StokModelView stokView) {
        String json = new Gson().toJson(stokView);
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.post(stokView);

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

    public Api2Result deleteStok(int stok_recno, String kullanici) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.delete(stok_recno, kullanici);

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

    public Api2Result deleteStokAll(List<String> stok_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);
        String json = new Gson().toJson(stok_recno);
        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.deleteAll(stok_recno);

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

    public ApiResult postFiyatList(UpdateFiyatView stokView) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<ApiResult> callSync = service.postFiyatV2(stokView);

        try {
            Response<ApiResult> response = callSync.execute();
            ApiResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            ApiResult rr = new ApiResult();
            rr.setErrorMessage(ex.getMessage());
            rr.setSuccess(false);
            return rr;
        }
    }

    public ApiResult postTopluFiyat(UpdateFiyatView stokView) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<ApiResult> callSync = service.postTopluEtiketBas(stokView);

        try {
            Response<ApiResult> response = callSync.execute();
            ApiResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            ApiResult rr = new ApiResult();
            rr.setErrorMessage(ex.getMessage());
            rr.setSuccess(false);
            return rr;
        }
    }


    public ApiResult stokDegisimEtiketBas(UpdateFiyatView stokView) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<ApiResult> callSync = service.stokDegisimEtiketBas(stokView);

        try {
            Response<ApiResult> response = callSync.execute();
            ApiResult apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            ApiResult rr = new ApiResult();
            rr.setErrorMessage(ex.getMessage());
            rr.setSuccess(false);
            return rr;
        }
    }

    public List<PCTUS_REYON> getPluTusList() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<PCTUS_REYON>> callSync = service.getPLuReyonList();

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

    public Api2Result deletePlu(String stok_kod) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.deletePlu(stok_kod);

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


    public Api2Result deleteImage(int stok_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.deleteImage(stok_recno);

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

    public List<PetkomStokHareket> getStokHareket(String stok_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<PetkomStokHareket>> callSync = service.getStokHareket(stok_recno);

        try {
            Response<List<PetkomStokHareket>> response = callSync.execute();
            List<PetkomStokHareket> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public List<FIY_DEGISIMLERI> getFiyatDegisimHareket(String stok_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<List<FIY_DEGISIMLERI>> callSync = service.getFiyatHareket(stok_recno);

        try {
            Response<List<FIY_DEGISIMLERI>> response = callSync.execute();
            List<FIY_DEGISIMLERI> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public List<StokEksikEnvanterView> getStokEksikEnvanterList(String cari_recno) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);


        // Calling '/api/users/2'
        Call<List<StokEksikEnvanterView>> callSync = service.getStokEksikEnvanterList(cari_recno);

        try {

            Response<List<StokEksikEnvanterView>> response = callSync.execute();
            List<StokEksikEnvanterView> apiResponse = response.body();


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
        IStokService service = ServiceGenerator2.createService(IStokService.class);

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

    public List<STOK_RAF_SAYISI> getStokRafSayisiList() {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);


        // Calling '/api/users/2'
        Call<List<STOK_RAF_SAYISI>> callSync = service.getStokRafSayisiList();

        try {

            Response<List<STOK_RAF_SAYISI>> response = callSync.execute();
            List<STOK_RAF_SAYISI> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public Api2Result postStokRaf(List<STOK_RAF_SAYISI> stok) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.postStokRaf(stok);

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

    public Api2Result removeStokRaf(String stok_kod) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.deleteStokRaf(stok_kod);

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

    public Api2Result pcpos_fiyat_gonder() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.pcpos_fiyat_gonder();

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


    public Api2Result kategori_guncelle(StokKategoriGuncellemeView view) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IStokService service = ServiceGenerator2.createService(IStokService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.StokKategoriGuncelle(view);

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
