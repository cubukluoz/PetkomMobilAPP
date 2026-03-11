package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.DATA.KASA_KARTLARI;
import com.example.petkommobilapp.DATA.STOK_IADE;
import com.example.petkommobilapp.DATA.STOK_IADE_KART;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.TahsilatTediyeView;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IStokIade {


    @POST("StokIade/insert")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> post(@Body List<STOK_IADE> view);

    @POST("StokIade/tamamla")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> tamamla(@Body List<STOK_IADE> view);

    @GET("StokIade/getList?")
    Call<List<STOK_IADE_KART>> getList();

    @GET("StokIade/getListByCariRecno?")
    Call<List<STOK_IADE>> getListByCariRecno(@Query("cari_recno") String cari_recno, @Query("tamamlandi") boolean tamamlandi,@Query("tamamlama_zamani") String tamamlama_zamani);

    @GET("StokIade/getListByKartId?")
    Call<List<STOK_IADE>> getListByKartId(@Query("kart_id") int kart_id);

    @GET("StokIade/get?")
    Call<STOK_IADE> get(@Query("barkod") String barkod);

    @DELETE("StokIade/remove?")
    Call<Api2Result> remove(@Query("kart_id") int kart_id);


    @DELETE("StokIade/removeHareket?")
    Call<Api2Result> removeHareket(@Query("id") int id);


    @GET("StokIade/getPdf?")
    Call<String> getPdf(@Query("cari_recno") String cari_recno,@Query("tamamlandi") boolean tamamlandi,@Query("tamamlama_zamani") String tamamlama_zamani);


    @GET("StokIade/getPdfV2?")
    Call<String> getPdfV2(@Query("kart_id") int kart_id,@Query("cari_recno") int cari_recno);

    @GET("StokIade/getExcel?")
    Call<String> getExcel(@Query("cari_recno") String cari_recno,@Query("tamamlandi") boolean tamamlandi,@Query("tamamlama_zamani") String tamamlama_zamani);

    @GET("StokIade/getExcelV2?")
    Call<String> getExcelV2(@Query("kart_id") int kart_id,@Query("cari_recno") int cari_recno);

}
