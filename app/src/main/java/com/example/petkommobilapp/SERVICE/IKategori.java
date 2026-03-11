package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.DATA.STALTGRUP;
import com.example.petkommobilapp.DATA.STALTGRUP2;
import com.example.petkommobilapp.DATA.STGRUP;
import com.example.petkommobilapp.DATA.STREYON;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.KategoriView;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IKategori {

    @POST("kategori/post")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> post(@Body STREYON reyon);

    @POST("kategori/postGrup")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> post(@Body STGRUP reyon);

    @POST("kategori/postAltGrup")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> post(@Body STALTGRUP reyon);

    @POST("kategori/postAltGrup2")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> post(@Body STALTGRUP2 reyon);

    @GET("Kategori/getSearchList?")
    Call<List<KategoriView>> getKategoriList(@Query("search") String search);


    @GET("Kategori/delete?")
    Call<Api2Result> remove(@Query("recno") String recno);

    @GET("Kategori/delete_grup?")
    Call<Api2Result> remove_grup(@Query("recno") String recno);

    @GET("Kategori/delete_alt_grup?")
    Call<Api2Result> remove_alt_grup(@Query("recno") String recno);

    @GET("Kategori/delete_alt_grup2?")
    Call<Api2Result> remove_alt_grup2(@Query("recno") String recno);
}
