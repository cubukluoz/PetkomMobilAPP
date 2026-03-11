package com.example.petkommobilapp.REPOSITORY;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.inputmethod.InputMethodManager;


import com.example.petkommobilapp.DATA.AYARLAR;
import com.example.petkommobilapp.R;
import com.example.petkommobilapp.VIEW.Kullanicilar;

import java.util.Calendar;
import java.util.Date;

public class HelpersRepository {

    static Context _context;

    public static SharedPreferences shared;

    public HelpersRepository(Context _context) {
        this._context = _context;
    }

    public static String TurkishKarakterTranslate(String value) {

        //ş ü ö İ ğ ı ç
        String value1 = value.replace("ş", "s");
        String value2 = value1.replace("ü", "u");
        String value3 = value2.replace("ö", "o");
        String value4 = value3.replace("İ", "I");
        String value5 = value4.replace("ğ", "g");
        String value6 = value5.replace("ı", "i");
        String value7 = value6.replace("Ç", "C");
        String value8 = value7.replace("Ş", "S");
        String value9 = value8.replace("Ü", "U");
        String value10 = value9.replace("Ö", "O");
        String value11 = value10.replace("İ", "I");
        String value12 = value11.replace("Ğ", "G");
        String value13 = value12.replace("İ", "I");
        String value14 = value13.replace("Ç", "C");
        return value14;


    }

    public static boolean login_insert(Kullanicilar kullanici) {
        try {
            SharedPreferences.Editor editor = shared.edit();
            editor.putString("kullanici", kullanici.getKullanici());
            editor.putString("depo_kodu", kullanici.getDepoKodu());
            editor.putString("sifre", kullanici.getSifre());
            editor.putString("AdSoyad", kullanici.getAdSoyad());
            editor.putInt("yetki", kullanici.getYetki());
            editor.putInt("id", kullanici.getId());
            editor.putString("dizayn", kullanici.getDizayn());
            editor.putString("fatura_ekrani", kullanici.getFatura_ekrani());
            editor.commit();


            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    public static int getYear(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(Calendar.YEAR);
    }

    public static Kullanicilar isLogin() {
        Kullanicilar _plasiyer = new Kullanicilar();


        shared = PreferenceManager.getDefaultSharedPreferences(_context);
        if (shared != null) {

            _plasiyer.setSifre(shared.getString("sifre", ""));
            _plasiyer.setAdSoyad(shared.getString("AdSoyad", ""));
            _plasiyer.setKullanici(shared.getString("kullanici", ""));
            _plasiyer.setYetki(shared.getInt("yetki", 0));
            _plasiyer.setId(shared.getInt("id", 0));
            _plasiyer.setDepoKodu(shared.getString("depo_kodu", ""));
            _plasiyer.setDizayn(shared.getString("dizayn", ""));
            _plasiyer.setFatura_ekrani(shared.getString("fatura_ekrani", ""));

            return _plasiyer;
        }

        return null;

    }

    public static Kullanicilar Shared_Get(Context context) {

        Kullanicilar settings = new Kullanicilar();

        shared = PreferenceManager.getDefaultSharedPreferences(context);


        if (shared != null) {

            settings.setKullanici(shared.getString("kullanici", ""));
            settings.setAdSoyad(shared.getString("AdSoyad", ""));
            settings.setSifre(shared.getString("sifre", ""));
            settings.setYetki(shared.getInt("yetki", 0));
            settings.setId(shared.getInt("id", 0));

        }


        return settings;
    }

    public static boolean isEmptyString(String string) {
        return string == null || string.isEmpty();
    }

    public static boolean isNumber(String string) {
        try {
            int number = Integer.valueOf(string);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    public static void hideKeyboard(Activity activity) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Activity.INPUT_METHOD_SERVICE);
        //Find the currently focused view, so we can grab the correct window token from it.
        View view = activity.getCurrentFocus();
        //If no view currently has focus, create a new one, just so we can grab a window token from it
        if (view == null) {
            view = new View(activity);
        }
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static boolean ayarlar(String DisIp, String IcIp, String SelectedIP, String EtiketUrl, String ApiUrl, boolean FatOffline, boolean Anons) {
        try {
            SharedPreferences.Editor editor = shared.edit();
            editor.putString("EtiketUrl", EtiketUrl);
            editor.putString("ApiUrl", ApiUrl);
            editor.putString("DisIp", DisIp);
            editor.putString("IcIp", IcIp);
            editor.putString("SeciliIP", SelectedIP);
            editor.putBoolean("FatOffline", FatOffline);
            editor.putBoolean("Anons", Anons);
            editor.commit();


            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    public static AYARLAR getAyarlar() {
        AYARLAR _plasiyer = new AYARLAR();


        shared = PreferenceManager.getDefaultSharedPreferences(_context);
        if (shared != null) {

            _plasiyer.setEtiketUrl(shared.getString("EtiketUrl", ""));
            _plasiyer.setApiUrl(shared.getString("ApiUrl", ""));
            _plasiyer.setDisIp(shared.getString("DisIp", ""));
            _plasiyer.setIcIp(shared.getString("IcIp", ""));
            _plasiyer.setSeciliIP(shared.getString("SeciliIP", ""));
            _plasiyer.setFatOffline(shared.getBoolean("FatOffline", true));
            _plasiyer.setChkAnons(shared.getBoolean("Anons", true));
            return _plasiyer;
        }

        return null;

    }

    public static boolean internetCheck(Activity activity) {
        ConnectivityManager cm = (ConnectivityManager) activity.getApplication().getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo = cm.getActiveNetworkInfo();
        if (networkInfo != null && networkInfo.isConnectedOrConnecting()) {
            return true;
        } else {
            return false;
        }
    }

    public static double fiyat_hesapla(double fiyat, int oran, String tip) {
        double fiyatson = 0;

        switch (tip) {
            case "i":
                fiyatson = fiyat - (fiyat * oran / 100);
                break;

            case "a":
                fiyatson = fiyat + (fiyat * oran / 100);
                break;
        }


        String value = String.valueOf(fiyatson);
        String[] digit = value.split("\\.");
        if (Integer.valueOf(digit[1]) == 0) {
            fiyatson = fiyatson;
        } else if (Integer.valueOf(digit[1]) <= 5) {
            String ff = digit[0] + ".50";
            fiyatson = Double.valueOf(ff);
        } else {
            String ff = digit[0] + ".0";
            fiyatson = Double.valueOf(ff) + 1;
        }

        return fiyatson;

    }

    public static void beeep(Activity activity) {
        final MediaPlayer mp = MediaPlayer.create(activity, R.raw.wa4);
        mp.start();
    }


}
