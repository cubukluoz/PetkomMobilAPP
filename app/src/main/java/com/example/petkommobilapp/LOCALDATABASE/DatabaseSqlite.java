package com.example.petkommobilapp.LOCALDATABASE;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;


import com.example.petkommobilapp.DATA.CARI_HESAPLAR;
import com.example.petkommobilapp.DATA.DEPO_KART;
import com.example.petkommobilapp.DATA.PCTUS_REYON;
import com.example.petkommobilapp.DATA.PCTUS_URUN;
import com.example.petkommobilapp.DATA.STOK_KARTLARI;
import com.example.petkommobilapp.VIEW.FaturaHareketView;
import com.example.petkommobilapp.VIEW.SonHareket;
import com.example.petkommobilapp.VIEW.StokAyarlar;
import com.example.petkommobilapp.VIEW.TahsilatTediyeView;

import java.util.ArrayList;
import java.util.List;

public class DatabaseSqlite {

    public void CreateTrendyolAyarTable(Context context) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            //db.execSQL("DROP TABLE IF EXISTS AYARLAR");

            db.execSQL("CREATE TABLE " + "TRENDYOL_SIPARIS_AYARLAR" + "( " +
                    " id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    " value INTEGER, " +
                    " text TEXT)");
        } catch (Exception ex) {

        }
    }

    public void DeleteTrendyolAyarTable(Context context) {
        DbConnection connection = new DbConnection(context);
        SQLiteDatabase db = connection.baglantiyiAc();
        db.execSQL("DROP TABLE IF EXISTS TRENDYOL_SIPARIS_AYARLAR");
    }

    public void CreateAyarlarTable(Context context) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            //db.execSQL("DROP TABLE IF EXISTS AYARLAR");

            db.execSQL("CREATE TABLE " + "AYARLAR" + "( " +
                    " id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    " oto_yazdir INTEGER, " +
                    " yazici_adi TEXT)");
        } catch (Exception ex) {

        }
    }

    public void CreateStokKartlariTable(Context context) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            //db.execSQL("DROP TABLE IF EXISTS AYARLAR");

            db.execSQL("CREATE TABLE " + "STOK_KARTLARI" + "( " +
                    " id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    " stok_recno INTEGER, " +
                    " stok_kod TEXT, " +
                    " stok_cinsi1 TEXT, " +
                    " stok_cinsi2 TEXT, " +
                    " stok_fiyati1 REAL, " +
                    " stok_fiyati2 REAL, " +
                    " stok_fiyati3 REAL, " +
                    " stok_alis REAL, " +
                    " stok_maliyet REAL, " +
                    " stok_satis_kdv INTEGER, " +
                    " stok_bakiye REAL, " +
                    " stok_barkod1 TEXT, " +
                    " stok_barkod2 TEXT, " +
                    " stok_barkod3 TEXT, " +
                    " stok_barkod4 TEXT, " +
                    " stok_barkod5 TEXT, " +
                    " stok_barkod6 TEXT, " +
                    " stok_barkod7 TEXT, " +
                    " stok_barkod8 TEXT, " +
                    " stok_barkod9 TEXT, " +
                    " stok_barkod10 TEXT)");
        } catch (Exception ex) {
            String ss = "";
        }
    }

    public void DeleteStokKartlariTable(Context context) {
        DbConnection connection = new DbConnection(context);
        SQLiteDatabase db = connection.baglantiyiAc();
        db.execSQL("DROP TABLE IF EXISTS STOK_KARTLARI");
    }

    public void CreateFaturaViewTable(Context context) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            //db.execSQL("DROP TABLE IF EXISTS AYARLAR");

            db.execSQL("CREATE TABLE " + "FATURA" + "( " +
                    " id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    " fth_aciklamasi TEXT, " +
                    " fth_barkod1 TEXT, " +
                    " fth_belgeno TEXT, " +
                    " fth_birimi TEXT, " +
                    " fth_cari_kod TEXT, " +
                    " fth_cari_recno INTEGER, " +
                    " fth_degisim_tarihi TEXT, " +
                    " fth_cari_unvan1 TEXT, " +
                    " fth_depo_kodu TEXT, " +
                    " fth_giren_depo_kodu TEXT, " +
                    " fth_fiyati REAL, " +
                    " fth_fiyati2 REAL, " +
                    " fth_isk_tip TEXT, " +
                    " fth_iskonto1 INTEGER, " +
                    " fth_iskonto2 INTEGER, " +
                    " fth_iskonto3 INTEGER, " +
                    " fth_iskonto4 INTEGER, " +
                    " fth_iskonto5 INTEGER, " +
                    " fth_iskonto_tutari REAL, " +
                    " fth_kdv INTEGER, " +
                    " fth_kdv_dahilmi TEXT, " +
                    " fth_kdv_satis REAL, " +
                    " fth_kdv_tutari REAL, " +
                    " fth_maliyet REAL, " +
                    " fth_miktar REAL, " +
                    " fth_sirano INTEGER, " +
                    " fth_rectarih TEXT, " +
                    " fth_stok_recno INTEGER, " +
                    " fth_stokcinsi TEXT, " +
                    " fth_stokcinsi2 TEXT, " +
                    " fth_stokkodu TEXT, " +
                    " fth_tip TEXT, " +
                    " fth_tutari REAL, " +
                    " fth_tutari2 REAL, " +
                    " fth_tutari3 REAL, " +
                    " alis_fiyat REAL, " +
                    " maliyet_fiyat REAL, " +
                    " stok_bakiye INTEGER, " +
                    " tamamlandi INTEGER, " +
                    " aktarildi INTEGER)");
        } catch (Exception ex) {
            String ss = "";
        }
    }

    public void DeleteFaturaViewTable(Context context) {
        DbConnection connection = new DbConnection(context);
        SQLiteDatabase db = connection.baglantiyiAc();
        db.execSQL("DROP TABLE IF EXISTS FATURA");
    }

    public void CreateCariTable(Context context) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            //db.execSQL("DROP TABLE IF EXISTS AYARLAR");

            db.execSQL("CREATE TABLE " + "CARI" + "( " +
                    " id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    " cari_recno INTEGER, " +
                    " cari_kod TEXT, " +
                    " cari_unvan1 TEXT, " +
                    " cari_unvan2 TEXT, " +
                    " cari_bakiye REAL, " +
                    " durum TEXT)");
        } catch (Exception ex) {
            String ss = "";
        }
    }

    public void DeleteCariTable(Context context) {
        DbConnection connection = new DbConnection(context);
        SQLiteDatabase db = connection.baglantiyiAc();
        db.execSQL("DROP TABLE IF EXISTS CARI");
    }

    public void CreateStokSonHareketTable(Context context) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            //db.execSQL("DROP TABLE IF EXISTS STOKLAR");

            db.execSQL("CREATE TABLE " + "SON_HAREKET" + "( " +
                    " id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    " stok_recno INTEGER, " +
                    " stok_kod TEXT, " +
                    " stok_cinsi1 TEXT)");
        } catch (Exception ex) {

        }
    }

    public void CreateFaturaView(Context context) {
        DbConnection connection = new DbConnection(context);
        SQLiteDatabase db = connection.baglantiyiAc();
        //db.execSQL("DROP VIEW IF EXISTS FATURALARVIEW");

        try {

            String query = "create view FATURALARVIEW as  select fth_tip,f.fth_belgeno,f.fth_rectarih,f.fth_cari_recno,f.fth_cari_kod,f.fth_cari_unvan1,ifnull(sum(f.fth_tutari),0) as fth_tutari,f.aktarildi from FATURA as f group by fth_tip,f.fth_belgeno,f.fth_rectarih,f.fth_cari_recno,f.fth_cari_kod,f.fth_cari_unvan1";
            db.execSQL(query);
        } catch (SQLiteException ex) {
            String error = ex.getMessage();
        }


    }

    public void DeleteFaturaView(Context context) {
        DbConnection connection = new DbConnection(context);
        SQLiteDatabase db = connection.baglantiyiAc();
        db.execSQL("DROP VIEW IF EXISTS FATURALARVIEW");
    }

    public void CreateTahsilatTable(Context context) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            //db.execSQL("DROP TABLE IF EXISTS AYARLAR");

            db.execSQL("CREATE TABLE " + "TAHSILATLAR" + "( " +
                    " id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    " belgeno TEXT, " +
                    " cari_recno INTEGER, " +
                    " cari_kod TEXT, " +
                    " cari_unvan TEXT, " +
                    " depo_kod TEXT, " +
                    " depo_adi TEXT, " +
                    " kasa_kodu TEXT, " +
                    " kasa_adi TEXT, " +
                    " banka_kodu TEXT, " +
                    " banka_adi TEXT, " +
                    " plasiyer_kod TEXT, " +
                    " plasiyer_adi TEXT, " +
                    " tutar REAL, " +
                    " kullanici_kod TEXT, " +
                    " kullanici_ad TEXT, " +
                    " tip TEXT, " +
                    " odeme_tip TEXT, " +
                    " aciklama TEXT, " +
                    " aktarildi INTEGER)");
        } catch (Exception ex) {

        }
    }

    public void DeleteTahsilatTable(Context context) {
        DbConnection connection = new DbConnection(context);
        SQLiteDatabase db = connection.baglantiyiAc();
        db.execSQL("DROP TABLE IF EXISTS TAHSILATLAR");
    }

    public void CreatePCTUSReyonTable(Context context) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            //db.execSQL("DROP TABLE IF EXISTS AYARLAR");

            db.execSQL("CREATE TABLE " + "PCTUS_REYON" + "( " +
                    " id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    " pctusr_recno INTEGER, " +
                    " pctusr_reyon_adi TEXT, " +
                    " pctusr_aciklama TEXT)");
        } catch (Exception ex) {

        }
    }

    public void DeletePCTUSReyonTable(Context context) {
        DbConnection connection = new DbConnection(context);
        SQLiteDatabase db = connection.baglantiyiAc();
        db.execSQL("DROP TABLE IF EXISTS PCTUS_REYON");
    }

    public void CreatePCTUSUrunTable(Context context) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            //db.execSQL("DROP TABLE IF EXISTS AYARLAR");

            db.execSQL("CREATE TABLE " + "PCTUS_URUN" + "( " +
                    " id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    " pctus_recno INTEGER, " +
                    " pctus_stokkodu TEXT, " +
                    " pctus_stokcinsi TEXT, " +
                    " pctus_fiyat REAL, " +
                    " pctus_barkod TEXT, " +
                    " pctus_tus_sira2 INTEGER, " +
                    " pctus_reyon_rec INTEGER, " +
                    " pctus_aciklama TEXT, " +
                    " pctus_image TEXT)");
        } catch (Exception ex) {

        }
    }

    public void CreatedDepoKartTable(Context context) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            //db.execSQL("DROP TABLE IF EXISTS AYARLAR");

            db.execSQL("CREATE TABLE " + "DEPO_KART" + "( " +
                    " id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    " depo_recno INTEGER, " +
                    " depo_kod TEXT, " +
                    " depo_adi TEXT)");
        } catch (Exception ex) {

        }
    }

    public void DeletePCTUSUrunTable(Context context) {
        DbConnection connection = new DbConnection(context);
        SQLiteDatabase db = connection.baglantiyiAc();
        db.execSQL("DROP TABLE IF EXISTS PCTUS_URUN");
    }

    public void DeleteDepoKartTable(Context context) {
        DbConnection connection = new DbConnection(context);
        SQLiteDatabase db = connection.baglantiyiAc();
        db.execSQL("DROP TABLE IF EXISTS DEPO_KART");
    }

    public void CreateIPTable(Context context) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            //db.execSQL("DROP TABLE IF EXISTS AYARLAR");

            db.execSQL("CREATE TABLE " + "IP" + "( " +
                    " id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    " secili_ip int, " +
                    " dis_ip TEXT, " +
                    " ic_ip TEXT)");
        } catch (Exception ex) {

        }
    }

    public void DeleteIPTable(Context context) {
        DbConnection connection = new DbConnection(context);
        SQLiteDatabase db = connection.baglantiyiAc();
        db.execSQL("DROP TABLE IF EXISTS IP");
    }

    public void CreateA4SonBasilanTable(Context context) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            //db.execSQL("DROP TABLE IF EXISTS AYARLAR");

            db.execSQL("CREATE TABLE " + "PCTUS_URUN" + "( " +
                    " id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    " pctus_recno INTEGER, " +
                    " pctus_stokkodu TEXT, " +
                    " pctus_stokcinsi TEXT, " +
                    " pctus_fiyat REAL, " +
                    " pctus_barkod TEXT, " +
                    " pctus_tus_sira2 INTEGER, " +
                    " pctus_reyon_rec INTEGER, " +
                    " pctus_aciklama TEXT, " +
                    " pctus_image TEXT)");
        } catch (Exception ex) {

        }
    }

    @SuppressLint("Range")
    public List<FaturaHareketView> getFaturaViewList(Context context) {
        List<FaturaHareketView> orders = new ArrayList<>();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select * from FATURALARVIEW as s where s.aktarildi=0 ";


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                FaturaHareketView order = new FaturaHareketView();
                order.setFth_cari_unvan1(cursor.getString(cursor.getColumnIndex("fth_cari_unvan1")));
                order.setFth_cari_kod(cursor.getString(cursor.getColumnIndex("fth_cari_kod")));
                order.setFth_tutari(cursor.getDouble(cursor.getColumnIndex("fth_tutari")));
                order.setFth_belgeno(cursor.getString(cursor.getColumnIndex("fth_belgeno")));
                order.setFth_tarih(cursor.getString(cursor.getColumnIndex("fth_rectarih")));
                order.setFth_tip("FATURA");
                orders.add(order);
            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    @SuppressLint("Range")
    public List<FaturaHareketView> getFaturaViewBelgeNo(Context context, String belgeNo) {
        List<FaturaHareketView> orders = new ArrayList<>();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select * from FATURA as s where s.fth_belgeno='" + belgeNo + "'";


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                FaturaHareketView order = new FaturaHareketView();
                order.setFth_cari_unvan1(cursor.getString(cursor.getColumnIndex("fth_cari_unvan1")));
                order.setFth_cari_kod(cursor.getString(cursor.getColumnIndex("fth_cari_kod")));
                order.setFth_tutari(cursor.getDouble(cursor.getColumnIndex("fth_tutari")));
                order.setFth_belgeno(cursor.getString(cursor.getColumnIndex("fth_belgeno")));
                order.setFth_tarih(cursor.getString(cursor.getColumnIndex("fth_rectarih")));
                order.setFth_miktar(cursor.getInt(cursor.getColumnIndex("fth_miktar")));
                //order.setFth_cikan(cursor.getInt(cursor.getColumnIndex("fth_cikan")));
                //order.setFth_giren(cursor.getInt(cursor.getColumnIndex("fth_giren")));
                order.setFth_rectarih(cursor.getString(cursor.getColumnIndex("fth_rectarih")));
                //order.setFth_degisim_tarihi(cursor.getString(cursor.getColumnIndex("fth_degisim_tarihi")));
                //order.setFth_depokodu(cursor.getString(cursor.getColumnIndex("fth_depokodu")));
                order.setFth_cari_recno(cursor.getInt(cursor.getColumnIndex("fth_cari_recno")));
                order.setFth_fiyati(cursor.getDouble(cursor.getColumnIndex("fth_fiyati")));
                order.setStok_bakiye(cursor.getDouble(cursor.getColumnIndex("stok_bakiye")));
                order.setMaliyet_fiyat(cursor.getDouble(cursor.getColumnIndex("maliyet_fiyat")));
                order.setAlis_fiyat(cursor.getDouble(cursor.getColumnIndex("alis_fiyat")));
                order.setFth_kdv_dahilmi(cursor.getString(cursor.getColumnIndex("fth_kdv_dahilmi")));
                order.setFth_sirano(cursor.getInt(cursor.getColumnIndex("fth_sirano")));
                order.setFth_tip(cursor.getString(cursor.getColumnIndex("fth_tip")));
                order.setFth_iskonto1(cursor.getDouble(cursor.getColumnIndex("fth_iskonto1")));
                order.setFth_tutari2(cursor.getDouble(cursor.getColumnIndex("fth_tutari2")));
                order.setFth_tutari3(cursor.getDouble(cursor.getColumnIndex("fth_tutari3")));
                order.setFth_iskonto_tutari(cursor.getDouble(cursor.getColumnIndex("fth_iskonto_tutari")));
                order.setFth_kdv_tutari(cursor.getDouble(cursor.getColumnIndex("fth_kdv_tutari")));
                //order.setFth_yekun(cursor.getDouble(cursor.getColumnIndex("fth_yekun")));
                order.setFth_stokkodu(cursor.getString(cursor.getColumnIndex("fth_stokkodu")));
                //order.setFth_stokcinsi2(cursor.getString(cursor.getColumnIndex("fth_stokcinsi2")));
                order.setFth_stokcinsi(cursor.getString(cursor.getColumnIndex("fth_stokcinsi")));
                order.setFth_stok_recno(cursor.getInt(cursor.getColumnIndex("fth_stok_recno")));
                order.setFth_kdv_satis(cursor.getInt(cursor.getColumnIndex("fth_kdv_satis")));
                order.setFth_iskonto5(cursor.getDouble(cursor.getColumnIndex("fth_iskonto5")));
                order.setFth_iskonto4(cursor.getDouble(cursor.getColumnIndex("fth_iskonto4")));
                order.setFth_iskonto3(cursor.getDouble(cursor.getColumnIndex("fth_iskonto3")));
                order.setFth_iskonto2(cursor.getDouble(cursor.getColumnIndex("fth_iskonto2")));
                order.setFth_fiyati2(cursor.getDouble(cursor.getColumnIndex("fth_fiyati2")));
                order.setFth_birimi(cursor.getString(cursor.getColumnIndex("fth_birimi")));
                order.setFth_kdv(cursor.getInt(cursor.getColumnIndex("fth_kdv")));
                orders.add(order);
            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    @SuppressLint("Range")
    public List<FaturaHareketView> getFaturaViewListAll(Context context) {
        List<FaturaHareketView> orders = new ArrayList<>();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select * from FATURALARVIEW as s order by fth_rectarih desc";


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                FaturaHareketView order = new FaturaHareketView();
                order.setFth_cari_unvan1(cursor.getString(cursor.getColumnIndex("fth_cari_unvan1")));
                order.setFth_cari_kod(cursor.getString(cursor.getColumnIndex("fth_cari_kod")));
                order.setFth_tutari(cursor.getDouble(cursor.getColumnIndex("fth_tutari")));
                order.setFth_belgeno(cursor.getString(cursor.getColumnIndex("fth_belgeno")));
                order.setFth_tarih(cursor.getString(cursor.getColumnIndex("fth_rectarih")));
                order.setAktarildi(cursor.getInt(cursor.getColumnIndex("aktarildi")) > 0);
                order.setFth_tip("FATURA");
                orders.add(order);
            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    @SuppressLint("Range")
    public List<CARI_HESAPLAR> getCariHesaplar(Context context) {
        List<CARI_HESAPLAR> orders = new ArrayList<>();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select * from CARI as s ";


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                CARI_HESAPLAR order = new CARI_HESAPLAR();
                order.setCari_recno(cursor.getInt(cursor.getColumnIndex("cari_recno")));
                order.setCari_kod(cursor.getString(cursor.getColumnIndex("cari_kod")));
                order.setCari_unvan1(cursor.getString(cursor.getColumnIndex("cari_unvan1")));
                order.setCari_unvan2(cursor.getString(cursor.getColumnIndex("cari_unvan2")));
                order.setCari_bakiye(cursor.getDouble(cursor.getColumnIndex("cari_bakiye")));
                orders.add(order);
            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    @SuppressLint("Range")
    public List<CARI_HESAPLAR> getCariHesaplar(Context context, int cari_recno) {
        List<CARI_HESAPLAR> orders = new ArrayList<>();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select * from CARI as s where cari_recno=" + cari_recno;


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                CARI_HESAPLAR order = new CARI_HESAPLAR();
                order.setCari_recno(cursor.getInt(cursor.getColumnIndex("cari_recno")));
                order.setCari_kod(cursor.getString(cursor.getColumnIndex("cari_kod")));
                order.setCari_unvan1(cursor.getString(cursor.getColumnIndex("cari_unvan1")));
                order.setCari_unvan2(cursor.getString(cursor.getColumnIndex("cari_unvan2")));
                order.setCari_bakiye(cursor.getDouble(cursor.getColumnIndex("cari_bakiye")));
                orders.add(order);
            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    @SuppressLint("Range")
    public CARI_HESAPLAR getCariHesaplarBakiye(Context context, int cari_recno) {
        CARI_HESAPLAR orders = new CARI_HESAPLAR();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select fth_cari_recno as cari_recno ,fth_cari_kod as cari_kod,sum(fth_tutari) cari_bakiye from FATURA where (fth_tip='TSA' or fth_tip='PSA' or fth_tip='DCF') and fth_cari_recno=" + cari_recno + " group by fth_cari_recno,fth_cari_kod";


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                orders.setCari_recno(cursor.getInt(cursor.getColumnIndex("cari_recno")));
                orders.setCari_kod(cursor.getString(cursor.getColumnIndex("cari_kod")));
                orders.setCari_bakiye(cursor.getDouble(cursor.getColumnIndex("cari_bakiye")));

            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    @SuppressLint("Range")
    public CARI_HESAPLAR getCariHesaplarBakiyeTAHTED(Context context, int cari_recno) {
        CARI_HESAPLAR orders = new CARI_HESAPLAR();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select cari_recno as cari_recno ,cari_kod as cari_kod,sum(tutar) cari_bakiye from TAHSILATLAR where (tip='TAH') and cari_recno=" + cari_recno + " group by cari_recno,cari_kod";


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                orders.setCari_recno(cursor.getInt(cursor.getColumnIndex("cari_recno")));
                orders.setCari_kod(cursor.getString(cursor.getColumnIndex("cari_kod")));
                orders.setCari_bakiye(cursor.getDouble(cursor.getColumnIndex("cari_bakiye")));

            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    @SuppressLint("Range")
    public List<STOK_KARTLARI> getStokListesi(Context context, String search) {
        List<STOK_KARTLARI> orders = new ArrayList<>();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select * from STOK_KARTLARI as s where s.stok_barkod1='" + search + "' or s.stok_barkod2='" + search + "' or  s.stok_barkod3='" + search + "' or s.stok_barkod4='" + search + "' or s.stok_barkod5='" + search + "' or s.stok_cinsi1 like '%" + search + "%' or s.stok_kod like '%" + search + "%'";


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                STOK_KARTLARI order = new STOK_KARTLARI();
                order.setStok_recno(cursor.getInt(cursor.getColumnIndex("stok_recno")));
                order.setStok_kod(cursor.getString(cursor.getColumnIndex("stok_kod")));
                order.setStok_cinsi1(cursor.getString(cursor.getColumnIndex("stok_cinsi1")));
                order.setStok_cinsi2(cursor.getString(cursor.getColumnIndex("stok_cinsi1")));
                order.setStok_fiyati1(cursor.getDouble(cursor.getColumnIndex("stok_fiyati1")));
                order.setStok_fiyati2(cursor.getDouble(cursor.getColumnIndex("stok_fiyati2")));
                order.setStok_fiyati3(cursor.getDouble(cursor.getColumnIndex("stok_fiyati3")));
                order.setStok_alis(cursor.getDouble(cursor.getColumnIndex("stok_alis")));
                order.setStok_maliyet(cursor.getDouble(cursor.getColumnIndex("stok_maliyet")));
                order.setStok_satis_kdv(cursor.getInt(cursor.getColumnIndex("stok_satis_kdv")));
                order.setStok_bakiye(cursor.getDouble(cursor.getColumnIndex("stok_bakiye")));
                orders.add(order);
            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    @SuppressLint("Range")
    public List<STOK_KARTLARI> getStokListesiBarkod(Context context, String search) {
        List<STOK_KARTLARI> orders = new ArrayList<>();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select * from STOK_KARTLARI as s where s.stok_barkod1='" + search + "' or s.stok_barkod2='" + search + "' or s.stok_barkod3='" + search + "' or s.stok_barkod4='" + search + "' or s.stok_barkod5='" + search + "' or s.stok_barkod6='" + search + "' or s.stok_barkod7='" + search + "' or s.stok_barkod8='" + search + "' or s.stok_barkod9='" + search + "' or s.stok_barkod10='" + search + "'";


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                STOK_KARTLARI order = new STOK_KARTLARI();
                order.setStok_recno(cursor.getInt(cursor.getColumnIndex("stok_recno")));
                order.setStok_kod(cursor.getString(cursor.getColumnIndex("stok_kod")));
                order.setStok_cinsi1(cursor.getString(cursor.getColumnIndex("stok_cinsi1")));
                order.setStok_cinsi2(cursor.getString(cursor.getColumnIndex("stok_cinsi1")));
                order.setStok_fiyati1(cursor.getDouble(cursor.getColumnIndex("stok_fiyati1")));
                order.setStok_fiyati2(cursor.getDouble(cursor.getColumnIndex("stok_fiyati2")));
                order.setStok_fiyati3(cursor.getDouble(cursor.getColumnIndex("stok_fiyati3")));
                order.setStok_alis(cursor.getDouble(cursor.getColumnIndex("stok_alis")));
                order.setStok_maliyet(cursor.getDouble(cursor.getColumnIndex("stok_maliyet")));
                order.setStok_satis_kdv(cursor.getInt(cursor.getColumnIndex("stok_satis_kdv")));
                order.setStok_bakiye(cursor.getDouble(cursor.getColumnIndex("stok_bakiye")));
                orders.add(order);
            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    @SuppressLint("Range")
    public List<PCTUS_URUN> getPluUrunListAll(Context context) {
        List<PCTUS_URUN> orders = new ArrayList<>();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select * from PCTUS_URUN as s ";


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                PCTUS_URUN order = new PCTUS_URUN();
                order.setStok_image_data(cursor.getString(cursor.getColumnIndex("pctus_image")));
                order.setPctus_tus_sira2(cursor.getInt(cursor.getColumnIndex("pctus_tus_sira2")));
                order.setPctus_stokcinsi(cursor.getString(cursor.getColumnIndex("pctus_stokcinsi")));
                order.setStok_fiyati1(cursor.getDouble(cursor.getColumnIndex("pctus_fiyat")));
                order.setPctus_barkod(cursor.getString(cursor.getColumnIndex("pctus_barkod")));
                order.setPctus_stokkodu(cursor.getString(cursor.getColumnIndex("pctus_stokkodu")));
                orders.add(order);
            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    @SuppressLint("Range")
    public List<PCTUS_URUN> getPluUrunList(Context context, int reyon_recno) {
        List<PCTUS_URUN> orders = new ArrayList<>();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select * from PCTUS_URUN as s where pctus_reyon_rec=" + reyon_recno;


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                PCTUS_URUN order = new PCTUS_URUN();
                order.setStok_image_data(cursor.getString(cursor.getColumnIndex("pctus_image")));
                order.setPctus_tus_sira2(cursor.getInt(cursor.getColumnIndex("pctus_tus_sira2")));
                order.setPctus_stokcinsi(cursor.getString(cursor.getColumnIndex("pctus_stokcinsi")));
                order.setStok_fiyati1(cursor.getDouble(cursor.getColumnIndex("pctus_fiyat")));
                order.setPctus_barkod(cursor.getString(cursor.getColumnIndex("pctus_barkod")));
                order.setPctus_stokkodu(cursor.getString(cursor.getColumnIndex("pctus_stokkodu")));
                orders.add(order);
            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    @SuppressLint("Range")
    public List<PCTUS_REYON> getPluReyonList(Context context) {
        List<PCTUS_REYON> orders = new ArrayList<>();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select * from PCTUS_REYON as s ";


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                PCTUS_REYON order = new PCTUS_REYON();
                order.setPctusr_aciklama(cursor.getString(cursor.getColumnIndex("pctusr_aciklama")));
                order.setPctusr_recno(cursor.getInt(cursor.getColumnIndex("pctusr_recno")));
                order.setPctusr_reyon_Adi(cursor.getString(cursor.getColumnIndex("pctusr_reyon_adi")));
                orders.add(order);
            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    public boolean InsertAyarlar(Context _context, boolean oto_yazdir, String yazici_adi) {
        DeleteAyarlar(_context);
        DbConnection connection = new DbConnection(_context);
        SQLiteDatabase db = connection.baglantiyiAc();

        ContentValues values = new ContentValues();

        values.put("oto_yazdir", oto_yazdir);
        values.put("yazici_adi", yazici_adi);

        db.insertOrThrow("AYARLAR", null, values);


        return false;
    }

    private void DeleteAyarlar(Context _context) {

        DbConnection veritaban = new DbConnection(_context);
        SQLiteDatabase db = veritaban.baglantiyiAcRead();


        String query = "delete from AYARLAR";
        //String query = "select s.* from STOKLAR as s LIMIT " + pageNumber + "," + pageSize;

        db.execSQL(query);


        db.close();

        return;
    }

    public boolean InserSonHareket(Context _context, int stok_recno, String stok_kod, String stok_cinsi1) {
        DbConnection connection = new DbConnection(_context);
        SQLiteDatabase db = connection.baglantiyiAc();

        ContentValues values = new ContentValues();

        values.put("stok_recno", stok_recno);
        values.put("stok_kod", stok_kod);
        values.put("stok_cinsi1", stok_cinsi1);

        db.insertOrThrow("SON_HAREKET", null, values);


        return false;
    }

    @SuppressLint("Range")
    public StokAyarlar GetAyarlar(Context _context) {
        DbConnection veritaban = new DbConnection(_context);
        SQLiteDatabase db = veritaban.baglantiyiAcRead();
        StokAyarlar ayarlar = new StokAyarlar();

        String query = "select * from AYARLAR as s order by s.id desc LIMIT 1";


        final Cursor cursor = db.rawQuery(query, null);


        while (cursor.moveToNext()) {

            ayarlar.setOto_yazdir(cursor.getInt(cursor.getColumnIndex("oto_yazdir")) > 0);
            ayarlar.setYazici_adi(cursor.getString(cursor.getColumnIndex("yazici_adi")));
        }
        db.close();

        return ayarlar;
    }

    @SuppressLint("Range")
    public SonHareket GetSonHareket(Context _context) {
        DbConnection veritaban = new DbConnection(_context);
        SQLiteDatabase db = veritaban.baglantiyiAcRead();
        SonHareket sonHareket = new SonHareket();

        String query = "select * from SON_HAREKET as s order by id desc LIMIT 1";


        final Cursor cursor = db.rawQuery(query, null);


        while (cursor.moveToNext()) {

            sonHareket.setStok_recno(cursor.getInt(cursor.getColumnIndex("stok_recno")));
            sonHareket.setStok_barkod1("");
            sonHareket.setStok_cinsi1(cursor.getString(cursor.getColumnIndex("stok_cinsi1")));
            sonHareket.setStok_kod(cursor.getString(cursor.getColumnIndex("stok_kod")));
        }
        db.close();

        return sonHareket;
    }

    public boolean FaturaInsert(Context context, List<FaturaHareketView> hareketView) {


        DbConnection connection = new DbConnection(context);
        SQLiteDatabase db = connection.baglantiyiAc();


        try {
            for (FaturaHareketView ff :
                    hareketView) {


                ContentValues values = new ContentValues();
                values.put("fth_aciklamasi", ff.getFth_aciklamasi());
                values.put("fth_barkod1", ff.getFth_barkod1());
                values.put("fth_belgeno", ff.getFth_belgeno());
                values.put("fth_birimi", ff.getFth_birimi());
                values.put("fth_cari_kod", ff.getFth_cari_kod());
                values.put("fth_cari_recno", ff.getFth_cari_recno());
                values.put("fth_degisim_tarihi", ff.getFth_degisim_tarihi());
                values.put("fth_cari_unvan1", ff.getFth_cari_unvan1());
                values.put("fth_depo_kodu", ff.getFth_depokodu());
                values.put("fth_giren_depo_kodu", ff.getFth_giren_depo_kod());
                values.put("fth_fiyati", ff.getFth_fiyati());
                values.put("fth_fiyati2", ff.getFth_fiyati2());
                values.put("fth_isk_tip", ff.getFth_isk_tip());
                values.put("fth_iskonto1", ff.getFth_iskonto1());
                values.put("fth_iskonto2", ff.getFth_iskonto2());
                values.put("fth_iskonto3", ff.getFth_iskonto3());
                values.put("fth_iskonto4", ff.getFth_iskonto4());
                values.put("fth_iskonto5", ff.getFth_iskonto5());
                values.put("fth_iskonto_tutari", ff.getFth_iskonto_tutari());
                values.put("fth_kdv", ff.getFth_kdv());
                values.put("fth_kdv_dahilmi", ff.getFth_kdv_dahilmi());
                values.put("fth_kdv_satis", ff.getFth_kdv_satis());
                values.put("fth_kdv_tutari", ff.getFth_kdv_tutari());
                values.put("fth_maliyet", ff.getFth_maliyet());
                values.put("fth_miktar", ff.getFth_miktar());
                values.put("fth_sirano", ff.getFth_sirano());
                values.put("fth_rectarih", ff.getFth_rectarih());
                values.put("fth_stok_recno", ff.getFth_stok_recno());
                values.put("fth_stokcinsi", ff.getFth_stokcinsi());
                values.put("fth_stokcinsi2", ff.getFth_stokcinsi2());
                values.put("fth_stokkodu", ff.getFth_stokkodu());
                values.put("fth_tip", ff.getFth_tip());
                values.put("fth_tutari", ff.getFth_tutari());
                values.put("fth_tutari2", ff.getFth_tutari2());
                values.put("fth_tutari3", ff.getFth_tutari3());
                values.put("alis_fiyat", ff.getAlis_fiyat());
                values.put("maliyet_fiyat", ff.getMaliyet_fiyat());
                values.put("stok_bakiye", ff.getStok_bakiye());
                values.put("tamamlandi", ff.getTamamlandi());
                values.put("aktarildi", 0);


                db.insertOrThrow("FATURA", null, values);


            }
        } catch (Exception ex) {
            String error = ex.getMessage();
        }


        return false;

    }

    public boolean FaturaInsertV2(Context context, FaturaHareketView ff) {


        DbConnection connection = new DbConnection(context);
        SQLiteDatabase db = connection.baglantiyiAc();


        try {
            ContentValues values = new ContentValues();
            values.put("fth_aciklamasi", ff.getFth_aciklamasi());
            values.put("fth_barkod1", ff.getFth_barkod1());
            values.put("fth_belgeno", ff.getFth_belgeno());
            values.put("fth_birimi", ff.getFth_birimi());
            values.put("fth_cari_kod", ff.getFth_cari_kod());
            values.put("fth_cari_recno", ff.getFth_cari_recno());
            values.put("fth_degisim_tarihi", ff.getFth_degisim_tarihi());
            values.put("fth_cari_unvan1", ff.getFth_cari_unvan1());
            values.put("fth_depo_kodu", ff.getFth_depokodu());
            values.put("fth_giren_depo_kodu", ff.getFth_giren_depo_kod());
            values.put("fth_fiyati", ff.getFth_fiyati());
            values.put("fth_fiyati2", ff.getFth_fiyati2());
            values.put("fth_isk_tip", ff.getFth_isk_tip());
            values.put("fth_iskonto1", ff.getFth_iskonto1());
            values.put("fth_iskonto2", ff.getFth_iskonto2());
            values.put("fth_iskonto3", ff.getFth_iskonto3());
            values.put("fth_iskonto4", ff.getFth_iskonto4());
            values.put("fth_iskonto5", ff.getFth_iskonto5());
            values.put("fth_iskonto_tutari", ff.getFth_iskonto_tutari());
            values.put("fth_kdv", ff.getFth_kdv());
            values.put("fth_kdv_dahilmi", ff.getFth_kdv_dahilmi());
            values.put("fth_kdv_satis", ff.getFth_kdv_satis());
            values.put("fth_kdv_tutari", ff.getFth_kdv_tutari());
            values.put("fth_maliyet", ff.getFth_maliyet());
            values.put("fth_miktar", ff.getFth_miktar());
            values.put("fth_sirano", ff.getFth_sirano());
            values.put("fth_rectarih", ff.getFth_rectarih());
            values.put("fth_stok_recno", ff.getFth_stok_recno());
            values.put("fth_stokcinsi", ff.getFth_stokcinsi());
            values.put("fth_stokcinsi2", ff.getFth_stokcinsi2());
            values.put("fth_stokkodu", ff.getFth_stokkodu());
            values.put("fth_tip", ff.getFth_tip());
            values.put("fth_tutari", ff.getFth_tutari());
            values.put("fth_tutari2", ff.getFth_tutari2());
            values.put("fth_tutari3", ff.getFth_tutari3());
            values.put("alis_fiyat", ff.getAlis_fiyat());
            values.put("maliyet_fiyat", ff.getMaliyet_fiyat());
            values.put("stok_bakiye", ff.getStok_bakiye());
            values.put("tamamlandi", ff.getTamamlandi());
            values.put("aktarildi", 0);


            db.insertOrThrow("FATURA", null, values);
        } catch (Exception ex) {
            String error = ex.getMessage();
            return false;
        }


        return true;

    }

    public boolean FaturaAktarim(Context context, int aktarim, String belgeNo) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            String query = "update FATURA set aktarildi=" + aktarim + " where fth_belgeno='" + belgeNo + "'";

            db.execSQL(query);
        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return false;
    }

    public boolean FaturaDeleteBelgeNo(Context context, String belgeNo) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            String query = "delete from FATURA where fth_belgeno='" + belgeNo + "'";

            db.execSQL(query);
        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return false;
    }

    public boolean FaturaAktarimDelete(Context context, String belgeNo) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            String query = "delete from FATURA where fth_belgeno='" + belgeNo + "'";

            db.execSQL(query);
        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return false;
    }

    public boolean TahsilatAktarim(Context context, int aktarim, String belgeNo) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            String query = "update TAHSILATLAR set aktarildi=" + aktarim + " where belgeno='" + belgeNo + "'";

            db.execSQL(query);
        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return false;
    }

    public boolean insert(Context context, String query) {
        try {
            DbConnection connection = new DbConnection(context);
            SQLiteDatabase db = connection.baglantiyiAc();
            db.execSQL(query);
        } catch (Exception ex) {
            //Toast.makeText(_context, ex.getMessage(), Toast.LENGTH_SHORT).show();
            return false;
        }
        return false;
    }

    public boolean TahsilatTediyeInsert(Context context, TahsilatTediyeView ff) {


        DbConnection connection = new DbConnection(context);
        SQLiteDatabase db = connection.baglantiyiAc();


        try {

            ContentValues values = new ContentValues();
            values.put("belgeno", ff.getBelgeno());
            values.put("cari_recno", ff.getCari_recno());
            values.put("cari_kod", ff.getCari_kod());
            values.put("cari_unvan", ff.getCari_unvan());
            values.put("depo_kod", ff.getDepo_kod());
            values.put("depo_adi", ff.getDepo_adi());
            values.put("kasa_kodu", ff.getKasa_kodu());
            values.put("kasa_adi", ff.getKasa_adi());
            values.put("banka_kodu", ff.getBanka_kodu());
            values.put("banka_adi", ff.getBanka_adi());
            values.put("plasiyer_kod", ff.getPlasiyer_kod());
            values.put("plasiyer_adi", ff.getPlasiyer_adi());
            values.put("tutar", ff.getTutar());
            values.put("kullanici_kod", ff.getKullanici_kod());
            values.put("kullanici_ad", ff.getKullanici_ad());
            values.put("tip", ff.getTip());
            values.put("odeme_tip", ff.getOdeme_tip());
            values.put("aciklama", ff.getAciklama());
            values.put("aktarildi", 0);


            db.insertOrThrow("TAHSILATLAR", null, values);

        } catch (Exception ex) {
            String error = ex.getMessage();
        }


        return false;

    }

    @SuppressLint("Range")
    public List<FaturaHareketView> getTahsilatTediyeViewList(Context context) {
        List<FaturaHareketView> orders = new ArrayList<>();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select * from TAHSILATLAR as s ";


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                FaturaHareketView order = new FaturaHareketView();
                order.setFth_cari_kod(cursor.getString(cursor.getColumnIndex("cari_kod")));
                order.setFth_cari_unvan1(cursor.getString(cursor.getColumnIndex("cari_unvan")));
                order.setFth_tutari(cursor.getDouble(cursor.getColumnIndex("tutar")));
                order.setFth_belgeno(cursor.getString(cursor.getColumnIndex("belgeno")));
                order.setFth_tip(cursor.getString(cursor.getColumnIndex("tip")));
                order.setAktarildi(cursor.getInt(cursor.getColumnIndex("aktarildi")) > 0);
                orders.add(order);
            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    @SuppressLint("Range")
    public List<TahsilatTediyeView> getTahsilatTediyViewList(Context context) {
        List<TahsilatTediyeView> orders = new ArrayList<>();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select * from TAHSILATLAR as s where s.aktarildi=0 ";


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                TahsilatTediyeView order = new TahsilatTediyeView();
                order.setBelgeno(cursor.getString(cursor.getColumnIndex("belgeno")));
                order.setCari_recno(cursor.getInt(cursor.getColumnIndex("cari_recno")));
                order.setCari_kod(cursor.getString(cursor.getColumnIndex("cari_kod")));
                order.setCari_unvan(cursor.getString(cursor.getColumnIndex("cari_unvan")));
                order.setDepo_kod(cursor.getString(cursor.getColumnIndex("depo_kod")));
                order.setDepo_adi(cursor.getString(cursor.getColumnIndex("depo_adi")));
                order.setKasa_kodu(cursor.getString(cursor.getColumnIndex("kasa_kodu")));
                order.setKasa_adi(cursor.getString(cursor.getColumnIndex("kasa_adi")));
                order.setBanka_kodu(cursor.getString(cursor.getColumnIndex("banka_kodu")));
                order.setBanka_adi(cursor.getString(cursor.getColumnIndex("banka_adi")));
                order.setPlasiyer_kod(cursor.getString(cursor.getColumnIndex("plasiyer_kod")));
                order.setPlasiyer_adi(cursor.getString(cursor.getColumnIndex("plasiyer_adi")));
                order.setTutar(cursor.getDouble(cursor.getColumnIndex("tutar")));
                order.setKullanici_kod(cursor.getString(cursor.getColumnIndex("kullanici_kod")));
                order.setKullanici_ad(cursor.getString(cursor.getColumnIndex("kullanici_ad")));
                order.setTip(cursor.getString(cursor.getColumnIndex("tip")));
                order.setOdeme_tip(cursor.getString(cursor.getColumnIndex("odeme_tip")));
                order.setAciklama(cursor.getString(cursor.getColumnIndex("aciklama")));
                orders.add(order);
            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    public Double GetLocalBakiye(Context context, int cari_recno) {
        Double tutar = 0.0;

        ;

        List<CARI_HESAPLAR> cari = getCariHesaplar(context, cari_recno);
        CARI_HESAPLAR cariBakiye = getCariHesaplarBakiye(context, cari_recno);
        CARI_HESAPLAR cariBakiyeTAH = getCariHesaplarBakiyeTAHTED(context, cari_recno);
        if (cari != null) {
            for (CARI_HESAPLAR cc :
                    cari) {
                tutar = cc.getCari_bakiye();
                continue;
            }

            tutar += cariBakiye.getCari_bakiye();
            tutar -= cariBakiyeTAH.getCari_bakiye();


        }


        return tutar;
    }

    @SuppressLint("Range")
    public List<DEPO_KART> getDepoKartList(Context context) {
        List<DEPO_KART> orders = new ArrayList<>();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select * from DEPO_KART as s ";


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                DEPO_KART order = new DEPO_KART();
                order.setDepo_recno(cursor.getInt(cursor.getColumnIndex("depo_recno")));
                order.setDepo_kod(cursor.getString(cursor.getColumnIndex("depo_kod")));
                order.setDepo_adi(cursor.getString(cursor.getColumnIndex("depo_adi")));
                orders.add(order);
            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }

    @SuppressLint("Range")
    public List<FaturaHareketView> getFaturaList(Context context) {
        List<FaturaHareketView> orders = new ArrayList<>();

        try {
            DbConnection veritaban = new DbConnection(context);
            SQLiteDatabase db = veritaban.baglantiyiAcRead();


            String query = "select * from FATURA as s where s.tamamlandi=0";


            final Cursor cursor = db.rawQuery(query, null);


            while (cursor.moveToNext()) {
                FaturaHareketView order = new FaturaHareketView();
                order.setFth_cari_unvan1(cursor.getString(cursor.getColumnIndex("fth_cari_unvan1")));
                order.setFth_cari_kod(cursor.getString(cursor.getColumnIndex("fth_cari_kod")));
                order.setFth_tutari(cursor.getDouble(cursor.getColumnIndex("fth_tutari")));
                order.setFth_belgeno(cursor.getString(cursor.getColumnIndex("fth_belgeno")));
                order.setFth_tarih(cursor.getString(cursor.getColumnIndex("fth_rectarih")));
                order.setFth_miktar(cursor.getInt(cursor.getColumnIndex("fth_miktar")));
                //order.setFth_cikan(cursor.getInt(cursor.getColumnIndex("fth_cikan")));
                //order.setFth_giren(cursor.getInt(cursor.getColumnIndex("fth_giren")));
                order.setFth_rectarih(cursor.getString(cursor.getColumnIndex("fth_rectarih")));
                //order.setFth_degisim_tarihi(cursor.getString(cursor.getColumnIndex("fth_degisim_tarihi")));
                //order.setFth_depokodu(cursor.getString(cursor.getColumnIndex("fth_depokodu")));
                order.setFth_cari_recno(cursor.getInt(cursor.getColumnIndex("fth_cari_recno")));
                order.setFth_fiyati(cursor.getDouble(cursor.getColumnIndex("fth_fiyati")));
                order.setStok_bakiye(cursor.getDouble(cursor.getColumnIndex("stok_bakiye")));
                order.setMaliyet_fiyat(cursor.getDouble(cursor.getColumnIndex("maliyet_fiyat")));
                order.setAlis_fiyat(cursor.getDouble(cursor.getColumnIndex("alis_fiyat")));
                order.setFth_kdv_dahilmi(cursor.getString(cursor.getColumnIndex("fth_kdv_dahilmi")));
                order.setFth_sirano(cursor.getInt(cursor.getColumnIndex("fth_sirano")));
                order.setFth_tip(cursor.getString(cursor.getColumnIndex("fth_tip")));
                order.setFth_iskonto1(cursor.getDouble(cursor.getColumnIndex("fth_iskonto1")));
                order.setFth_tutari2(cursor.getDouble(cursor.getColumnIndex("fth_tutari2")));
                order.setFth_tutari3(cursor.getDouble(cursor.getColumnIndex("fth_tutari3")));
                order.setFth_iskonto_tutari(cursor.getDouble(cursor.getColumnIndex("fth_iskonto_tutari")));
                order.setFth_kdv_tutari(cursor.getDouble(cursor.getColumnIndex("fth_kdv_tutari")));
                //order.setFth_yekun(cursor.getDouble(cursor.getColumnIndex("fth_yekun")));
                order.setFth_stokkodu(cursor.getString(cursor.getColumnIndex("fth_stokkodu")));
                //order.setFth_stokcinsi2(cursor.getString(cursor.getColumnIndex("fth_stokcinsi2")));
                order.setFth_stokcinsi(cursor.getString(cursor.getColumnIndex("fth_stokcinsi")));
                order.setFth_stok_recno(cursor.getInt(cursor.getColumnIndex("fth_stok_recno")));
                order.setFth_kdv_satis(cursor.getInt(cursor.getColumnIndex("fth_kdv_satis")));
                order.setFth_iskonto5(cursor.getDouble(cursor.getColumnIndex("fth_iskonto5")));
                order.setFth_iskonto4(cursor.getDouble(cursor.getColumnIndex("fth_iskonto4")));
                order.setFth_iskonto3(cursor.getDouble(cursor.getColumnIndex("fth_iskonto3")));
                order.setFth_iskonto2(cursor.getDouble(cursor.getColumnIndex("fth_iskonto2")));
                order.setFth_fiyati2(cursor.getDouble(cursor.getColumnIndex("fth_fiyati2")));
                order.setFth_birimi(cursor.getString(cursor.getColumnIndex("fth_birimi")));
                order.setFth_kdv(cursor.getInt(cursor.getColumnIndex("fth_kdv")));
                orders.add(order);
            }
            db.close();

        } catch (Exception ex) {
            String error = ex.getMessage();
        }
        return orders;
    }


}
