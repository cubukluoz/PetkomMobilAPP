package com.example.petkommobilapp.VIEW;


import com.example.petkommobilapp.DATA.Fatura;

import java.util.List;

public class FaturaHareketView {

    public int fth_recno;

    public String fth_ozelkod;

    public int fth_fatrecno;

    public int fth_sirano;

    public int fth_stok_recno;

    public int fth_cari_recno;

    public String fth_belgeno;

    public String fth_degisim_tarihi;

    public String fth_tip;

    public String fth_rectarih;

    public String fth_tarih;

    public String fth_cari_kod;

    public String fth_cari_unvan1;

    public String fth_stokkodu;

    public String fth_stokcinsi;

    public String fth_stokcinsi2;

    public String fth_birimi;

    public String fth_kdv_dahilmi;

    public double fth_miktar;

    public double fth_fiyati;
    public double fth_fiyati1;

    public double fth_fiyati2;


    public double fth_fiyati3;

    public double fth_tutari;

    public double fth_tutari2;

    public double fth_tutari3;

    public double fth_yekun;

    public double fth_kdv_tutari;

    public int fth_kdv;

    public int fth_kdv_satis;

    public double fth_iskonto_tutari;

    public double fth_iskonto1;

    public double fth_iskonto2;

    public double fth_iskonto3;

    public double fth_iskonto4;

    public double fth_iskonto5;

    public String fth_isk_tip;

    public String fth_depokodu;

    public double fth_maliyet;

    public String fth_barkod1;

    public String fth_aciklamasi;

    public double fth_giren;

    public double fth_cikan;

    public boolean select;

    public double alis_fiyat;

    public double maliyet_fiyat;

    public double stok_bakiye;

    public boolean aktarildi;

    public String odeme_tipi;

    public int miktar;

    public int tamamlandi;

    public String getFth_ozelkod() {
        return fth_ozelkod;
    }

    public void setFth_ozelkod(String fth_ozelkod) {
        this.fth_ozelkod = fth_ozelkod;
    }

    public double getFth_fiyati1() {
        return fth_fiyati1;
    }

    public void setFth_fiyati1(double fth_fiyati1) {
        this.fth_fiyati1 = fth_fiyati1;
    }

    public int getTamamlandi() {
        return tamamlandi;
    }

    public void setTamamlandi(int tamamlandi) {
        this.tamamlandi = tamamlandi;
    }

    public String fth_giren_depo_kod;

    public String getFth_giren_depo_kod() {
        return fth_giren_depo_kod;
    }

    public void setFth_giren_depo_kod(String fth_giren_depo_kod) {
        this.fth_giren_depo_kod = fth_giren_depo_kod;
    }

    public int getMiktar() {
        return miktar;
    }

    public void setMiktar(int miktar) {
        this.miktar = miktar;
    }

    public String getOdeme_tipi() {
        return odeme_tipi;
    }

    public void setOdeme_tipi(String odeme_tipi) {
        this.odeme_tipi = odeme_tipi;
    }

    public double getFth_fiyati3() {
        return fth_fiyati3;
    }

    public void setFth_fiyati3(double fth_fiyati3) {
        this.fth_fiyati3 = fth_fiyati3;
    }

    public boolean isAktarildi() {
        return aktarildi;
    }

    public void setAktarildi(boolean aktarildi) {
        this.aktarildi = aktarildi;
    }

    public double getStok_bakiye() {
        return stok_bakiye;
    }

    public void setStok_bakiye(double stok_bakiye) {
        this.stok_bakiye = stok_bakiye;
    }

    public double getAlis_fiyat() {
        return alis_fiyat;
    }

    public void setAlis_fiyat(double alis_fiyat) {
        this.alis_fiyat = alis_fiyat;
    }

    public double getMaliyet_fiyat() {
        return maliyet_fiyat;
    }

    public void setMaliyet_fiyat(double maliyet_fiyat) {
        this.maliyet_fiyat = maliyet_fiyat;
    }

