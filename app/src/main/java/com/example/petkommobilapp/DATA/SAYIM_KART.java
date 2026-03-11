package com.example.petkommobilapp.DATA;

import java.util.List;

public class SAYIM_KART {

    public int say_recno;
    public String say_tarih;
    public String say_degisimtarihi;
    public String say_kesintarihi;
    public String say_depokodu;
    public String say_depoadi;
    public boolean say_sec;
    public boolean say_kesin;
    public int say_kesin2;
    public String say_terminal_rec;
    public String say_aciklama;
    public List<SAYIM_HAREKET> hareket;


    public List<SAYIM_HAREKET> get_hareket() {
        return hareket;
    }

    public void set_hareket(List<SAYIM_HAREKET> hareket) {
        this.hareket = hareket;
    }

    public int getSay_recno() {
        return say_recno;
    }

    public void setSay_recno(int say_recno) {
        this.say_recno = say_recno;
    }

    public String getSay_tarih() {
        return say_tarih;
    }

    public void setSay_tarih(String say_tarih) {
        this.say_tarih = say_tarih;
    }

    public String getSay_degisimtarihi() {
        return say_degisimtarihi;
    }

    public void setSay_degisimtarihi(String say_degisimtarihi) {
        this.say_degisimtarihi = say_degisimtarihi;
    }

    public String getSay_kesintarihi() {
        return say_kesintarihi;
    }

    public void setSay_kesintarihi(String say_kesintarihi) {
        this.say_kesintarihi = say_kesintarihi;
    }

    public String getSay_depokodu() {
        return say_depokodu;
    }

    public void setSay_depokodu(String say_depokodu) {
        this.say_depokodu = say_depokodu;
    }

    public String getSay_depoadi() {
        return say_depoadi;
    }

    public void setSay_depoadi(String say_depoadi) {
        this.say_depoadi = say_depoadi;
    }

    public boolean isSay_sec() {
        return say_sec;
    }

    public void setSay_sec(boolean say_sec) {
        this.say_sec = say_sec;
    }

    public boolean isSay_kesin() {
        return say_kesin;
    }

    public void setSay_kesin(boolean say_kesin) {
        this.say_kesin = say_kesin;
    }

    public int getSay_kesin2() {
        return say_kesin2;
    }

    public void setSay_kesin2(int say_kesin2) {
        this.say_kesin2 = say_kesin2;
    }

    public String getSay_terminal_rec() {
        return say_terminal_rec;
    }

    public void setSay_terminal_rec(String say_terminal_rec) {
        this.say_terminal_rec = say_terminal_rec;
    }

    public String getSay_aciklama() {
        return say_aciklama;
    }

    public void setSay_aciklama(String say_aciklama) {
        this.say_aciklama = say_aciklama;
    }
}
