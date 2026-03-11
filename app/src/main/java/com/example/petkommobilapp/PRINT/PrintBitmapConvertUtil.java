package com.example.petkommobilapp.PRINT;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.widget.Toast;

import java.util.List;

public class PrintBitmapConvertUtil {

    private Context mContext;
    private Activity activity;
    private final int PAPERWIDTH_NORMAL = 384;
    private final int PAPERWIDTH_LARGE = 576;
    private int paperWidth = PAPERWIDTH_NORMAL;
    private int height = 0;
    private final int X_OFFSET = 5;
    private int x = 0 + X_OFFSET;
    private int y = 0;
    private Paint textPaint;
    private int currentHeigh = 0;

    public PrintBitmapConvertUtil(Context context, Activity _activity) {
        mContext = context;
        activity = _activity;
        if (Build.MODEL.equals("X5") || Build.MODEL.equals("STAR A-6300")) {
            paperWidth = PAPERWIDTH_LARGE;
        }
    }

    public Bitmap textToBitmap(List<PrintItemPattern> items) {
        getBitmapHeight(items);
        Bitmap bitmap = Bitmap.createBitmap(paperWidth, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(Color.WHITE);

        for (int i = 0; i < items.size(); i++) {
            PrintItemPattern item = items.get(i);
            if (item.getImage() != null) {
                drawImage(item, canvas);
            } else {
                drawText(item, canvas);
            }
        }

        canvas.save();
        canvas.restore();

        return bitmap;
    }

    private void drawText(PrintItemPattern item, Canvas canvas) {
        Paint paint = new Paint();
        String text = "";

        switch (item.getAlign()) {
            case PrintItemConst.Align.CENTER:
                x = paperWidth / 2;
                paint.setTextAlign(Paint.Align.CENTER);
                break;
            case PrintItemConst.Align.RIGHT:
                x = paperWidth;
                paint.setTextAlign(Paint.Align.RIGHT);
                break;
            default:
                x = 0;
                paint.setTextAlign(Paint.Align.LEFT);
                break;
        }

        switch (item.getFont()) {
            case PrintItemConst.Font.SMALL:
                paint.setTextSize(PrintItemConst.ZmFont.PRN_ZM_FONT_8_16);
                currentHeigh = PrintItemConst.ZmFont.PRN_ZM_FONT_8_16 + (PrintItemConst.ZmFont.PRN_ZM_FONT_PADDING / 2);
                if (item.getLines() != 0) {
                    y += (PrintItemConst.ZmFont.PRN_ZM_FONT_8_16 + PrintItemConst.ZmFont.PRN_ZM_FONT_PADDING) * item.getLines();
                }
                break;
            case PrintItemConst.Font.LARGE:
                paint.setTextSize(PrintItemConst.ZmFont.PRN_ZM_FONT_16_32A);
                currentHeigh = PrintItemConst.ZmFont.PRN_ZM_FONT_16_32A + (PrintItemConst.ZmFont.PRN_ZM_FONT_PADDING / 2);
                if (item.getLines() != 0) {
                    y += (PrintItemConst.ZmFont.PRN_ZM_FONT_16_32A + PrintItemConst.ZmFont.PRN_ZM_FONT_PADDING) * item.getLines();
                }
                break;
            default:
                paint.setTextSize(PrintItemConst.ZmFont.PRN_ZM_FONT_12_24A);
                currentHeigh = PrintItemConst.ZmFont.PRN_ZM_FONT_12_24A + (PrintItemConst.ZmFont.PRN_ZM_FONT_PADDING / 2);
                if (item.getLines() != 0) {
                    y += (PrintItemConst.ZmFont.PRN_ZM_FONT_12_24A + PrintItemConst.ZmFont.PRN_ZM_FONT_PADDING) * item.getLines();
                }
                break;
        }

        text += item.getText();
        textPaint = paint;
        if (!TextUtils.isEmpty(text)) {
            if (!item.isBreakText()) {
                if (text.contains("\n")) {
                    y += currentHeigh;
                }
                canvas.drawText(text, x, y, paint);
                if (text.contains("\n")) {
                    y += (PrintItemConst.ZmFont.PRN_ZM_FONT_PADDING / 2);
                }
            } else {
                lineFeed(canvas, text);
            }
            canvas.save();
        }

    }

    private void lineFeed(Canvas canvas, String str) {
        int lineWidth = paperWidth - 2 * X_OFFSET;
        y += currentHeigh;
        int subIndex = textPaint.breakText(str, 0, str.length(), true, lineWidth, null);
        String mytext = str.substring(0, subIndex);
        canvas.drawText(mytext, x, y, textPaint);
        y += (PrintItemConst.ZmFont.PRN_ZM_FONT_PADDING / 2);

        String ss = str.substring(subIndex);
        if (ss.length() > 0) {
            lineFeed(canvas, ss);
        }
    }

    private void drawImage(PrintItemPattern item, Canvas canvas) {
        Bitmap image = item.getImage();
        Bitmap scaleImage = scaleBitmap(image);
        int left = (paperWidth - scaleImage.getWidth()) / 2;
        canvas.drawBitmap(scaleImage, left, y, new Paint());
        canvas.save();
        y += scaleImage.getHeight();
    }

    private Bitmap scaleBitmap(Bitmap origin) {
        if (origin == null) {
            return null;
        }

        try {
            DisplayMetrics outMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getMetrics(outMetrics);
            int widthPixels = outMetrics.widthPixels;
            int width = origin.getWidth();
            int height = origin.getHeight();

            float ratio = (float) paperWidth / (float) widthPixels;

            Matrix matrix = new Matrix();
            matrix.postScale(ratio, ratio);
            Bitmap newBM = Bitmap.createBitmap(origin, 0, 0, width, height, matrix, false);
            origin.recycle();
            return newBM;
        } catch (Exception ex) {
            Toast.makeText(mContext, ex.getMessage(), Toast.LENGTH_SHORT).show();
        }
        return null;
    }

    private void getBitmapHeight(List<PrintItemPattern> items) {
        for (int i = 0; i < items.size(); i++) {
            if (!TextUtils.isEmpty(items.get(i).getText()) && items.get(i).getText().contains("\n")) {
                height += items.get(i).getHeight();
            } else if (TextUtils.isEmpty(items.get(i).getText())) {
                height += items.get(i).getHeight();
            }
        }
    }
}
