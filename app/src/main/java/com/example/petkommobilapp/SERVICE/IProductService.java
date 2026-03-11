package com.example.petkommobilapp.SERVICE;

import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.StokView;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface IProductService {

    @GET("product/EtiketBas?")
    Call<EtiketResult> etiketBas(@Query("barkod") String barkod, @Query("miktar") int miktar);


    @GET("product/EtiketBasArama?")
    Call<List<StokView>> arama(@Query("arama") String arama, @Query("tip") String tip);
}
