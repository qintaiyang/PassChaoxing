package com.umeng.analytics.pro;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.db */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30813db {

    /* renamed from: a */
    public final String f118253a;

    /* renamed from: b */
    public final byte f118254b;

    /* renamed from: c */
    public final short f118255c;

    public C30813db() {
        this("", (byte) 0, (short) 0);
    }

    public C30813db(String str, byte b11, short s11) {
        this.f118253a = str;
        this.f118254b = b11;
        this.f118255c = s11;
    }

    /* renamed from: a */
    public boolean m125590a(C30813db c30813db) {
        return this.f118254b == c30813db.f118254b && this.f118255c == c30813db.f118255c;
    }

    public String toString() {
        return "<TField name:'" + this.f118253a + "' type:" + ((int) this.f118254b) + " field-id:" + ((int) this.f118255c) + ">";
    }
}
