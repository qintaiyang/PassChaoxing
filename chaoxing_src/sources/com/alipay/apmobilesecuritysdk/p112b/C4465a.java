package com.alipay.apmobilesecuritysdk.p112b;

import p1006v2.C40616d;
import p871q2.C39171a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alipay.apmobilesecuritysdk.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4465a {

    /* renamed from: b */
    public static C4465a f9598b = new C4465a();

    /* renamed from: a */
    public int f9599a = 0;

    /* renamed from: a */
    public static C4465a m11877a() {
        return f9598b;
    }

    /* renamed from: a */
    public final void m11878a(int i11) {
        this.f9599a = i11;
    }

    /* renamed from: b */
    public final int m11879b() {
        return this.f9599a;
    }

    /* renamed from: c */
    public final String m11880c() {
        String strM165255a = C40616d.m165255a();
        if (C39171a.m159574g(strM165255a)) {
            return strM165255a;
        }
        int i11 = this.f9599a;
        if (i11 != 1) {
            if (i11 != 3) {
                if (i11 != 4) {
                    return "https://mobilegw.alipay.com/mgw.htm";
                }
                return "http://mobilegw.aaa.alipay.net/mgw.htm";
            }
            return "http://mobilegw-1-64.test.alipay.net/mgw.htm";
        }
        return "http://mobilegw.stable.alipay.net/mgw.htm";
    }
}
