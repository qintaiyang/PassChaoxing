package com.umeng.analytics.pro;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.cu */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30805cu implements Serializable {

    /* renamed from: a */
    private final boolean f118190a;

    /* renamed from: b */
    public final byte f118191b;

    /* renamed from: c */
    private final String f118192c;

    /* renamed from: d */
    private final boolean f118193d;

    public C30805cu(byte b11, boolean z11) {
        this.f118191b = b11;
        this.f118190a = false;
        this.f118192c = null;
        this.f118193d = z11;
    }

    /* renamed from: a */
    public boolean m125511a() {
        return this.f118190a;
    }

    /* renamed from: b */
    public String m125512b() {
        return this.f118192c;
    }

    /* renamed from: c */
    public boolean m125513c() {
        return this.f118191b == 12;
    }

    /* renamed from: d */
    public boolean m125514d() {
        byte b11 = this.f118191b;
        return b11 == 15 || b11 == 13 || b11 == 14;
    }

    /* renamed from: e */
    public boolean m125515e() {
        return this.f118193d;
    }

    public C30805cu(byte b11) {
        this(b11, false);
    }

    public C30805cu(byte b11, String str) {
        this.f118191b = b11;
        this.f118190a = true;
        this.f118192c = str;
        this.f118193d = false;
    }
}
