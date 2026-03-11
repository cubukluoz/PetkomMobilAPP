package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.DATA.DEPO_KART;
import com.example.petkommobilapp.VIEW.Api2Result;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface IDepo {


    @GET("depo/getDepoList?")
    Call<List<DEPO_KART>> getDepoListesi();

    @GET("depo/getDepo?")
    Call<DEPO_KART> getDepoKod(@Query("depo_kod") String depo_kod);

    @GET("depo/getquery")
    Call<Api2Result> getquery();

}
