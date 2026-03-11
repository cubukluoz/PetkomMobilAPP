package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.FaturaHareketView;
import com.example.petkommobilapp.VIEW.FaturaKartView;
import com.example.petkommobilapp.VIEW.FaturaView;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IFatura {
    @POST("fatura/post")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> postFatura(@Body FaturaView fatura);


    @POST("trendyol/post")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> postTrendyolFatura(@Body FaturaView fatura);

    @POST("fatura/postHareket")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> postHareket(@Body List<FaturaHareketView> fatura);


    @GET("fatura/get_fatura_list?")
    Call<List<FaturaKartView>> getFaturaList(@Query("startDate") String startDate, @Query("endDate") String endDate, @Query("cari_unvan") String cari_unvan);

    @GET("fatura/getfatura?")
    Call<List<FaturaHareketView>> getFatura(@Query("fat_recno") String fat_recno);

    @GET("fatura/getFaturaPdf?")
    Call<String> getFaturaPdf(@Query("fat_recno") String fat_recno);


    @GET("fatura/getEirsaliye?")
    Call<String> getEirsaliye(@Query("fat_recno") String fat_recno);


    @POST("fatura/pdfPrint?")
    Call<EtiketResult> pdfPrint(@Query("fat_recno") String fat_recno);


    @GET("product/fis_yazdir?")
    Call<EtiketResult> fis_yazdir(@Query("fat_recno") String fat_recno);

    @POST("fatura/pdfPrintV2")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<EtiketResult> fis_yazdirV2(@Query("fat_recno") String fat_recno);

    @GET("fatura/getPiyasaPdf?")
    Call<String> getPiyasaPdf(@Query("tarih") String tarih, @Query("type") String type);


    @GET("fatura/getTarihPiyasaPdf?")
    Call<String> getTarihPiyasaPdf(@Query("bas_tarih") String bas_tarih,@Query("bit_tarih") String bit_tarih, @Query("type") String type);
}
