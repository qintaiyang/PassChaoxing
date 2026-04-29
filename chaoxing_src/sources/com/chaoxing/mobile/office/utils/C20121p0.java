package com.chaoxing.mobile.office.utils;

import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20121p0 {

    /* renamed from: a */
    public static double f73883a = 3.141592653589793d;

    /* renamed from: b */
    public static double f73884b = 52.35987755982988d;

    /* renamed from: c */
    public static double f73885c = 6378245.0d;

    /* renamed from: d */
    public static double f73886d = 0.006693421622965943d;

    /* renamed from: c */
    public static double[] m79393c(double lat, double lon) {
        double dSqrt = Math.sqrt((lon * lon) + (lat * lat)) + (Math.sin(f73884b * lat) * 2.0E-5d);
        double dAtan2 = Math.atan2(lat, lon) + (Math.cos(lon * f73884b) * 3.0E-6d);
        return new double[]{(dSqrt * Math.sin(dAtan2)) + 0.006d, (Math.cos(dAtan2) * dSqrt) + 0.0065d};
    }

    /* renamed from: j */
    public static double m79400j(double x11, double y11) {
        double d11 = x11 * 2.0d;
        return (-100.0d) + d11 + (y11 * 3.0d) + (y11 * 0.2d * y11) + (0.1d * x11 * y11) + (Math.sqrt(Math.abs(x11)) * 0.2d) + ((((Math.sin((x11 * 6.0d) * f73883a) * 20.0d) + (Math.sin(d11 * f73883a) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(f73883a * y11) * 20.0d) + (Math.sin((y11 / 3.0d) * f73883a) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((y11 / 12.0d) * f73883a) * 160.0d) + (Math.sin((y11 * f73883a) / 30.0d) * 320.0d)) * 2.0d) / 3.0d);
    }

    /* renamed from: a */
    public static double[] m79391a(double lat, double lon) {
        C6335d.m22919d().mo22935D("bd09_To_Gcj02...");
        double d11 = lon - 0.0065d;
        double d12 = lat - 0.006d;
        double dSqrt = Math.sqrt((d11 * d11) + (d12 * d12)) - (Math.sin(f73884b * d12) * 2.0E-5d);
        double dAtan2 = Math.atan2(d12, d11) - (Math.cos(d11 * f73884b) * 3.0E-6d);
        return new double[]{dSqrt * Math.sin(dAtan2), Math.cos(dAtan2) * dSqrt};
    }

    /* renamed from: b */
    public static double[] m79392b(double lat, double lon) {
        double[] dArrM79391a = m79391a(lat, lon);
        double[] dArrM79394d = m79394d(dArrM79391a[0], dArrM79391a[1]);
        dArrM79394d[0] = m79398h(dArrM79394d[0]);
        dArrM79394d[1] = m79398h(dArrM79394d[1]);
        return dArrM79394d;
    }

    /* renamed from: d */
    public static double[] m79394d(double lat, double lon) {
        double[] dArrM79399i = m79399i(lat, lon);
        return new double[]{(lat * 2.0d) - dArrM79399i[0], (lon * 2.0d) - dArrM79399i[1]};
    }

    /* renamed from: e */
    public static double[] m79395e(double lat, double lon) {
        if (m79397g(lat, lon)) {
            return new double[]{lat, lon};
        }
        double d11 = lon - 105.0d;
        double d12 = lat - 35.0d;
        double dM79400j = m79400j(d11, d12);
        double dM79401k = m79401k(d11, d12);
        double d13 = (lat / 180.0d) * f73883a;
        double dSin = Math.sin(d13);
        double d14 = 1.0d - ((f73886d * dSin) * dSin);
        double dSqrt = Math.sqrt(d14);
        double d15 = f73885c;
        return new double[]{lat + ((dM79400j * 180.0d) / ((((1.0d - f73886d) * d15) / (d14 * dSqrt)) * f73883a)), lon + ((dM79401k * 180.0d) / (((d15 / dSqrt) * Math.cos(d13)) * f73883a))};
    }

    /* renamed from: f */
    public static double[] m79396f(double lat, double lon) {
        double[] dArrM79395e = m79395e(lat, lon);
        return m79393c(dArrM79395e[0], dArrM79395e[1]);
    }

    /* renamed from: h */
    public static double m79398h(double num) {
        return Double.valueOf(String.format("%.6f", Double.valueOf(num))).doubleValue();
    }

    /* renamed from: i */
    public static double[] m79399i(double lat, double lon) {
        if (m79397g(lat, lon)) {
            return new double[]{lat, lon};
        }
        double d11 = lon - 105.0d;
        double d12 = lat - 35.0d;
        double dM79400j = m79400j(d11, d12);
        double dM79401k = m79401k(d11, d12);
        double d13 = (lat / 180.0d) * f73883a;
        double dSin = Math.sin(d13);
        double d14 = 1.0d - ((f73886d * dSin) * dSin);
        double dSqrt = Math.sqrt(d14);
        double d15 = f73885c;
        return new double[]{lat + ((dM79400j * 180.0d) / ((((1.0d - f73886d) * d15) / (d14 * dSqrt)) * f73883a)), lon + ((dM79401k * 180.0d) / (((d15 / dSqrt) * Math.cos(d13)) * f73883a))};
    }

    /* renamed from: g */
    public static boolean m79397g(double lat, double lon) {
        if (lon < 72.004d || lon > 137.8347d || lat < 0.8293d || lat > 55.8271d) {
            return true;
        }
        return false;
    }

    /* renamed from: k */
    public static double m79401k(double x11, double y11) {
        double d11 = x11 * 0.1d;
        return x11 + 300.0d + (y11 * 2.0d) + (d11 * x11) + (d11 * y11) + (Math.sqrt(Math.abs(x11)) * 0.1d) + ((((Math.sin((6.0d * x11) * f73883a) * 20.0d) + (Math.sin((x11 * 2.0d) * f73883a) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(f73883a * x11) * 20.0d) + (Math.sin((x11 / 3.0d) * f73883a) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((x11 / 12.0d) * f73883a) * 150.0d) + (Math.sin((x11 / 30.0d) * f73883a) * 300.0d)) * 2.0d) / 3.0d);
    }
}
