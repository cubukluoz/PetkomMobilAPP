package com.example.petkommobilapp.VIEW;

import java.util.ArrayList;
import java.util.List;

public class FaturaTip {
    public String tip;
    public String aciklama;


    public static List<String> getList() {

        List<String> _fatura = new ArrayList<>();

        _fatura.add("SATIŞ IRSALIYE-SIS");
        _fatura.add("MAL ALIM FATURASI-ALS");
        _fatura.add("PERAKENDE SATIŞ FATURASI-PSA");
        _fatura.add("TOPTAN SATIŞ FATURASI-TSA");
        _fatura.add("ALIŞ İADE FATURASI-IMA");
        _fatura.add("DEPO GİRİŞ FİŞİ-DGF");
        _fatura.add("DEPO ÇIKIŞ FİŞİ-DCF");
        _fatura.add("DEPOLAR ARASI TRANSFER-DTR");


        return _fatura;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }
}
