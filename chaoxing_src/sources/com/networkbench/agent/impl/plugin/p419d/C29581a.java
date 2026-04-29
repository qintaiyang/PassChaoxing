package com.networkbench.agent.impl.plugin.p419d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29581a {
    /* renamed from: a */
    public double m118968a(double[] dArr) {
        double d11 = 0.0d;
        for (double d12 : dArr) {
            d11 += d12;
        }
        return d11;
    }

    /* renamed from: c */
    public double m118970c(double[] dArr) {
        double dPow = 0.0d;
        for (double d11 : dArr) {
            dPow += Math.pow(d11 - m118969b(dArr), 2.0d);
        }
        return dPow / dArr.length;
    }

    /* renamed from: e */
    public double m118972e(double[] dArr) {
        double dPow = 0.0d;
        for (double d11 : dArr) {
            dPow += Math.pow(d11 - m118969b(dArr), 2.0d);
        }
        return dPow / (dArr.length - 1);
    }

    /* renamed from: b */
    public double m118969b(double[] dArr) {
        return m118968a(dArr) / dArr.length;
    }

    /* renamed from: d */
    public double m118971d(double[] dArr) {
        return Math.sqrt(m118970c(dArr));
    }

    /* renamed from: f */
    public double m118973f(double[] dArr) {
        return Math.sqrt(m118972e(dArr));
    }
}
