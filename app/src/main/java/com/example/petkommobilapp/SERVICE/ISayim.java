package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.DATA.SAYIM_KART;
import com.example.petkommobilapp.VIEW.Api2Result;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface ISayim {


    @POST("sayim/post")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> post(@Body SAYIM_KART sayim);
}
