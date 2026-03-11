package com.example.petkommobilapp.SERVICE;

import com.example.petkommobilapp.DATA.BANKA_KARTLARI;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.DATA.PIYASA;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.CariEFTListesi;
import com.example.petkommobilapp.VIEW.PiyasaHareketView;
import com.example.petkommobilapp.VIEW.PiyasaListView;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IPiyasa {

    @POST("piyasa/post")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> post(@Body PIYASA piyasa);

    @GET("piyasa/getListV2?")
    Call<List<PiyasaListView>> getListV2();

    @GET("piyasa/gettarih?")
    Call<PIYASA> get(@Query("tarih") String tarih);

    @GET("piyasa/getHareket?")
    Call<List<PiyasaHareketView>> getHareket(@Query("tarih") String tarih);


    @DELETE("piyasa/delete?")
    Call<Api2Result> delete(@Query("tarih") String tarih);

    @GET("piyasa/geteft?")
    Call<List<CariEFTListesi>> geteft(@Query("bas_tarih") String bas_tarih, @Query("bit_tarih") String bit_tarih);


    @GET("Fatura/geteFTPdf?")
    Call<String> getPdf(@Query("bas_tarih") String bas_tarih, @Query("bit_tarih") String bit_tarih, @Query("type") String type);
}
