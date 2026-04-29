package com.vivo.push.model;

import android.text.TextUtils;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.model.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31717b {

    /* renamed from: a */
    private String f121503a;

    /* renamed from: d */
    private String f121506d;

    /* renamed from: b */
    private long f121504b = -1;

    /* renamed from: c */
    private int f121505c = -1;

    /* renamed from: e */
    private boolean f121507e = false;

    /* renamed from: f */
    private boolean f121508f = false;

    /* renamed from: a */
    public final String m127901a() {
        return this.f121503a;
    }

    /* renamed from: b */
    public final long m127906b() {
        return this.f121504b;
    }

    /* renamed from: a */
    public final void m127903a(long j11) {
        this.f121504b = j11;
    }

    /* renamed from: b */
    public final void m127907b(boolean z11) {
        this.f121508f = z11;
    }

    /* renamed from: c */
    public final boolean m127908c() {
        return this.f121507e;
    }

    /* renamed from: d */
    public final boolean m127909d() {
        return this.f121508f;
    }

    public final String toString() {
        return "PushPackageInfo{mPackageName=" + this.f121503a + ", mPushVersion=" + this.f121504b + ", mPackageVersion=" + this.f121505c + ", mInBlackList=" + this.f121507e + ", mPushEnable=" + this.f121508f + C37850f.f139769d;
    }

    public C31717b(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f121503a = str;
            return;
        }
        throw new IllegalAccessError("PushPackageInfo need a non-null pkgName.");
    }

    /* renamed from: a */
    public final void m127905a(boolean z11) {
        this.f121507e = z11;
    }

    /* renamed from: a */
    public final void m127902a(int i11) {
        this.f121505c = i11;
    }

    /* renamed from: a */
    public final void m127904a(String str) {
        this.f121506d = str;
    }
}
