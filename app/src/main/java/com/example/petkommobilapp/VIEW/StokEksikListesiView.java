package com.example.petkommobilapp.VIEW;


import com.example.petkommobilapp.DATA.RENKLER;

import java.util.List;

public class StokEksikListesiView {
    public int id;
    public int stok_recno;
    public String stok_kod;
    public String stok_cinsi1;
    public String stok_barkod1;
    public String stok_barkod2;
    public float stok_alis;
    public float stok_maliyet;
    public float stok_satis;
    public int cari_recno;
    public String cari_kod;
    public String cari_unvan;
    public String cari_email;
    public String cari_tel1;
    public int miktar;
    public String aciklama;
    public int toplam_miktar;
    public boolean selected;
    public String stok_image_data;
    public String images;
    public float stok_fiyati1;
    public String stok_birim1;
    public String stok_birim2;
    public int stok_birim2_mik;
    public int stok_birim3_mik;
    public List<RENKLER> renkList;
    public String birim;
    public Double yeni_fiyat;
    public int fiyat_tip;

    public String reyon;

    public String alt_reyon;
    public String alt_reyon2;
    public String alt_reyon3;

    public String getAlt_reyon2() {
        return alt_reyon2;
    }

    public void setAlt_reyon2(String alt_reyon2) {
        this.alt_reyon2 = alt_reyon2;
    }

    public String getAlt_reyon3() {
        return alt_reyon3;
    }

    public void setAlt_reyon3(String alt_reyon3) {
        this.alt_reyon3 = alt_reyon3;
    }

    public String getReyon() {
        return reyon;
    }

    public void setReyon(String reyon) {
        this.reyon = reyon;
    }

    public String getAlt_reyon() {
        return alt_reyon;
    }

    public void setAlt_reyon(String alt_reyon) {
        this.alt_reyon = alt_reyon;
    }

    public int getFiyat_tip() {
        return fiyat_tip;
    }

    public void setFiyat_tip(int fiyat_tip) {
        this.fiyat_tip = fiyat_tip;
    }

    public Double getYeni_fiyat() {
        return yeni_fiyat;
    }

    public void setYeni_fiyat(Double yeni_fiyat) {
        this.yeni_fiyat = yeni_fiyat;
    }

    public int getStok_birim3_mik() {
        return stok_birim3_mik;
    }

    public void setStok_birim3_mik(int stok_birim3_mik) {
        this.stok_birim3_mik = stok_birim3_mik;
    }

    public String getStok_barkod2() {
        return stok_barkod2;
    }

    public void setStok_barkod2(String stok_barkod2) {
        this.stok_barkod2 = stok_barkod2;
    }

    public String getBirim() {
        return birim;
    }

    public void setBirim(String birim) {
        this.birim = birim;
    }

    public List<RENKLER> getRenkList() {
        return renkList;
    }

    public void setRenkList(List<RENKLER> renkList) {
        this.renkList = renkList;
    }

    public String getStok_barkod1() {
        return stok_barkod1;
    }

    public void setStok_barkod1(String stok_barkod1) {
        this.stok_barkod1 = stok_barkod1;
    }

    public int getStok_birim2_mik() {
        return stok_birim2_mik;
    }

    public void setStok_birim2_mik(int stok_birim2_mik) {
        this.stok_birim2_mik = stok_birim2_mik;
    }

    public float getStok_satis() {
        return stok_satis;
    }

    public void setStok_satis(float stok_satis) {
        this.stok_satis = stok_satis;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }

    public int getMiktar() {
        return miktar;
    }

    public void setMiktar(int miktar) {
        this.miktar = miktar;
    }

    public int getStok_recno() {
        return stok_recno;
    }

    public void setStok_recno(int stok_recno) {
        this.stok_recno = stok_recno;
    }

    public String getStok_kod() {
        return stok_kod;
    }

    public void setStok_kod(String stok_kod) {
        this.stok_kod = stok_kod;
    }

    public String getStok_cinsi1() {
        return stok_cinsi1;
    }

    public void setStok_cinsi1(String stok_cinsi1) {
        this.stok_cinsi1 = stok_cinsi1;
    }

    public float getStok_alis() {
        return stok_alis;
    }

    public void setStok_alis(float stok_alis) {
        this.stok_alis = stok_alis;
    }

    public float getStok_maliyet() {
        return stok_maliyet;
    }

    public void setStok_maliyet(float stok_maliyet) {
        this.stok_maliyet = stok_maliyet;
    }

    public int getCari_recno() {
        return cari_recno;
    }

    public void setCari_recno(int cari_recno) {
        this.cari_recno = cari_recno;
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

    public String getCari_email() {
        return cari_email;
    }

    public void setCari_email(String cari_email) {
        this.cari_email = cari_email;
    }

    public String getCari_tel1() {
        return cari_tel1;
    }

    public void setCari_tel1(String cari_tel1) {
        this.cari_tel1 = cari_tel1;
    }

    public int getToplam_miktar() {
        return toplam_miktar;
    }

    public void setToplam_miktar(int toplam_miktar) {
        this.toplam_miktar = toplam_miktar;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    public String getStok_image_data() {
        return stok_image_data;
    }

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public void setStok_image_data(String stok_image_data) {
        this.stok_image_data = stok_image_data;


    }

    public float getStok_fiyati1() {
        return stok_fiyati1;
    }

    public void setStok_fiyati1(float stok_fiyati1) {
        this.stok_fiyati1 = stok_fiyati1;
    }

    public String getStok_birim1() {
        return stok_birim1;
    }

    public void setStok_birim1(String stok_birim1) {
        this.stok_birim1 = stok_birim1;
    }

    public String getStok_birim2() {
        return stok_birim2;
    }

    public void setStok_birim2(String stok_birim2) {
        this.stok_birim2 = stok_birim2;
    }
}
