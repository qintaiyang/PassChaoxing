package com.airbnb.lottie;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3165o0 {

    /* renamed from: a */
    public final int f5451a;

    /* renamed from: b */
    public final int f5452b;

    /* renamed from: c */
    public final String f5453c;

    /* renamed from: d */
    public final String f5454d;

    /* renamed from: e */
    public final String f5455e;

    /* renamed from: f */
    @Nullable
    public Bitmap f5456f;

    @Nullable
    /* renamed from: a */
    public Bitmap m6230a() {
        return this.f5456f;
    }

    /* renamed from: b */
    public String m6231b() {
        return this.f5455e;
    }

    /* renamed from: c */
    public String m6232c() {
        return this.f5454d;
    }

    /* renamed from: d */
    public int m6233d() {
        return this.f5452b;
    }

    /* renamed from: e */
    public String m6234e() {
        return this.f5453c;
    }

    /* renamed from: f */
    public int m6235f() {
        return this.f5451a;
    }

    /* renamed from: g */
    public boolean m6236g() {
        if (this.f5456f == null) {
            return this.f5454d.startsWith("data:") && this.f5454d.indexOf("base64,") > 0;
        }
        return true;
    }

    /* renamed from: h */
    public void m6237h(@Nullable Bitmap bitmap) {
        this.f5456f = bitmap;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public C3165o0(int i9, int i10, String str, String str2, String str3) {
        this.f5451a = i9;
        this.f5452b = i10;
        this.f5453c = str;
        this.f5454d = str2;
        this.f5455e = str3;
    }
}