    public FaturaHareketView hesaplama() {

        double yekun = 0;
        double iskonto1 = 0;
        double iskonto2 = 0;
        double iskonto3 = 0;
        double iskonto4 = 0;
        double iskonto5 = 0;
        double iskontoToplam = 0;
        double araToplam = this.getFth_miktar() * this.getFth_fiyati();

        if (this.getFth_iskonto1() != 0)
            iskonto1 = (araToplam * this.getFth_iskonto1()) / 100;

        if (this.getFth_iskonto2() != 0)
            iskonto2 = (araToplam * this.getFth_iskonto2()) / 100;

        if (this.getFth_iskonto3() != 0)
            iskonto3 = (araToplam * this.getFth_iskonto3()) / 100;

        if (this.getFth_iskonto4() != 0)
            iskonto4 = (araToplam * this.getFth_iskonto4()) / 100;

        if (this.getFth_iskonto5() != 0)
            iskonto5 = (araToplam * this.getFth_iskonto5()) / 100;

        iskontoToplam = iskonto1 + iskonto2 + iskonto3 + iskonto4 + iskonto5;

        this.setFth_iskonto_tutari(iskontoToplam);
        this.setFth_tutari(araToplam);


        yekun = araToplam - iskontoToplam;

        //araToplam = yekun - iskontoToplam;

        this.setFth_yekun(yekun);

        this.setFth_tutari3(araToplam);

        double kdvToplam = (yekun * this.getFth_kdv()) / 100;

        this.setFth_kdv_tutari(kdvToplam);

        double genelToplam = yekun + kdvToplam;

        this.setFth_tutari2(genelToplam);


        return this;

    }

    public FaturaHareketView hesaplamaDahil() {

        double yekun = 0;
        double iskonto1 = 0;
        double iskonto2 = 0;
        double iskonto3 = 0;
        double iskonto4 = 0;
        double iskonto5 = 0;
        double iskontoToplam = 0;
        double araToplam = this.getFth_miktar() * this.getFth_fiyati();

        if (this.getFth_iskonto1() != 0)
            iskonto1 = (araToplam * this.getFth_iskonto1()) / 100;

        if (this.getFth_iskonto2() != 0)
            iskonto2 = (araToplam * this.getFth_iskonto2()) / 100;

        if (this.getFth_iskonto3() != 0)
            iskonto3 = (araToplam * this.getFth_iskonto3()) / 100;

        if (this.getFth_iskonto4() != 0)
            iskonto4 = (araToplam * this.getFth_iskonto4()) / 100;

        if (this.getFth_iskonto5() != 0)
            iskonto5 = (araToplam * this.getFth_iskonto5()) / 100;

        iskontoToplam = iskonto1 + iskonto2 + iskonto3 + iskonto4 + iskonto5;

        this.setFth_iskonto_tutari(iskontoToplam);
        yekun = araToplam - iskontoToplam;

        this.setFth_yekun(yekun);

        //araToplam = yekun - iskontoToplam;


        double kdvToplam = yekun - (yekun / (Double.valueOf("1") + (Double.valueOf(this.getFth_kdv()) / 100)));

        this.setFth_kdv_tutari(kdvToplam);

        double genelToplam = araToplam;

        this.setFth_tutari2(genelToplam);

        this.setFth_iskonto_tutari(iskontoToplam);

        this.setFth_tutari3(yekun);
        this.setFth_tutari2(yekun);
        this.setFth_tutari(araToplam);

        return this;

    }

    public Fatura getFatura(List<FaturaHareketView> _hareket) {

        double kdv1 = 0, kdv2 = 0, kdv3 = 0, kdv4 = 0, kdv5 = 0;
        double matrah1 = 0, matrah2 = 0, matrah3 = 0, matrah4 = 0, matrah5 = 0;
        double kdv_toplami = 0;
        double genel_toplam = 0;
        double genel_yekun = 0;
        double iskonto_tutari = 0;
        double ara_toplam = 0;
        Fatura _fatura = new Fatura();
        for (FaturaHareketView ff :
                _hareket) {
            if (ff.getFth_kdv() == 1) {
                kdv2 += ff.getFth_kdv_tutari();
                matrah2 += ff.getFth_yekun();
            } else if (ff.getFth_kdv() == 8) {
                kdv3 += ff.getFth_kdv_tutari();
                matrah3 += ff.getFth_yekun();
            } else if (ff.getFth_kdv() == 18) {
                kdv4 += ff.getFth_kdv_tutari();
                matrah4 += ff.getFth_yekun();
            }

            genel_toplam += ff.getFth_tutari2();
            kdv_toplami += ff.getFth_kdv_tutari();
            genel_yekun += ff.getFth_tutari();
            iskonto_tutari += ff.getFth_iskonto_tutari();
            ara_toplam += ff.getFth_tutari3();
        }


        _fatura.setFat_kdv1(kdv1);
        _fatura.setFat_kdv2(kdv2);
        _fatura.setFat_kdv3(kdv3);
        _fatura.setFat_kdv4(kdv4);
        _fatura.setFat_kdv5(kdv5);

        _fatura.setFat_matrah1(matrah1);
        _fatura.setFat_matrah2(matrah2);
        _fatura.setFat_matrah3(matrah3);
        _fatura.setFat_matrah4(matrah4);
        _fatura.setFat_matrah5(matrah5);


        _fatura.setFat_kdv_toplami(kdv_toplami);
        _fatura.setFat_genel_toplam(genel_toplam);
        _fatura.setFat_genel_yekun(genel_yekun);
        _fatura.setFat_iskonto_tutari(iskonto_tutari);
        _fatura.setFat_ara_toplam(ara_toplam);
        _fatura.setFat_aratoplam(ara_toplam);
        _fatura.setFat_tutari(genel_toplam);


        return _fatura;
    }

