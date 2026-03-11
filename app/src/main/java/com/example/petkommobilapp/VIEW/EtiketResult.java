package com.example.petkommobilapp.VIEW;

public class EtiketResult {
    public String stok_cinsi;
    public String barkod;
    public boolean status;
    public String message;

    public String fiyat;

    public String getStok_cinsi() {
        return stok_cinsi;
    }

    public void setStok_cinsi(String stok_cinsi) {
        this.stok_cinsi = stok_cinsi;
    }

    public String getFiyat() {
        return fiyat;
    }

    public void setFiyat(String fiyat) {
        this.fiyat = fiyat;
    }

    public String getStok_Cinsi() {
        return stok_cinsi;
    }

    public void setStok_Cinsi(String stok_cinsi) {
        stok_cinsi = stok_cinsi;
    }

    public String getBarkod() {
        return barkod;
    }

    public void setBarkod(String barkod) {
        barkod = barkod;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
