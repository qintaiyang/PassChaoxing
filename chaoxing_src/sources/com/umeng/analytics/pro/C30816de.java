package com.umeng.analytics.pro;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.de */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30816de {

    /* renamed from: a */
    public final String f118261a;

    /* renamed from: b */
    public final byte f118262b;

    /* renamed from: c */
    public final int f118263c;

    public C30816de() {
        this("", (byte) 0, 0);
    }

    public C30816de(String str, byte b11, int i11) {
        this.f118261a = str;
        this.f118262b = b11;
        this.f118263c = i11;
    }

    /* renamed from: a */
    public boolean m125591a(C30816de c30816de) {
        return this.f118261a.equals(c30816de.f118261a) && this.f118262b == c30816de.f118262b && this.f118263c == c30816de.f118263c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C30816de) {
            return m125591a((C30816de) obj);
        }
        return false;
    }

    public String toString() {
        return "<TMessage name:'" + this.f118261a + "' type: " + ((int) this.f118262b) + " seqid:" + this.f118263c + ">";
    }
}
