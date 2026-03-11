package com.example.petkommobilapp.VIEW;

import com.example.petkommobilapp.DATA.CARI_HESAPLAR;

public class PetkomCariViewList extends CARI_HESAPLAR {
    public double alinan;
    public double odenen;
    public boolean alindi;
    public boolean odendi;
    public String baslangic_tarih_str;
    public String bitis_tarih_str;
    public int kalan_gun;

    public String getBaslangic_tarih_str() {
        return baslangic_tarih_str;
    }

    public void setBaslangic_tarih_str(String baslangic_tarih_str) {
        this.baslangic_tarih_str = baslangic_tarih_str;
    }

    public String getBitis_tarih_str() {
        return bitis_tarih_str;
    }

    public void setBitis_tarih_str(String bitis_tarih_str) {
        this.bitis_tarih_str = bitis_tarih_str;
    }

    public int getKalan_gun() {
        return kalan_gun;
    }

    public void setKalan_gun(int kalan_gun) {
        this.kalan_gun = kalan_gun;
    }

    public double getAlinan() {
        return alinan;
    }

    public void setAlinan(double alinan) {
        this.alinan = alinan;
    }

    public double getOdenen() {
        return odenen;
    }

    public void setOdenen(double odenen) {
        this.odenen = odenen;
    }

    public boolean isAlindi() {
        return alindi;
    }

    public void setAlindi(boolean alindi) {
        this.alindi = alindi;
    }

    public boolean isOdendi() {
        return odendi;
    }

    public void setOdendi(boolean odendi) {
        this.odendi = odendi;
    }
}
