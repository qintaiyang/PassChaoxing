package com.alibaba.sdk.android.crashdefend.p089a;

import com.alibaba.sdk.android.crashdefend.CrashDefendCallback;
import com.alibaba.sdk.android.crashdefend.p091c.C4306b;

/* renamed from: com.alibaba.sdk.android.crashdefend.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4303b implements Cloneable {

    /* renamed from: a */
    public String f9014a;

    /* renamed from: b */
    public String f9015b;

    /* renamed from: c */
    public int f9016c;

    /* renamed from: d */
    public int f9017d;

    /* renamed from: e */
    public int f9018e;

    /* renamed from: f */
    public long f9019f;

    /* renamed from: g */
    public long f9020g;

    /* renamed from: h */
    public int f9021h = 0;

    /* renamed from: i */
    public long f9022i = 0;

    /* renamed from: j */
    public volatile boolean f9023j = false;

    /* renamed from: k */
    public CrashDefendCallback f9024k = null;

    public Object clone() {
        try {
            return (C4303b) super.clone();
        } catch (CloneNotSupportedException e11) {
            C4306b.m11319a("CrashSDK", "clone fail: ", e11);
            return null;
        }
    }
}
