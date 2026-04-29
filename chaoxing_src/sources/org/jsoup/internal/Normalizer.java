package org.jsoup.internal;

import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Normalizer {
    public static String normalize(String str) {
        return lowerCase(str).trim();
    }

    public static String lowerCase(String str) {
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    public static String normalize(String str, boolean z11) {
        return z11 ? lowerCase(str) : normalize(str);
    }
}
