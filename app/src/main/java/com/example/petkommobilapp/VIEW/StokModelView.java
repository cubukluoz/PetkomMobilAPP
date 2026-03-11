package com.example.petkommobilapp.VIEW;


import com.example.petkommobilapp.DATA.STOK_KARTLARI;

public class StokModelView {

    public STOK_KARTLARI stok;
    public int cari_recno;
    public int miktar;
    public int cikan;
    public String images;
    public int pctus_reyon;


    public STOK_KARTLARI getStok() {
        return stok;
    }

    public void setStok(STOK_KARTLARI stok) {
        this.stok = stok;
    }

    public int getCari_recno() {
        return cari_recno;
    }

    public void setCari_recno(int cari_recno) {
        this.cari_recno = cari_recno;
    }

    public int getMiktar() {
        return miktar;
    }

    public void setMiktar(int miktar) {
        this.miktar = miktar;
    }

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public int getPctus_reyon() {
        return pctus_reyon;
    }

    public void setPctus_reyon(int pctus_reyon) {
        this.pctus_reyon = pctus_reyon;
    }

    public int getCikan() {
        return cikan;
    }

    public void setCikan(int cikan) {
        this.cikan = cikan;
    }
}
