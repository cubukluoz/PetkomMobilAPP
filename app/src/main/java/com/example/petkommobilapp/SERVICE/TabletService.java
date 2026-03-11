package com.example.petkommobilapp.SERVICE;

import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.DATA.SAYIM_KART;
import com.example.petkommobilapp.DATA.TABLET_KATEGORI;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.PostTabletView;
import com.example.petkommobilapp.VIEW.TabletUrunView;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface TabletService {

    @GET("tablet/getKategori?")
    Call<List<TABLET_KATEGORI>> getKategori();

    @GET("tablet/getUrunList?")
    Call<List<TabletUrunView>> getTabletUrunView(@Query("tablet_id") int tablet_id);


    @POST("product/tablet_print")
    @Headers({
            "Content-Type: application/json;charset=utf-8",
            "Accept: application/json;charset=utf-8",
            "Cache-Control: max-age=640000"
    })
    Call<Api2Result> post(@Body PostTabletView tablet);
}
