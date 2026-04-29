package com.alibaba.sdk.android.crashdefend.p056a;

import com.alibaba.sdk.android.crashdefend.CrashDefendCallback;
import com.alibaba.sdk.android.crashdefend.p058c.C3780b;

/* renamed from: com.alibaba.sdk.android.crashdefend.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3777b implements Cloneable {

    /* renamed from: a */
    public String f7287a;

    /* renamed from: b */
    public String f7288b;

    /* renamed from: c */
    public int f7289c;

    /* renamed from: d */
    public int f7290d;

    /* renamed from: e */
    public int f7291e;

    /* renamed from: f */
    public long f7292f;

    /* renamed from: g */
    public long f7293g;

    /* renamed from: h */
    public int f7294h = 0;

    /* renamed from: i */
    public long f7295i = 0;

    /* renamed from: j */
    public volatile boolean f7296j = false;

    /* renamed from: k */
    public CrashDefendCallback f7297k = null;

    public Object clone() {
        try {
            return (C3777b) super.clone();
        } catch (CloneNotSupportedException e10) {
            C3780b.m8037a("CrashSDK", "clone fail: ", e10);
            return null;
        }
    }
}
