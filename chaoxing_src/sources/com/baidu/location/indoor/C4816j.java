package com.baidu.location.indoor;

/* renamed from: com.baidu.location.indoor.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4816j {

    /* renamed from: a */
    private static double f12200a = 6378137.0d;

    /* renamed from: a */
    public static double m14118a(double d11, double d12, double d13, double d14) {
        double d15 = d14 - d12;
        double d16 = d13 - d11;
        double radians = Math.toRadians(d11);
        Math.toRadians(d12);
        double radians2 = Math.toRadians(d13);
        Math.toRadians(d14);
        double radians3 = Math.toRadians(d15);
        double radians4 = Math.toRadians(d16) / 2.0d;
        double d17 = radians3 / 2.0d;
        double dSin = (Math.sin(radians4) * Math.sin(radians4)) + (Math.cos(radians) * Math.cos(radians2) * Math.sin(d17) * Math.sin(d17));
        return Math.atan2(Math.sqrt(dSin), Math.sqrt(1.0d - dSin)) * 2.0d * f12200a;
    }
}
