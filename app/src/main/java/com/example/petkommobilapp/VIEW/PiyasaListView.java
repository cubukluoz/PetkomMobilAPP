package com.example.petkommobilapp.VIEW;

public class PiyasaListView {
    public String tarih;
    public Double tutar;
    public Double odenen;
    public Double eft;
    public Double alinan;
    public int ziyaret;
    public Double kalan;

    public Double getEft() {
        return eft;
    }

    public void setEft(Double eft) {
        this.eft = eft;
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

    public Double getOdenen() {
        return odenen;
    }

    public void setOdenen(Double odenen) {
        this.odenen = odenen;
    }

    public Double getAlinan() {
        return alinan;
    }

    public void setAlinan(Double alinan) {
        this.alinan = alinan;
    }

    public int getZiyaret() {
        return ziyaret;
    }

    public void setZiyaret(int ziyaret) {
        this.ziyaret = ziyaret;
    }

    public Double getKalan() {
        return kalan;
    }

    public void setKalan(Double kalan) {
        this.kalan = kalan;
    }
}
