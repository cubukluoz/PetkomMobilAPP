package com.example.petkommobilapp.SERVICE;

import com.example.petkommobilapp.DATA.RENKLER;
import com.example.petkommobilapp.DATA.STOK_DEGISIM_TALEPLERI;
import com.example.petkommobilapp.DATA.STOK_IADE;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.StokDegisimOnayViewList;
import com.example.petkommobilapp.VIEW.StokDegisimViewList;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IStokDegisimService {


    @POST("StokDegisim/post")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> post(@Body List<STOK_DEGISIM_TALEPLERI> stok);


    @POST("StokDegisim/update")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> update(@Body List<StokDegisimOnayViewList> stok);

    @GET("StokDegisim/get?")
    Call<STOK_DEGISIM_TALEPLERI> getModel(@Query("stok_recno") int stok_recno);


    @DELETE("StokDegisim/remove?")
    Call<Api2Result> remove(@Query("stok_recno") int stok_recno);

    @DELETE("StokDegisim/removeBarkod?")
    Call<Api2Result> remove(@Query("stok_barkod1") String stok_barkod1);


    @GET("StokDegisim/getList?")
    Call<List<StokDegisimViewList>> getList();

    @GET("StokDegisim/getOnayList?")
    Call<List<StokDegisimOnayViewList>> getOnayList(@Query("kullanici") String kullanici);
}
