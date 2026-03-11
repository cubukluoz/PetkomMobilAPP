package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.DATA.KULLANICI;
import com.example.petkommobilapp.VIEW.YetkiView;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ILogin {
    @GET("login/login?")
    Call<KULLANICI> getKullanici(@Query("kullanici_adi") String kullanici_adi, @Query("sifre") String sifre);

    @GET("login/logout?")
    Call<KULLANICI> getKullaniciLogout(@Query("kullanici_adi") String kullanici_adi);

    @GET("login/get_kullanici_yetkileri?")
    Call<List<YetkiView>> getKullaniciYetki(@Query("kullanici_id") String kullanici_id);
}
