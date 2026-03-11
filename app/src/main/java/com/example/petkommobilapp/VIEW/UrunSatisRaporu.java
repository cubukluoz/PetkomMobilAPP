package com.example.petkommobilapp.VIEW;

public class UrunSatisRaporu {

    public String tarih;
    public String stok_kod;
    public String barkod;
    public String stok_adi;
    public String reyon;
    public int miktar;
    public double tutar;
    public int stok_recno;

    public int getStok_recno() {
        return stok_recno;
    }

    public void setStok_recno(int stok_recno) {
        this.stok_recno = stok_recno;
    }

    public String getTarih() {
        return tarih;
    }

    public void setTarih(String tarih) {
        this.tarih = tarih;
    }

    public String getStok_kod() {
        return stok_kod;
    }

    public void setStok_kod(String stok_kod) {
        this.stok_kod = stok_kod;
    }

    public String getBarkod() {
        return barkod;
    }

    public void setBarkod(String barkod) {
        this.barkod = barkod;
    }

    public String getStok_adi() {
        return stok_adi;
    }

    public void setStok_adi(String stok_adi) {
        this.stok_adi = stok_adi;
    }

    public String getReyon() {
        return reyon;
    }

    public void setReyon(String reyon) {
        this.reyon = reyon;
    }

    public int getMiktar() {
        return miktar;
    }

    public void setMiktar(int miktar) {
        this.miktar = miktar;
    }

    public double getTutar() {
        return tutar;
    }

    public void setTutar(double tutar) {
        this.tutar = tutar;
    }
}
