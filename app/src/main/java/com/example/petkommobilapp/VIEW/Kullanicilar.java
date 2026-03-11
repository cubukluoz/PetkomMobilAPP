package com.example.petkommobilapp.VIEW;

public class Kullanicilar {

    public int id;
    public String kullanici;
    public String sifre;
    public String AdSoyad;
    public int yetki;
    public String DepoKodu;
    public String Dizayn;

    public String fatura_ekrani;

    public String getFatura_ekrani() {
        return fatura_ekrani;
    }

    public void setFatura_ekrani(String fatura_ekrani) {
        this.fatura_ekrani = fatura_ekrani;
    }

    public String getDizayn() {
        return Dizayn;
    }

    public void setDizayn(String dizayn) {
        Dizayn = dizayn;
    }

    public String getDepoKodu() {
        return DepoKodu;
    }

    public void setDepoKodu(String depoKodu) {
        DepoKodu = depoKodu;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getYetki() {
        return yetki;
    }

    public void setYetki(int yetki) {
        this.yetki = yetki;
    }

    public String getKullanici() {
        return kullanici;
    }

    public void setKullanici(String kullanici) {
        this.kullanici = kullanici;
    }

    public String getSifre() {
        return sifre;
    }

    public void setSifre(String sifre) {
        this.sifre = sifre;
    }

    public String getAdSoyad() {
        return AdSoyad;
    }

    public void setAdSoyad(String adSoyad) {
        AdSoyad = adSoyad;
    }
}
