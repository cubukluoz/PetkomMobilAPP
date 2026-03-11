package com.example.petkommobilapp.DATA;

public class PIYASA {

    public int id;

    public String tarih;

    public Double tutar;
    public Double eft;
    public String kayit_zamani;


    public Double getEft() {
        return eft;
    }

    public void setEft(Double eft) {
        this.eft = eft;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTarih() {
        return tarih;
    }

    public void setTarih(String tarih) {
        this.tarih = tarih;
    }

    public Double getTutar() {
        return tutar;
    }

    public void setTutar(Double tutar) {
        this.tutar = tutar;
    }

    public String getKayit_zamani() {
        return kayit_zamani;
    }

    public void setKayit_zamani(String kayit_zamani) {
        this.kayit_zamani = kayit_zamani;
    }
}
