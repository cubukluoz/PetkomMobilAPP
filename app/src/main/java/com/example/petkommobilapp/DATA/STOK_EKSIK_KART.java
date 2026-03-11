package com.example.petkommobilapp.DATA;

public class STOK_EKSIK_KART {
    public int id;
    public String tarih;
    public int cari_recno;
    public String cari_kod;
    public String cari_unvan;
    public double tutar;
    public byte[] pdf;
    public String pdf_url;
    public String excel_url;
    public String image_url;

    public String getExcel_url() {
        return excel_url;
    }

    public void setExcel_url(String excel_url) {
        this.excel_url = excel_url;
    }

    public String getImage_url() {
        return image_url;
    }

    public void setImage_url(String image_url) {
        this.image_url = image_url;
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

    public double getTutar() {
        return tutar;
    }

    public void setTutar(double tutar) {
        this.tutar = tutar;
    }

    public byte[] getPdf() {
        return pdf;
    }

    public void setPdf(byte[] pdf) {
        this.pdf = pdf;
    }

    public String getPdf_url() {
        return pdf_url;
    }

    public void setPdf_url(String pdf_url) {
        this.pdf_url = pdf_url;
    }
}
