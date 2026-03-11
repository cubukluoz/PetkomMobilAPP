package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.DATA.KASA_KARTLARI;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.KategoriView;
import com.example.petkommobilapp.VIEW.TahsilatTediyeView;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IKasa {


    @GET("kasa/getKasaList?")
    Call<List<KASA_KARTLARI>> getKasaListesi();


    @POST("kasa/tahsilat_tediye_post")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> post(@Body TahsilatTediyeView view);

    @GET("kasa/tahsilat_remove?")
    Call<Api2Result> tahsilat_remove(@Query("id") String id);

}
