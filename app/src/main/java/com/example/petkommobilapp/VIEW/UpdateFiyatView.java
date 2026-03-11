package com.example.petkommobilapp.VIEW;

import java.util.List;

public class UpdateFiyatView {
    public List<StokFiyat> fiyatList;
    public boolean etiketBas;
    public int etiket_miktar;
    public String dizaynAdi;

    public String tip;

    public String kuladi;

    public boolean petkom_yaz;


    public boolean isPetkom_yaz() {
        return petkom_yaz;
    }

    public void setPetkom_yaz(boolean petkom_yaz) {
        this.petkom_yaz = petkom_yaz;
    }

    public String getKuladi() {
        return kuladi;
    }

    public void setKuladi(String kuladi) {
        this.kuladi = kuladi;
    }

    public  int fiyat_tip;

    public int getFiyat_tip() {
        return fiyat_tip;
    }

    public void setFiyat_tip(int fiyat_tip) {
        this.fiyat_tip = fiyat_tip;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public String getDizaynAdi() {
        return dizaynAdi;
    }

    public void setDizaynAdi(String dizaynAdi) {
        this.dizaynAdi = dizaynAdi;
    }

    public List<StokFiyat> getFiyatList() {
        return fiyatList;
    }

    public void setFiyatList(List<StokFiyat> fiyatList) {
        this.fiyatList = fiyatList;
    }

    public boolean isEtiketBas() {
        return etiketBas;
    }

    public void setEtiketBas(boolean etiketBas) {
        this.etiketBas = etiketBas;
    }

    public int getEtiket_miktar() {
        return etiket_miktar;
    }

    public void setEtiket_miktar(int etiket_miktar) {
        this.etiket_miktar = etiket_miktar;
    }
}
