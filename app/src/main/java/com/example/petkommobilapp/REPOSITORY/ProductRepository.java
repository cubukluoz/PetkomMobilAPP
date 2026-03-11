package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;

import com.example.petkommobilapp.SERVICE.IProductService;
import com.example.petkommobilapp.ServiceGenerator;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.StokView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class ProductRepository {


    public EtiketResult etiketBas(String barkod, int miktar) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IProductService service = ServiceGenerator.createService(IProductService.class);

        // Calling '/api/users/2'
        Call<EtiketResult> callSync = service.etiketBas(barkod, miktar);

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

    public List<StokView> arama(String ara, String tip) {

        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IProductService service = ServiceGenerator.createService(IProductService.class);

        // Calling '/api/users/2'
        Call<List<StokView>> callSync = service.arama(ara, tip);

        try {
            Response<List<StokView>> response = callSync.execute();
            List<StokView> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }
}
