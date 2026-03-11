package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.VIEW.CiroSp;
import com.example.petkommobilapp.VIEW.Dashboard;
import com.example.petkommobilapp.VIEW.UrunCiroSp;
import com.example.petkommobilapp.VIEW.UrunSatisRaporu;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface IRaporlar {

    @GET("rapor/getCiro?")
    Call<List<CiroSp>> getCiro(@Query("startDate") String startDate, @Query("endDate") String endDate);

    @GET("rapor/getCiroUrun?")
    Call<List<UrunCiroSp>> getCiroUrun(@Query("startDate") String startDate, @Query("endDate") String endDate, @Query("urunAdi") String urunAdi);

    @GET("rapor/getUrunSatisRaporu?")
    Call<List<UrunSatisRaporu>> getUrunSatisRaporu(@Query("startDate") String startDate, @Query("endDate") String endDate);

    @GET("rapor/getDashboard?")
    Call<Dashboard> getDashboard();
}
