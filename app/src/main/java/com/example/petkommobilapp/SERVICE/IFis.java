package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.VIEW.SatisFaturaView;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface IFis {


    @GET("Satislar/getSatislar?")
    Call<List<SatisFaturaView>> getSatislar();


    @GET("Satislar/getSatislarV2?")
    Call<List<SatisFaturaView>> getSatislarV2();

    @GET("Fatura/getFisPdf?")
    Call<String> getFisPdf(@Query("fat_recno") String fat_recno);

    @GET("Fatura/getFisPdf?")
    Call<String> getFisPdfV2(@Query("fat_recno") String fat_recno);

    @GET("Satislar/getSatislarByTarih?")
    Call<List<SatisFaturaView>> getSatislarByTarih(@Query("startDate") String startDate,@Query("endDate") String endDate,@Query("fisNo") String fisNo);

    @GET("Satislar/getSatislarByTarihV2?")
    Call<List<SatisFaturaView>> getSatislarByTarihv2(@Query("startDate") String startDate,@Query("endDate") String endDate,@Query("fisNo") String fisNo);
}
