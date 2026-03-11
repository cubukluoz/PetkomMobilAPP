package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.DATA.RENKLER;
import com.example.petkommobilapp.VIEW.Api2Result;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Query;

public interface IRenkService {

    @GET("renk/getRenkListesi?")
    Call<List<RENKLER>> getCariRenkListesi(@Query("cari_id") String cari_id);

    @GET("current/getCariSonKod?")
    Call<Api2Result> getCariSonKod();


    @POST("renk/insert")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> post(@Body RENKLER renk);


    @PUT("renk/update")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> put(@Body RENKLER renk);


    @DELETE("renk/delete?")
    Call<Api2Result> remove(@Query("renk_id") String renk_id);

}
