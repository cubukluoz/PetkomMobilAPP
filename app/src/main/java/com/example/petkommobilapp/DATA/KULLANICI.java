package com.example.petkommobilapp.DATA;

public class KULLANICI {
    public int id;
    public String kullanıcı_adi;
    public String sifre;
    public String ad_soyad;
    public int yetki_id;
    public String depo_kodu;

    public String dizayn;
    public String fatura_ekrani;


    public String getFatura_ekrani() {
        return fatura_ekrani;
    }

    public void setFatura_ekrani(String fatura_ekrani) {
        this.fatura_ekrani = fatura_ekrani;
    }

    public String getDizayn() {
        return dizayn;
    }

    public void setDizayn(String dizayn) {
        this.dizayn = dizayn;
    }

    public String getDepo_kodu() {
        return depo_kodu;
    }

    public void setDepo_kodu(String depo_kodu) {
        this.depo_kodu = depo_kodu;
    }

    public boolean isLogin ;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getKullanıcı_adi() {
        return kullanıcı_adi;
    }

    public void setKullanıcı_adi(String kullanıcı_adi) {
        this.kullanıcı_adi = kullanıcı_adi;
    }

    public String getSifre() {
        return sifre;
    }

    public void setSifre(String sifre) {
        this.sifre = sifre;
    }

    public String getAd_soyad() {
        return ad_soyad;
    }

    public void setAd_soyad(String ad_soyad) {
        this.ad_soyad = ad_soyad;
    }

    public int getYetki_id() {
        return yetki_id;
    }

    public void setYetki_id(int yetki_id) {
        this.yetki_id = yetki_id;
    }

    public boolean isLogin() {
        return isLogin;
    }

    public void setLogin(boolean login) {
        isLogin = login;
    }
}
