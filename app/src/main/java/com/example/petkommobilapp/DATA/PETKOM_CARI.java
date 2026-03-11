package com.example.petkommobilapp.DATA;

public class PETKOM_CARI {

    public int id;
    public int petkom_cari_id ;
    public Double kapora;
    public Double kredi_tutari;
    public Double aylik_odeme_tutari;
    public String link;
    public String aciklama;

    public String not;
    public String baslangic_tarih;
    public String bitis_tarih;
    public String kayit_zamani;
    public boolean alici;
    public boolean satici;



    public boolean isAlici() {
        return alici;
    }

    public void setAlici(boolean alici) {
        this.alici = alici;
    }

    public boolean isSatici() {
        return satici;
    }

    public void setSatici(boolean satici) {
        this.satici = satici;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPetkom_cari_id() {
        return petkom_cari_id;
    }

    public void setPetkom_cari_id(int petkom_cari_id) {
        this.petkom_cari_id = petkom_cari_id;
    }

    public Double getKapora() {
        return kapora;
    }

    public void setKapora(Double kapora) {
        this.kapora = kapora;
    }

    public Double getKredi_tutari() {
        return kredi_tutari;
    }

    public void setKredi_tutari(Double kredi_tutari) {
        this.kredi_tutari = kredi_tutari;
    }

    public Double getAylik_odeme_tutari() {
        return aylik_odeme_tutari;
    }

    public void setAylik_odeme_tutari(Double aylik_odeme_tutari) {
        this.aylik_odeme_tutari = aylik_odeme_tutari;
    }

    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }

    public String getNot() {
        return not;
    }

    public void setNot(String not) {
        this.not = not;
    }

    public String getBaslangic_tarih() {
        return baslangic_tarih;
    }

    public void setBaslangic_tarih(String baslangic_tarih) {
        this.baslangic_tarih = baslangic_tarih;
    }

    public String getBitis_tarih() {
        return bitis_tarih;
    }

    public void setBitis_tarih(String bitis_tarih) {
        this.bitis_tarih = bitis_tarih;
    }

    public String getKayit_zamani() {
        return kayit_zamani;
    }

    public void setKayit_zamani(String kayit_zamani) {
        this.kayit_zamani = kayit_zamani;
    }
}
