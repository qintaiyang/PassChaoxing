package com.google.gson.internal;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.internal.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26930h {
    /* renamed from: a */
    public static String m108222a(int i11) {
        if (i11 == 0) {
            return "EEEE, MMMM d, y";
        }
        if (i11 == 1) {
            return "MMMM d, y";
        }
        if (i11 == 2) {
            return "MMM d, y";
        }
        if (i11 == 3) {
            return "M/d/yy";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: " + i11);
    }

    /* renamed from: b */
    public static String m108223b(int i11) {
        if (i11 == 0) {
            return "EEEE, MMMM d, yyyy";
        }
        if (i11 == 1) {
            return "MMMM d, yyyy";
        }
        if (i11 == 2) {
            return "MMM d, yyyy";
        }
        if (i11 == 3) {
            return "M/d/yy";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: " + i11);
    }

    /* renamed from: c */
    public static String m108224c(int i11) {
        if (i11 == 0 || i11 == 1) {
            return "h:mm:ss a z";
        }
        if (i11 == 2) {
            return "h:mm:ss a";
        }
        if (i11 == 3) {
            return "h:mm a";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: " + i11);
    }

    /* renamed from: d */
    public static DateFormat m108225d(int i11) {
        return new SimpleDateFormat(m108222a(i11), Locale.US);
    }

    /* renamed from: e */
    public static DateFormat m108226e(int i11, int i12) {
        return new SimpleDateFormat(m108223b(i11) + " " + m108224c(i12), Locale.US);
    }
}
