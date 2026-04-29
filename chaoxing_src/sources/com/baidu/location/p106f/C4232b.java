package com.baidu.location.p106f;

/* renamed from: com.baidu.location.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4232b {
    /* renamed from: a */
    public static String m10311a(int i9) {
        if (C4242f.m10413a().m10460m()) {
            return "WIFI";
        }
        switch (i9) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3G";
            case 13:
                return "4G";
            default:
                return "unknown";
        }
    }
}
