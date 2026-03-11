package com.example.petkommobilapp.DATA;

public class STOK_IADE {

    public int id;
    public int cari_recno;
    public int miktar;
    public String barkod;
    public String aciklama;
    public String urun_adi;
    public String cari_unvan1;

    public String cari_kod;

    public String kod;
    public String kayit_zamani;

    public int stok_recno;
    public boolean tamamlandi;
    public String tamamlama_zamani;


    public String getTamamlama_zamani() {
        return tamamlama_zamani;
    }

    public void setTamamlama_zamani(String tamamlama_zamani) {
        this.tamamlama_zamani = tamamlama_zamani;
    }

    public boolean isTamamlandi() {
        return tamamlandi;
    }

    public void setTamamlandi(boolean tamamlandi) {
        this.tamamlandi = tamamlandi;
    }

    public int getStok_recno() {
        return stok_recno;
    }

    public void setStok_recno(int stok_recno) {
        this.stok_recno = stok_recno;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getBarkod() {
        return barkod;
    }

    public void setBarkod(String barkod) {
        this.barkod = barkod;
    }

    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }

    public String getUrun_adi() {
        return urun_adi;
    }

    public void setUrun_adi(String urun_adi) {
        this.urun_adi = urun_adi;
    }

    public String getCari_unvan1() {
        return cari_unvan1;
    }

    public void setCari_unvan1(String cari_unvan1) {
        this.cari_unvan1 = cari_unvan1;
    }

    public String getCari_kod() {
        return cari_kod;
    }

    public void setCari_kod(String cari_kod) {
        this.cari_kod = cari_kod;
    }

    public String getKod() {
        return kod;
    }

    public void setKod(String kod) {
        this.kod = kod;
    }

    public String getKayit_zamani() {
        return kayit_zamani;
    }

    public void setKayit_zamani(String kayit_zamani) {
        this.kayit_zamani = kayit_zamani;
    }
}
