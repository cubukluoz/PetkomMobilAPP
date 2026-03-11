package com.example.petkommobilapp.VIEW;

public class Api2Result {
    public String status;
    public String message;
    public String stok_kod;
    public String stok_barkod;
    public String cari_kod;
    public int resultId;
    public double eski_bakiye ;
    public double yeni_bakiye;
    public String pdf_url;

    public double getEski_bakiye() {
        return eski_bakiye;
    }

    public void setEski_bakiye(double eski_bakiye) {
        this.eski_bakiye = eski_bakiye;
    }

    public double getYeni_bakiye() {
        return yeni_bakiye;
    }

    public void setYeni_bakiye(double yeni_bakiye) {
        this.yeni_bakiye = yeni_bakiye;
    }

    public String getPdf_url() {
        return pdf_url;
    }

    public void setPdf_url(String pdf_url) {
        this.pdf_url = pdf_url;
    }

    public String getCari_kod() {
        return cari_kod;
    }

    public void setCari_kod(String cari_kod) {
        this.cari_kod = cari_kod;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getStok_kod() {
        return stok_kod;
    }

    public void setStok_kod(String stok_kod) {
        this.stok_kod = stok_kod;
    }

    public int getResultId() {
        return resultId;
    }

    public void setResultId(int resultId) {
        this.resultId = resultId;
    }

    public String getStok_barkod() {
        return stok_barkod;
    }

    public void setStok_barkod(String stok_barkod) {
        this.stok_barkod = stok_barkod;
    }
}
