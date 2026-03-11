package com.example.petkommobilapp.VIEW;


import com.example.petkommobilapp.DATA.Fatura;

import java.util.List;

public class FaturaView {
    public Fatura fatura;
    public List<FaturaHareketView> faturaHareket;

    public double eski_bakiye;
    public double yeni_bakiye;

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

    public Fatura getFatura() {
        return fatura;
    }

    public void setFatura(Fatura fatura) {
        this.fatura = fatura;
    }

    public List<FaturaHareketView> getFaturaHareket() {
        return faturaHareket;
    }

    public void setFaturaHareket(List<FaturaHareketView> faturaHareket) {
        this.faturaHareket = faturaHareket;
    }
}