    public double getToplam(List<FaturaHareketView> _hareket) {
        double toplam = 0;

        for (FaturaHareketView ff :
                _hareket) {
            toplam += ff.getFth_tutari2();
        }

        return toplam;
    }

    public double getFth_giren() {
        return fth_giren;
    }

    public void setFth_giren(double fth_giren) {
        this.fth_giren = fth_giren;
    }

    public double getFth_cikan() {
        return fth_cikan;
    }

    public void setFth_cikan(double fth_cikan) {
        this.fth_cikan = fth_cikan;
    }

    public boolean isSelect() {
        return select;
    }

    public void setSelect(boolean select) {
        this.select = select;
    }

    public int getFth_recno() {
        return fth_recno;
    }

    public void setFth_recno(int fth_recno) {
        this.fth_recno = fth_recno;
    }

    public int getFth_fatrecno() {
        return fth_fatrecno;
    }

    public void setFth_fatrecno(int fth_fatrecno) {
        this.fth_fatrecno = fth_fatrecno;
    }

    public int getFth_sirano() {
        return fth_sirano;
    }

    public void setFth_sirano(int fth_sirano) {
        this.fth_sirano = fth_sirano;
    }

    public int getFth_stok_recno() {
        return fth_stok_recno;
    }

    public void setFth_stok_recno(int fth_stok_recno) {
        this.fth_stok_recno = fth_stok_recno;
    }

    public int getFth_cari_recno() {
        return fth_cari_recno;
    }

    public void setFth_cari_recno(int fth_cari_recno) {
        this.fth_cari_recno = fth_cari_recno;
    }

    public String getFth_belgeno() {
        return fth_belgeno;
    }

    public void setFth_belgeno(String fth_belgeno) {
        this.fth_belgeno = fth_belgeno;
    }

    public String getFth_degisim_tarihi() {
        return fth_degisim_tarihi;
    }

    public void setFth_degisim_tarihi(String fth_degisim_tarihi) {
        this.fth_degisim_tarihi = fth_degisim_tarihi;
    }

    public String getFth_tip() {
        return fth_tip;
    }

    public void setFth_tip(String fth_tip) {
        this.fth_tip = fth_tip;
    }

    public String getFth_rectarih() {
        return fth_rectarih;
    }

    public void setFth_rectarih(String fth_rectarih) {
        this.fth_rectarih = fth_rectarih;
    }

    public String getFth_tarih() {
        return fth_tarih;
    }

    public void setFth_tarih(String fth_tarih) {
        this.fth_tarih = fth_tarih;
    }

    public String getFth_cari_kod() {
        return fth_cari_kod;
    }

    public void setFth_cari_kod(String fth_cari_kod) {
        this.fth_cari_kod = fth_cari_kod;
    }

    public String getFth_cari_unvan1() {
        return fth_cari_unvan1;
    }

    public void setFth_cari_unvan1(String fth_cari_unvan1) {
        this.fth_cari_unvan1 = fth_cari_unvan1;
    }

    public String getFth_stokkodu() {
        return fth_stokkodu;
    }

    public void setFth_stokkodu(String fth_stokkodu) {
        this.fth_stokkodu = fth_stokkodu;
    }

    public String getFth_stokcinsi() {
        return fth_stokcinsi;
    }

    public void setFth_stokcinsi(String fth_stokcinsi) {
        this.fth_stokcinsi = fth_stokcinsi;
    }

    public String getFth_stokcinsi2() {
        return fth_stokcinsi2;
    }

    public void setFth_stokcinsi2(String fth_stokcinsi2) {
        this.fth_stokcinsi2 = fth_stokcinsi2;
    }

    public String getFth_birimi() {
        return fth_birimi;
    }

