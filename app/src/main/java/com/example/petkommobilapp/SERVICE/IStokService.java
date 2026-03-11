package com.example.petkommobilapp.SERVICE;


import com.example.petkommobilapp.DATA.DIZAYNLAR;
import com.example.petkommobilapp.DATA.FIY_DEGISIMLERI;
import com.example.petkommobilapp.DATA.PCTUS_REYON;
import com.example.petkommobilapp.DATA.STALTGRUP;
import com.example.petkommobilapp.DATA.STALTGRUP2;
import com.example.petkommobilapp.DATA.STGRUP;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.DATA.STOK_RAF_SAYISI;
import com.example.petkommobilapp.DATA.STREYON;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.ApiResult;
import com.example.petkommobilapp.VIEW.EtiketResult;
import com.example.petkommobilapp.VIEW.KategoriView;
import com.example.petkommobilapp.VIEW.PetkomStokHareket;
import com.example.petkommobilapp.VIEW.PostEtiketView;
import com.example.petkommobilapp.VIEW.StokEksikEnvanterView;
import com.example.petkommobilapp.VIEW.StokKategoriGuncellemeView;
import com.example.petkommobilapp.VIEW.StokModelView;
import com.example.petkommobilapp.VIEW.UpdateFiyatView;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IStokService {


    @GET("product/getStokKod")
    Call<Api2Result> getSonStokKod();

    @GET("product/getBarkod")
    Call<Api2Result> getSonBarkod();

    @GET("product/getTeraziBarkod")
    Call<Api2Result> getSonTeraziBarkod();

    @GET("Kategori/getKategoriList")
    Call<List<KategoriView>> getKategoriList();


    @GET("Kategori/getKategori")
    Call<List<STREYON>> getKategori();

    @GET("Kategori/getAltKategori")
    Call<List<STGRUP>> getAltKategori(@Query("kod") String kod);


    @GET("Kategori/getAltKategori2")
    Call<List<STALTGRUP>> getAltKategori2(@Query("kod") String kod);


    @GET("Kategori/getAltKategori3")
    Call<List<STALTGRUP2>> getAltKategori3(@Query("kod") String kod);


    @GET("product/getDizaynList")
    Call<List<DIZAYNLAR>> getDizaynList();

    @GET("product/getA4DizaynList")
    Call<List<DIZAYNLAR>> getA4DizaynList();

    @GET("product/getEksikDizaynList")
    Call<List<DIZAYNLAR>> getEksikDizaynList();


    @GET("product/getStokSearch?")
    Call<List<STOK_KARTLARI>> getStokList(@Query("search") String search, @Query("tip") String tip);

    @GET("product/getStokSearchV2?")
    Call<List<STOK_KARTLARI>> getStokListV2(@Query("search") String search);

    @GET("product/getStokByStokRecno?")
    Call<STOK_KARTLARI> getStokByStokRecno(@Query("stok_recno") String stok_recno);

    @GET("product/EtiketBas2010?")
    Call<EtiketResult> EtiketBas20x10(@Query("barkod") String barkod, @Query("miktar") String miktar);

    @GET("product/EtiketBasV2?")
    Call<EtiketResult> EtiketBasV2(@Query("barkod") String barkod, @Query("dizaynAdi") String dizaynAdi, @Query("miktar") String miktar);


    @GET("product/EtiketBasPDF?")
    Call<EtiketResult> EtiketBasPDF(@Query("barkod") String barkod, @Query("dizaynAdi") String dizaynAdi, @Query("miktar") String miktar);

    @GET("product/EtiketBasV3?")
    Call<EtiketResult> EtiketBasV3(@Query("kullanici_id") String kullanici_id, @Query("barkod") String barkod, @Query("dizaynAdi") String dizaynAdi, @Query("miktar") String miktar);

    @POST("product/EtiketBasV4")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<EtiketResult> EtiketBasV4(@Body PostEtiketView stokView);


    @POST("product/kategori_guncelle")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> StokKategoriGuncelle(@Body StokKategoriGuncellemeView view);


    @POST("product/EtiketBasV5")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<EtiketResult> EtiketBasV5(@Body PostEtiketView stokView);


    @GET("product/EtiketBasDefault?")
    Call<EtiketResult> EtiketBasDefault(@Query("barkod") String barkod, @Query("miktar") String miktar);


    @GET("product/EtiketBas2020?")
    Call<EtiketResult> EtiketBas20x20(@Query("barkod") String barkod, @Query("miktar") String miktar);


    @GET("product/EtiketBas20202?")
    Call<EtiketResult> EtiketBas20x202(@Query("barkod") String barkod, @Query("miktar") String miktar);


    @GET("product/EtiketBas20203?")
    Call<EtiketResult> EtiketBas20x203(@Query("barkod") String barkod, @Query("miktar") String miktar);


    @GET("product/EtiketBasA4?")
    Call<EtiketResult> EtiketBasA4(@Query("barkod") String barkod, @Query("miktar") String miktar);

    @GET("product/EtiketBasA42?")
    Call<EtiketResult> EtiketBasA42(@Query("barkod") String barkod, @Query("miktar") String miktar);

    @GET("product/EtiketBasA43?")
    Call<EtiketResult> EtiketBasA43(@Query("barkod") String barkod, @Query("miktar") String miktar);


    @POST("product/postStok")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> post(@Body StokModelView stokView);


    @GET("product/delete?")
    Call<Api2Result> delete(@Query("stok_recno") int stok_recno, @Query("kullanici") String kullanici);

    @POST("product/deleteAll")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> deleteAll(@Body List<String> stok_recno_list);


    @POST("product/updateFiyatList")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<ApiResult> postFiyat(@Body UpdateFiyatView stokView);

    @POST("product/updateFiyatListV2")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<ApiResult> postFiyatV2(@Body UpdateFiyatView stokView);


    @POST("product/topluEtiketBas")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<ApiResult> postTopluEtiketBas(@Body UpdateFiyatView stokView);

    @POST("product/stokDegisimEtiketBas")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<ApiResult> stokDegisimEtiketBas(@Body UpdateFiyatView stokView);


    @GET("product/getPluReyon")
    Call<List<PCTUS_REYON>> getPLuReyonList();


    @GET("product/deletePlu?")
    Call<Api2Result> deletePlu(@Query("stok_kod") String stok_kod);


    @GET("product/deleteImage?")
    Call<Api2Result> deleteImage(@Query("stok_recno") int stok_recno);


    @GET("product/getStokHareketList?")
    Call<List<PetkomStokHareket>> getStokHareket(@Query("stok_recno") String stok_recno);


    @GET("product/getStokList?")
    Call<List<STOK_KARTLARI>> getStokList(@Query("pageSize") String pageSize, @Query("pageNo") String pageNo, @Query("stok_cinsi") String stok_cinsi);

    @GET("product/getStokList?")
    Call<List<STOK_KARTLARI>> getStokList(@Query("pageSize") String pageSize, @Query("pageNo") String pageNo, @Query("stok_cinsi") String stok_cinsi, @Query("status") String status);

    @GET("product/getStokFiyatHareketList?")
    Call<List<FIY_DEGISIMLERI>> getFiyatHareket(@Query("stok_recno") String stok_recno);


    @GET("product/getStokEksikEnvanterList")
    Call<List<StokEksikEnvanterView>> getStokEksikEnvanterList(@Query("cari_recno") String cari_recno);

    @GET("product/getquery")
    Call<Api2Result> getquery();


    @GET("product/getStokRafSayisiList")
    Call<List<STOK_RAF_SAYISI>> getStokRafSayisiList();


    @POST("product/stok_raf")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> postStokRaf(@Body List<STOK_RAF_SAYISI> stokView);


    @GET("product/deleteStokRaf?")
    Call<Api2Result> deleteStokRaf(@Query("stok_kod") String stok_kod);


    @GET("product/pcpos_fiyat_gonder")
    Call<Api2Result> pcpos_fiyat_gonder();

}
