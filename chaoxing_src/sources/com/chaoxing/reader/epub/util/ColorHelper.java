package com.chaoxing.reader.epub.util;

import com.chaoxing.reader.C23502R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ColorHelper {

    /* renamed from: a */
    public static final String f88171a = "colorIndex";

    /* renamed from: b */
    public static int[] f88172b = {C23502R.color.lib_reader_color_selector_light_red, C23502R.color.lib_reader_color_selector_green, C23502R.color.lib_reader_color_selector_light_blue, C23502R.color.lib_reader_color_selector_lib_purple};

    /* renamed from: c */
    public static int[] f88173c = {C23502R.color.lib_reader_color_selector_light_red_night, C23502R.color.lib_reader_color_selector_green_night, C23502R.color.lib_reader_color_selector_light_blue_night, C23502R.color.lib_reader_color_selector_lib_purple_night};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum COLOR {
        ZERO,
        ONE,
        TWO,
        THREE
    }

    /* renamed from: a */
    public static int m95627a(int style, int colorIndex) {
        return style == 3 ? f88173c[colorIndex] : f88172b[colorIndex];
    }
}
