package com.example.petkommobilapp.PRINT;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class PrintItemPattern {
    /**
     * text value
     */
    private String text = "";
    /**
     * text font
     */
    private String font;
    /**
     * skip lines
     */
    private int lines;
    private String align;
    private Bitmap image = null;
    //to record the pixel height of current item;
    private int height;
    private boolean isBreakText = false;

    private PrintItemPattern(Builder builder) {
        this.text = builder.text;
        this.font = builder.font;
        this.lines = builder.lines;
        this.align = builder.align;
        this.image = builder.image;
        this.height = builder.height;
        this.isBreakText = builder.isBreakText;
    }

    /**
     * get left text
     *
     * @return left text
     */
    public String getText() {
        return text;
    }

    public String getAlign() {
        return align;
    }

    public int getLines() {
        return lines;
    }

    public boolean isBreakText() {
        return isBreakText;
    }

    /**
     * get font
     *
     * @return font
     */
    public String getFont() {
        return font;
    }

    public Bitmap getImage() {
        return image;
    }

    public int getHeight() {
        return height;
    }

    /**
     * multi-text print item builder
     *
     */
    public static class Builder {
        private String text = "";
        private String font = PrintItemConst.Font.NORMAL;
        private int lines;
        private String align = PrintItemConst.Align.LEFT;
        private Bitmap image = null;
        private boolean isBreakText = false;
        private int height = 0;

        /**
         * builder constructor
         */
        public Builder() {
        }


        public Builder image(Bitmap image) {
            this.image = image;
            height = image.getHeight();
            return this;
        }

        public Builder image(String imagePath) {
            if (TextUtils.isEmpty(imagePath)) {
                return null;
            }
            try {
                FileInputStream fis = new FileInputStream(imagePath);
                this.image = BitmapFactory.decodeStream(fis);
                height = image.getHeight();
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            return this;
        }

        public Builder setBreakText(boolean isBreakText) {
            this.isBreakText = isBreakText;
            return this;
        }

        public Builder align(String align) {
            this.align = align;
            return this;
        }

        /**
         * set small font
         *
         * @return this
         */
        public Builder smallFont() {
            this.font = PrintItemConst.Font.SMALL;
            return this;
        }

        /**
         * set normal font
         *
         * @return this
         */
        public Builder normalFont() {
            this.font = PrintItemConst.Font.NORMAL;
            return this;
        }

        /**
         * set large font
         *
         * @return this
         */
        public Builder largeFont() {
            this.font = PrintItemConst.Font.LARGE;
            return this;
        }

        public Builder lines(int lines) {
            this.lines = lines;
            return this;
        }


        /**
         * left text
         */
        public Builder textNextNewLine(String srcText) {
            this.text = srcText + "\n";
            return this;
        }

        /**
         * left text
         */
        public Builder text(String srcText) {
            this.text = srcText;
            return this;
        }

        /**
         * create multi-text print item
         *
         * @return {@link PrintItemPattern}
         */
        public PrintItemPattern create() {
            if (image != null) {
                height = image.getHeight();
            } else if (!TextUtils.isEmpty(text)) {
                int breakLine = 1;
                if (isBreakText) {
                    breakLine = text.length() % 31 == 0 ? text.length() / 31 : text.length() / 31 + 1;
                }
                switch (font) {
                    case PrintItemConst.Font.SMALL:
                        height = (PrintItemConst.ZmFont.PRN_ZM_FONT_8_16 + PrintItemConst.ZmFont.PRN_ZM_FONT_PADDING) * breakLine;
                        break;
                    case PrintItemConst.Font.LARGE:
                        height = (PrintItemConst.ZmFont.PRN_ZM_FONT_16_32A + PrintItemConst.ZmFont.PRN_ZM_FONT_PADDING) * breakLine;
                        break;
                    default:
                        height = (PrintItemConst.ZmFont.PRN_ZM_FONT_12_24A + PrintItemConst.ZmFont.PRN_ZM_FONT_PADDING) * breakLine;
                        break;
                }
            } else if (lines > 0) {
                height = (PrintItemConst.ZmFont.PRN_ZM_FONT_12_24A + PrintItemConst.ZmFont.PRN_ZM_FONT_PADDING) * lines;
            }
            return new PrintItemPattern(this);
        }

    }
}
