package com.example.petkommobilapp.PRINT;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;

import com.example.petkommobilapp.VIEW.FaturaView;
import com.example.petkommobilapp.VIEW.TahsilatTediyeView;
import com.example.petkommobilapp.VIEW.UrunCiroSp;

import java.io.ByteArrayOutputStream;
import java.util.List;

public class PrintContentUtil {

    private static PrintContentUtil mPrintContentUtil;
    private int width = 0;
    private int height = 0;

    private PrintContentUtil() {

    }

    public static PrintContentUtil getInstance() {
        if (mPrintContentUtil == null) {
            mPrintContentUtil = new PrintContentUtil();
        }

        return mPrintContentUtil;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }


    public byte[] getPrintImage2(Context context, Activity activity, TahsilatTediyeView faturaView) {
        width = 0;
        height = 0;
        PrintBitmapConvertUtil convertUtil = new PrintBitmapConvertUtil(context, activity);
        List<PrintItemPattern> itemPatterns = getPrintItemPattermList(context, faturaView);
        if (itemPatterns == null) {
            return null;
        }

        Bitmap bitmap = convertUtil.textToBitmap(itemPatterns);
        width = bitmap.getWidth();
        height = bitmap.getHeight();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, baos);

        return baos.toByteArray();
    }


    public byte[] getPrintImage2(Context context, Activity activity, List<UrunCiroSp>  faturaView) {
        width = 0;
        height = 0;
        PrintBitmapConvertUtil convertUtil = new PrintBitmapConvertUtil(context, activity);
        List<PrintItemPattern> itemPatterns = getPrintItemPattermList(context, faturaView);
        if (itemPatterns == null) {
            return null;
        }

        Bitmap bitmap = convertUtil.textToBitmap(itemPatterns);
        width = bitmap.getWidth();
        height = bitmap.getHeight();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, baos);

        return baos.toByteArray();
    }

    public byte[] getPrintImage2(Context context, Activity activity, FaturaView faturaView) {
        width = 0;
        height = 0;
        PrintBitmapConvertUtil convertUtil = new PrintBitmapConvertUtil(context, activity);
        List<PrintItemPattern> itemPatterns = getPrintItemPattermList(context, faturaView);
        if (itemPatterns == null) {
            return null;
        }

        Bitmap bitmap = convertUtil.textToBitmap(itemPatterns);
        width = bitmap.getWidth();
        height = bitmap.getHeight();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, baos);

        return baos.toByteArray();
    }

    public static byte[] bitmapToRGBA(Bitmap bitmap) {
        int[] pixels = new int[bitmap.getWidth() * bitmap.getHeight()];
        byte[] bytes = new byte[pixels.length * 4];
        bitmap.getPixels(pixels, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int i = 0;
        for (int pixel : pixels) {
            int a = (pixel >> 24) & 0xff;
            int r = (pixel >> 16) & 0xff;
            int g = (pixel >> 8) & 0xff;
            int b = pixel & 0xff;
            bytes[i++] = (byte) r;
            bytes[i++] = (byte) g;
            bytes[i++] = (byte) b;
            bytes[i++] = (byte) a;
        }
        return bytes;
    }

    private List<PrintItemPattern> getPrintItemPattermList(Context context, TahsilatTediyeView faturaView) {
        return VoucherPrintItemGenerator.getInstance().getPrintItemList(context, false, faturaView);
    }


    private List<PrintItemPattern> getPrintItemPattermList(Context context, List<UrunCiroSp>  faturaView) {
        return VoucherPrintItemGenerator.getInstance().getPrintItemList(context, false, faturaView);
    }

    private List<PrintItemPattern> getPrintItemPattermList(Context context, FaturaView faturaView) {
        return VoucherPrintItemGenerator.getInstance().getPrintItemList(context, false, faturaView);
    }
}
