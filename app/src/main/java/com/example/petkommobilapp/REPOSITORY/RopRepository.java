package com.example.petkommobilapp.REPOSITORY;

import android.os.StrictMode;

import com.example.petkommobilapp.DATA.MASA_ADLARI;
import com.example.petkommobilapp.DATA.MENU_ADLARI;
import com.example.petkommobilapp.DATA.MENU_URUNLER;
import com.example.petkommobilapp.DATA.REST_KATLARI;
import com.example.petkommobilapp.SERVICE.IRopService;
import com.example.petkommobilapp.ServiceGenerator2;

import java.util.List;

import retrofit2.Call;
import retrofit2.Response;

public class RopRepository {

    public List<REST_KATLARI> getRestKatlari() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IRopService service = ServiceGenerator2.createService(IRopService.class);

        // Calling '/api/users/2'
        Call<List<REST_KATLARI>> callSync = service.getRestKatlari();

        try {
            Response<List<REST_KATLARI>> response = callSync.execute();
            List<REST_KATLARI> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public List<MASA_ADLARI> getMasaAdlariByKatRecno(int kat_recno) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IRopService service = ServiceGenerator2.createService(IRopService.class);

        // Calling '/api/users/2'
        Call<List<MASA_ADLARI>> callSync = service.getMasaAdlari(kat_recno);

        try {
            Response<List<MASA_ADLARI>> response = callSync.execute();
            List<MASA_ADLARI> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }


    public List<MENU_ADLARI> getMenuAdlari() {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IRopService service = ServiceGenerator2.createService(IRopService.class);

        // Calling '/api/users/2'
        Call<List<MENU_ADLARI>> callSync = service.getMenuList();

        try {
            Response<List<MENU_ADLARI>> response = callSync.execute();
            List<MENU_ADLARI> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    public List<MENU_URUNLER> getMenuUrunList(int menu_recno) {
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        IRopService service = ServiceGenerator2.createService(IRopService.class);

        // Calling '/api/users/2'
        Call<List<MENU_URUNLER>> callSync = service.getMenuUrunList(menu_recno);

        try {
            Response<List<MENU_URUNLER>> response = callSync.execute();
            List<MENU_URUNLER> apiResponse = response.body();


            System.out.println(apiResponse);
            return apiResponse;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
}
