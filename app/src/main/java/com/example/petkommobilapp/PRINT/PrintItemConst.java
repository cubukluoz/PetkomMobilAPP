package com.example.petkommobilapp.PRINT;

public class PrintItemConst {

    /**
     * printing font
     */
    public static class Font {
        public final static String SMALL = "small";
        public final static String NORMAL = "normal";
        public final static String LARGE = "large";

    }

    /**
     * printing align
     *
     */
    public static class Align {
        public final static String LEFT = "left";
        public final static String CENTER = "center";
        public final static String RIGHT = "right";
    }


    /**
     * english and digital font。when {@link Font}is unsatisfactory, use it
     * <p>fomat： height_width</p>
     *
     */
    public static class ZmFont {
        public final static int PRN_ZM_FONT_8_16 = 16;
        /**
         * Gulimche  12x24
         */
        public final static int PRN_ZM_FONT_12_24A = 22;
        /**
         * MSGothic bold 16x32
         */
        public final static int PRN_ZM_FONT_16_32A = 32;

        public final static int PRN_ZM_FONT_PADDING = 4;
    }
}
