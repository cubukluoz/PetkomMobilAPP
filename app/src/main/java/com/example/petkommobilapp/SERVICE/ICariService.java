package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.DATA.CARI_HAREKET;
import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.CariBakiyeView;
import com.example.petkommobilapp.VIEW.CariHesapBakiye;
import com.example.petkommobilapp.VIEW.PetkomCariViewList;
import com.example.petkommobilapp.VIEW.StokEksikListesiView;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ICariService {

    @GET("current/getCariListByUnvan?")
    Call<List<CARI_HESAPLAR>> getListCariUnvan(@Query("cari_unvan") String cari_unvan, @Query("kullanici_kodu") String kullanici_kodu);


    @GET("current/getCariListByUnvanv2?")
    Call<List<CARI_HESAPLAR>> getListCariUnvanV2(@Query("cari_unvan") String cari_unvan, @Query("kullanici_kodu") String kullanici_kodu);

    @GET("current/getCariSonKod?")
    Call<Api2Result> getCariSonKod();


    @POST("current/post")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> post(@Body CARI_HESAPLAR cari);


    @GET("current/delete?")
    Call<Api2Result> remove(@Query("cari_recno") int cari_recno);


    @GET("current/getCariBakiye?")
    Call<CariBakiyeView> getCariBakiye(@Query("cari_kod") String cari_kod);


    @GET("current/getCariBakiyeList?")
    Call<List<CariHesapBakiye>> getCariBakiyeList(@Query("search") String search);

    @GET("current/getquery?")
    Call<Api2Result> getQuery();

    @GET("current/getqueryV2?")
    Call<Api2Result> getQueryV2(@Query("kullanici_kod") String kullanici_kod);

    @GET("current/getCariByRecno?")
    Call<CARI_HESAPLAR> getCariByRecno(@Query("cari_recno") String cari_recno);


    @GET("eksikListesi/getCariStokEksikTanimiList?")
    Call<List<CARI_HESAPLAR>> getCariStokEksikTanimiList();


    @GET("eksikListesi/getCariStokEksikStokListesi?")
    Call<List<StokEksikListesiView>> getCariStokEksikStokListesi(@Query("cari_recno") String cari_recno);

    @GET("current/getPetkomCariViewList?")
    Call<List<PetkomCariViewList>> getPetkomCariViewList(@Query("search") String search);


    @GET("current/getCariHareket?")
    Call<List<CARI_HAREKET>> getCariHareket(@Query("cari_recno") String cari_recno);

    @GET("cari/getCariExport?")
    Call<String> getCariExport(@Query("cari_recno") int cari_recno,@Query("type") String type);

    @GET("cari/getCariBakiyeExport?")
    Call<String> getCariBakiyeExport(@Query("type") String type);


    @GET("cari/getCariYilExport?")
    Call<String> getCariYilExport(@Query("yil") int yil,@Query("type") String type);

    @GET("cari/getCariAyExport?")
    Call<String> getCariAyExport(@Query("yil") int yil,@Query("ay") int ay,@Query("type") String type);

    @GET("cari/getCariTarihAraligiExport?")
    Call<String> getCariTarihAraligiExport(@Query("baslangic") String baslangic,@Query("bitis") String bitis,@Query("type") String type);

    @GET("cari/getCariTarihBitisExport?")
    Call<String> getCariTarihBitisExport(@Query("baslangic") String baslangic,@Query("bitis") String bitis,@Query("type") String type);

}
