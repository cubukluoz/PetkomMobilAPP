package com.example.petkommobilapp.PRINT;

import android.content.Context;

import com.example.petkommobilapp.VIEW.FaturaHareketView;
import com.example.petkommobilapp.VIEW.FaturaView;
import com.example.petkommobilapp.VIEW.TahsilatTediyeView;
import com.example.petkommobilapp.VIEW.UrunCiroSp;

import java.util.ArrayList;
import java.util.List;

public class VoucherPrintItemGenerator {
    private static VoucherPrintItemGenerator voucherPrintItemGenerator;

    public static VoucherPrintItemGenerator getInstance() {
        //DCL
        if (voucherPrintItemGenerator == null) {
            synchronized (VoucherPrintItemGenerator.class) {
                if (voucherPrintItemGenerator == null) {
                    voucherPrintItemGenerator = new VoucherPrintItemGenerator();
                }
            }

        }
        return voucherPrintItemGenerator;
    }

    /**
     * Get Template
     *
     * @return List<PrintItemPattern>
     */

    public List<PrintItemPattern> getPrintItemList(Context mContext, boolean isRePrint, TahsilatTediyeView faturaView) {
        List<PrintItemPattern> items = new ArrayList<PrintItemPattern>();

     /*   Bitmap bitmap = BitmapFactory.decodeResource(mContext.getResources(), R.drawable.barcode_scanner);
        items.add(new PrintItemPattern.Builder().image(bitmap).create());*/

        //items.add(new PrintItemPattern.Builder().textNextNewLine("----------------------------------------------").align(PrintItemConst.Align.CENTER).normalFont().create());

        items.add(new PrintItemPattern.Builder().textNextNewLine(faturaView.getTarih()).largeFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine(faturaView.getOdeme_tip()).largeFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("FAHRETTİN SAKA").largeFont().create());

        //items.add(new PrintItemPattern.Builder().textNextNewLine("----------------------------------------------").align(PrintItemConst.Align.CENTER).normalFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("0536 825 93 15").largeFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("KRAVATLI ÇAY").largeFont().create());
        //items.add(new PrintItemPattern.Builder().textNextNewLine("").create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("------------------------------------------------------------------------------").normalFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine(faturaView.getCari_unvan()).normalFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("------------------------------------------------------------------------------").normalFont().create());
        //items.add(new PrintItemPattern.Builder().textNextNewLine(faturaView.getFatura().getFat_cari_kod()).largeFont().create());
        //items.add(new PrintItemPattern.Builder().lines(2).create());
        items.add(new PrintItemPattern.Builder().lines(1).create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("Toplam Tutar: " + String.valueOf(faturaView.getTutar())).largeFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("Eski Bakiye: " + String.valueOf(faturaView.getEski_bakiye())).normalFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("Yeni Bakiye: " + String.valueOf(faturaView.getYeni_bakiye())).normalFont().create());
        items.add(new PrintItemPattern.Builder().lines(4).create());
        return items;
    }

    public List<PrintItemPattern> getPrintItemList(Context mContext, boolean isRePrint, List<UrunCiroSp> faturaView) {
        List<PrintItemPattern> items = new ArrayList<PrintItemPattern>();

        for (UrunCiroSp ff :
                faturaView) {

            items.add(new PrintItemPattern.Builder().textNextNewLine(ff.getFth_stokcinsi()).normalFont().create());
            items.add(new PrintItemPattern.Builder().textNextNewLine("Miktar:" + String.valueOf(ff.getMiktar()) + "          Tutar:" + String.valueOf(ff.getTutar()) + " ₺").normalFont().create());
            items.add(new PrintItemPattern.Builder().textNextNewLine("------------------------------------------------------------------------------").normalFont().create());
        }
        items.add(new PrintItemPattern.Builder().lines(4).create());
        return items;
    }

    public List<PrintItemPattern> getPrintItemList(Context mContext, boolean isRePrint, FaturaView faturaView) {
        List<PrintItemPattern> items = new ArrayList<PrintItemPattern>();

     /*   Bitmap bitmap = BitmapFactory.decodeResource(mContext.getResources(), R.drawable.barcode_scanner);
        items.add(new PrintItemPattern.Builder().image(bitmap).create());*/

        //items.add(new PrintItemPattern.Builder().textNextNewLine("----------------------------------------------").align(PrintItemConst.Align.CENTER).normalFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine(faturaView.getFatura().getFat_tarih_str()).largeFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("FAHRETTİN SAKA").largeFont().create());

        //items.add(new PrintItemPattern.Builder().textNextNewLine("----------------------------------------------").align(PrintItemConst.Align.CENTER).normalFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("0536 825 93 15").largeFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("KRAVATLI ÇAY").largeFont().create());
        //items.add(new PrintItemPattern.Builder().textNextNewLine("").create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("------------------------------------------------------------------------------").normalFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine(faturaView.getFatura().getFat_cari_unvan1()).normalFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("------------------------------------------------------------------------------").normalFont().create());
        //items.add(new PrintItemPattern.Builder().textNextNewLine(faturaView.getFatura().getFat_cari_kod()).largeFont().create());
        //items.add(new PrintItemPattern.Builder().lines(2).create());
        for (FaturaHareketView ff :
                faturaView.getFaturaHareket()) {
            if (ff.getFth_stokcinsi().length() <= 15) {
                int stoklen = ff.getFth_stokcinsi().length();
                int len = 15 - ff.getFth_stokcinsi().length();
                String value = "";
                for (int l = 0; l < len; l++) {
                    value += " ";
                }

                ff.setFth_stokcinsi(ff.getFth_stokcinsi().trim() + "" + value);
            }

            //String value = ff.getFth_stokcinsi().substring(8);

            //items.add(new PrintItemPattern.Builder().textNextNewLine(ff.getFth_stokcinsi()).normalFont().create());
            items.add(new PrintItemPattern.Builder().textNextNewLine(ff.getFth_stokcinsi()).normalFont().create());
            items.add(new PrintItemPattern.Builder().textNextNewLine(String.valueOf(ff.getFth_miktar()) + "  *  " + String.valueOf(ff.getFth_tutari()) + " ₺").normalFont().create());
            //items.add(new PrintItemPattern.Builder().textNextNewLine(String.valueOf(ff.getFth_tutari())).largeFont().create());
            //items.add(new PrintItemPattern.Builder().textNextNewLine("------------------------------------------------------------------------------").align(PrintItemConst.Align.CENTER).normalFont().create());
            //items.add(new PrintItemPattern.Builder().lines(4).create());
        }
        items.add(new PrintItemPattern.Builder().textNextNewLine("------------------------------------------------------------------------------").normalFont().create());
        items.add(new PrintItemPattern.Builder().lines(1).create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("Genel Toplam: " + String.valueOf(faturaView.getFatura().getFat_genel_toplam())).largeFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("Eski Bakiye: " + String.valueOf(faturaView.getEski_bakiye())).normalFont().create());
        items.add(new PrintItemPattern.Builder().textNextNewLine("Yeni Bakiye: " + String.valueOf(faturaView.getYeni_bakiye())).normalFont().create());
        items.add(new PrintItemPattern.Builder().lines(4).create());
        return items;
    }

}
