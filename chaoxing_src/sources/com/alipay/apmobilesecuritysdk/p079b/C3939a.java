package com.alipay.apmobilesecuritysdk.p079b;

import p319q2.C6671a;
import p370v2.C7421d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3939a {

    /* renamed from: b */
    public static C3939a f7871b = new C3939a();

    /* renamed from: a */
    public int f7872a = 0;

    /* renamed from: a */
    public static C3939a m8595a() {
        return f7871b;
    }

    /* renamed from: a */
    public final void m8596a(int i9) {
        this.f7872a = i9;
    }

    /* renamed from: b */
    public final int m8597b() {
        return this.f7872a;
    }

    /* renamed from: c */
    public final String m8598c() {
        String strM24859a = C7421d.m24859a();
        if (C6671a.m22036g(strM24859a)) {
            return strM24859a;
        }
        int i9 = this.f7872a;
        if (i9 != 1) {
            if (i9 != 3) {
                if (i9 != 4) {
                    return "https://mobilegw.alipay.com/mgw.htm";
                }
                return "http://mobilegw.aaa.alipay.net/mgw.htm";
            }
            return "http://mobilegw-1-64.test.alipay.net/mgw.htm";
        }
        return "http://mobilegw.stable.alipay.net/mgw.htm";
    }
}
