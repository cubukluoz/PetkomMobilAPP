package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.DATA.RENKLER;
import com.example.petkommobilapp.DATA.STOK_EKSIK_KART;
import com.example.petkommobilapp.VIEW.ApiResult;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;
import com.example.petkommobilapp.VIEW.viewStokCariEksikListesi;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IEksikListesiService {

    @GET("EksikListesi/getBarkod?")
    Call<StokEksikListesiView> getEksikListesiBarkod(@Query("barkod") String barkod);

    @GET("EksikListesi/geteksikarama?")
    Call<List<StokEksikListesiView>> getEksikListesiArama(@Query("arama") String arama, @Query("tip") String tip);

    @POST("EksikListesi/setEksikListesi")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<ApiResult> post(@Body List<StokEksikListesiView> eksik);


    @GET("EksikListesi/getStokCariEksikListesiView")
    Call<List<viewStokCariEksikListesi>> getCariStokEksikListesi();


    @GET("EksikListesi/getStokCariEksikHareketListesi?")
    Call<List<StokEksikListesiView>> getEksikListesiHareket(@Query("cari_kod") String cari_kod);


    @POST("StokEksikListesi/insert")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<ApiResult> postEksikListesi(@Body List<StokEksikListesiView> eksik);


    @GET("EksikListesi/getEksikKartList")
    Call<List<STOK_EKSIK_KART>> getEksikKartList();

    @GET("EksikListesi/delete?")
    Call<ApiResult> remove(@Query("id") int id);


    @GET("EksikListesi/bekleyen_delete?")
    Call<ApiResult> bekleyen_delete(@Query("cari_kod") String id);


    @GET("EksikListesi/bekleyen_stok_delete?")
    Call<ApiResult> bekleyen_stok_delete(@Query("stok_kod") String stok_kod);


    @GET("EksikListesi/getRenkList?")
    Call<List<RENKLER>> getRenkListesi(@Query("cari_id") int cari_id);


    @GET("StokEksikListesi/geteksikpdf?")
    Call<String> getEksikListesiPdf(@Query("cari_recno") String cari_recno, @Query("tip") String tip, @Query("dtip") String dtip);


}
