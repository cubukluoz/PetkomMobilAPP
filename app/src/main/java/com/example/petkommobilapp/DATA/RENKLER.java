package com.example.petkommobilapp.DATA;

import android.graphics.Color;

public class RENKLER {

    public int id;
    public int cari_id;

    public String cari_kod;

    public String cari_unvan;
    public String renk;
    public String renk_rgb;

    public Color color;

    public int miktar;
    public String birim;
    public int stok_id;

    public String getCari_unvan() {
        return cari_unvan;
    }

    public void setCari_unvan(String cari_unvan) {
        this.cari_unvan = cari_unvan;
    }

    public String getBirim() {
        return birim;
    }

    public void setBirim(String birim) {
        this.birim = birim;
    }

    public int getStok_id() {
        return stok_id;
    }

    public void setStok_id(int stok_id) {
        this.stok_id = stok_id;
    }

    public int getMiktar() {
        return miktar;
    }

    public void setMiktar(int miktar) {
        this.miktar = miktar;
    }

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

    public String getRenk() {
        return renk;
    }

    public void setRenk(String renk) {
        this.renk = renk;
    }

    public String getRenk_rgb() {
        return renk_rgb;
    }

    public void setRenk_rgb(String renk_rgb) {
        this.renk_rgb = renk_rgb;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}
