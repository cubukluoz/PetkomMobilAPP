package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;

import com.example.petkommobilapp.DATA.DEPO_KART;
import com.example.petkommobilapp.DATA.TABLET_KATEGORI;
import com.example.petkommobilapp.SERVICE.IDepo;
import com.example.petkommobilapp.SERVICE.TabletService;
import com.example.petkommobilapp.ServiceGenerator;
import com.example.petkommobilapp.ServiceGenerator2;
import com.example.petkommobilapp.VIEW.Api2Result;
import com.example.petkommobilapp.VIEW.PostTabletView;
import com.example.petkommobilapp.VIEW.TabletUrunView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class TabletRepository {


    public List<TABLET_KATEGORI> getKategori() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        TabletService service = ServiceGenerator2.createService(TabletService.class);

        // Calling '/api/users/2'
        Call<List<TABLET_KATEGORI>> callSync = service.getKategori();

        try {
            Response<List<TABLET_KATEGORI>> response = callSync.execute();
            List<TABLET_KATEGORI> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }

    public List<TabletUrunView> getKategoriUrun(int kategori_id) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        TabletService service = ServiceGenerator2.createService(TabletService.class);

        // Calling '/api/users/2'
        Call<List<TabletUrunView>> callSync = service.getTabletUrunView(kategori_id);

        try {
            Response<List<TabletUrunView>> response = callSync.execute();
            List<TabletUrunView> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }


    public Api2Result postTabletPrint(PostTabletView tablet) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        TabletService service = ServiceGenerator.createService(TabletService.class);

        // Calling '/api/users/2'
        Call<Api2Result> callSync = service.post(tablet);

        try {
            Response<Api2Result> response = callSync.execute();
            Api2Result apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();

            return null;
        }
    }
}
