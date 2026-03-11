package com.example.petkommobilapp;

import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;

import com.example.petkommobilapp.FRAGMENT.SiparisUrunFragment;
import com.example.petkommobilapp.LOCALDATABASE.DatabaseSqlite;

public class PetkomMobilAPP extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
            // Hataları logla
            Log.e("GlobalException", "Beklenmeyen hata!", throwable);

            // Hata detaylarını saklayabilirsin
            // örn. SharedPreferences, dosya, FirebaseCrashlytics, vb.

            // Kullanıcıya daha sonra göstermek için hata mesajını kaydet
            saveCrashInfo(throwable);
            DatabaseSqlite db = new DatabaseSqlite();
            db.FaturaInsert(getApplicationContext(), SiparisUrunFragment._hareket);

            // Ana activity'yi başlat
            Intent intent = new Intent(getApplicationContext(), ErrorActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            getApplicationContext().startActivity(intent);
        });
    }

    private void saveCrashInfo(Throwable throwable) {
        SharedPreferences prefs = getSharedPreferences("crash_prefs", MODE_PRIVATE);
        prefs.edit().putString("last_crash", Log.getStackTraceString(throwable)).apply();
    }
}
