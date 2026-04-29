package com.chaoxing.reader.util;

import android.os.Build;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23899x {
    /* renamed from: a */
    public static String m97271a() {
        return Build.BRAND;
    }

    /* renamed from: d */
    public static String m97274d() {
        return Build.MODEL;
    }

    /* renamed from: e */
    public static String m97275e() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: b */
    public static String m97272b() {
        return Locale.getDefault().getLanguage();
    }

    /* renamed from: c */
    public static Locale[] m97273c() {
        return Locale.getAvailableLocales();
    }
}
