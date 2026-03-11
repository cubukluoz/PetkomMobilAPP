package com.example.petkommobilapp.DATA;

public class STOK_IADE_KART {

    public int id ;
    public int cari_id ;

    public String cari_kod ;

    public String cari_unvan ;
    public boolean tamamlandi ;
    public String tamamlanma_zamani;
    public String kayit_zamani ;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCari_id() {
        return cari_id;
    }

    public void setCari_id(int cari_id) {
        this.cari_id = cari_id;
    }

    public String getCari_kod() {
        return cari_kod;
    }

    public void setCari_kod(String cari_kod) {
        this.cari_kod = cari_kod;
    }

    public String getCari_unvan() {
        return cari_unvan;
    }

    public void setCari_unvan(String cari_unvan) {
        this.cari_unvan = cari_unvan;
    }

    public boolean isTamamlandi() {
        return tamamlandi;
    }

    public void setTamamlandi(boolean tamamlandi) {
        this.tamamlandi = tamamlandi;
    }

    public String getTamamlanma_zamani() {
        return tamamlanma_zamani;
    }

    public void setTamamlanma_zamani(String tamamlanma_zamani) {
        this.tamamlanma_zamani = tamamlanma_zamani;
    }

    public String getKayit_zamani() {
        return kayit_zamani;
    }

    public void setKayit_zamani(String kayit_zamani) {
        this.kayit_zamani = kayit_zamani;
    }
}
