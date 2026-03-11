package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.DATA.PCTUS_REYON;
import com.example.petkommobilapp.DATA.PCTUS_URUN;
import com.example.petkommobilapp.VIEW.Api2Result;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IPluService {

    @GET("Plu/getPluReyonList?")
    Call<List<PCTUS_REYON>> getPluReyon();


    @GET("Plu/getPluUrunList?")
    Call<List<PCTUS_URUN>> getPluUrun(@Query("plu_recno") int plu_recno);


    @GET("Plu/getPluUrunListAll")
    Call<List<PCTUS_URUN>> getPluUrunAll();


    @GET("Plu/PctusUrunSil?")
    Call<Api2Result> PctusUrunSil(@Query("plu_recno") int plu_recno, @Query("pctus_reyon_recno") int pctus_reyon_recno);


    @POST("Plu/PluSiraNoUpdate")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> PluSiraNoUpdate(@Body List<PCTUS_URUN> urun);


    @GET("Plu/getQueryReyon?")
    Call<Api2Result> getQueryReyon();


    @GET("Plu/getQueryUrun?")
    Call<Api2Result> getQueryUrun();
}