    public void setFth_birimi(String fth_birimi) {
        this.fth_birimi = fth_birimi;
    }

    public String getFth_kdv_dahilmi() {
        return fth_kdv_dahilmi;
    }

    public void setFth_kdv_dahilmi(String fth_kdv_dahilmi) {
        this.fth_kdv_dahilmi = fth_kdv_dahilmi;
    }

    public double getFth_miktar() {
        return fth_miktar;
    }

    public void setFth_miktar(double fth_miktar) {
        this.fth_miktar = fth_miktar;
    }

    public double getFth_fiyati() {
        return fth_fiyati;
    }

    public void setFth_fiyati(double fth_fiyati) {
        this.fth_fiyati = fth_fiyati;
    }

    public double getFth_fiyati2() {
        return fth_fiyati2;
    }

    public void setFth_fiyati2(double fth_fiyati2) {
        this.fth_fiyati2 = fth_fiyati2;
    }

    public double getFth_tutari() {
        return fth_tutari;
    }

    public void setFth_tutari(double fth_tutari) {
        this.fth_tutari = fth_tutari;
    }

    public double getFth_tutari2() {
        return fth_tutari2;
    }

    public void setFth_tutari2(double fth_tutari2) {
        this.fth_tutari2 = fth_tutari2;
    }

    public double getFth_tutari3() {
        return fth_tutari3;
    }

    public void setFth_tutari3(double fth_tutari3) {
        this.fth_tutari3 = fth_tutari3;
    }

    public double getFth_yekun() {
        return fth_yekun;
    }

    public void setFth_yekun(double fth_yekun) {
        this.fth_yekun = fth_yekun;
    }

    public double getFth_kdv_tutari() {
        return fth_kdv_tutari;
    }

    public void setFth_kdv_tutari(double fth_kdv_tutari) {
        this.fth_kdv_tutari = fth_kdv_tutari;
    }

    public int getFth_kdv() {
        return fth_kdv;
    }

    public void setFth_kdv(int fth_kdv) {
        this.fth_kdv = fth_kdv;
    }

    public int getFth_kdv_satis() {
        return fth_kdv_satis;
    }

    public void setFth_kdv_satis(int fth_kdv_satis) {
        this.fth_kdv_satis = fth_kdv_satis;
    }

    public double getFth_iskonto_tutari() {
        return fth_iskonto_tutari;
    }

    public void setFth_iskonto_tutari(double fth_iskonto_tutari) {
        this.fth_iskonto_tutari = fth_iskonto_tutari;
    }

    public double getFth_iskonto1() {
        return fth_iskonto1;
    }

    public void setFth_iskonto1(double fth_iskonto1) {
        this.fth_iskonto1 = fth_iskonto1;
    }

    public double getFth_iskonto2() {
        return fth_iskonto2;
    }

    public void setFth_iskonto2(double fth_iskonto2) {
        this.fth_iskonto2 = fth_iskonto2;
    }

    public double getFth_iskonto3() {
        return fth_iskonto3;
    }

    public void setFth_iskonto3(double fth_iskonto3) {
        this.fth_iskonto3 = fth_iskonto3;
    }

    public double getFth_iskonto4() {
        return fth_iskonto4;
    }

    public void setFth_iskonto4(double fth_iskonto4) {
        this.fth_iskonto4 = fth_iskonto4;
    }

    public double getFth_iskonto5() {
        return fth_iskonto5;
    }

    public void setFth_iskonto5(double fth_iskonto5) {
        this.fth_iskonto5 = fth_iskonto5;
    }

    public String getFth_isk_tip() {
        return fth_isk_tip;
    }

    public void setFth_isk_tip(String fth_isk_tip) {
        this.fth_isk_tip = fth_isk_tip;
    }

    public String getFth_depokodu() {
        return fth_depokodu;
    }

    public void setFth_depokodu(String fth_depokodu) {
        this.fth_depokodu = fth_depokodu;
    }

    public double getFth_maliyet() {
        return fth_maliyet;
    }

    public void setFth_maliyet(double fth_maliyet) {
        this.fth_maliyet = fth_maliyet;
    }

    public String getFth_barkod1() {
        return fth_barkod1;
    }

    public void setFth_barkod1(String fth_barkod1) {
        this.fth_barkod1 = fth_barkod1;
    }

    public String getFth_aciklamasi() {
        return fth_aciklamasi;
    }

    public void setFth_aciklamasi(String fth_aciklamasi) {
        this.fth_aciklamasi = fth_aciklamasi;
    }
}
