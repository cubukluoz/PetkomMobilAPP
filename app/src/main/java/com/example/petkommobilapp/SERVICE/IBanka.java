package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.DATA.BANKA_KARTLARI;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface IBanka {


    @GET("banka/getBankaList?")
    Call<List<BANKA_KARTLARI>> getBankaList();

}
