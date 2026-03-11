package com.example.petkommobilapp.SERVICE;

import com.example.petkommobilapp.DATA.ADISYON;
import com.example.petkommobilapp.DATA.MASA_ADLARI;
import com.example.petkommobilapp.DATA.MASA_AKIS;
import com.example.petkommobilapp.DATA.MENU_ADLARI;
import com.example.petkommobilapp.DATA.MENU_URUNLER;
import com.example.petkommobilapp.DATA.REST_KATLARI;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface IRopService {

    @GET("rop/getRestKatlari?")
    Call<List<REST_KATLARI>> getRestKatlari();


    @GET("rop/getMasaAdlariByKatRecno?")
    Call<List<MASA_ADLARI>> getMasaAdlari(@Query("kat_recno") int kat_recno);

    @GET("rop/getAdisyon?")
    Call<ADISYON> getAdisyon(@Query("masa_adi") String masa_adi);

    @GET("rop/getMasaAkis?")
    Call<MASA_AKIS> getMasaAkis(@Query("fat_recno") int fat_recno);

    @GET("rop/getMenuList?")
    Call<List<MENU_ADLARI>> getMenuList();

    @GET("rop/getMenuUrunList?")
    Call<List<MENU_URUNLER>> getMenuUrunList(@Query("menu_recno") int menu_recno);
}
