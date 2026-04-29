package com.airbnb.lottie;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3690o0 {

    /* renamed from: a */
    public final int f7178a;

    /* renamed from: b */
    public final int f7179b;

    /* renamed from: c */
    public final String f7180c;

    /* renamed from: d */
    public final String f7181d;

    /* renamed from: e */
    public final String f7182e;

    /* renamed from: f */
    @Nullable
    public Bitmap f7183f;

    @Nullable
    /* renamed from: a */
    public Bitmap m9518a() {
        return this.f7183f;
    }

    /* renamed from: b */
    public String m9519b() {
        return this.f7182e;
    }

    /* renamed from: c */
    public String m9520c() {
        return this.f7181d;
    }

    /* renamed from: d */
    public int m9521d() {
        return this.f7179b;
    }

    /* renamed from: e */
    public String m9522e() {
        return this.f7180c;
    }

    /* renamed from: f */
    public int m9523f() {
        return this.f7178a;
    }

    /* renamed from: g */
    public boolean m9524g() {
        if (this.f7183f == null) {
            return this.f7181d.startsWith("data:") && this.f7181d.indexOf("base64,") > 0;
        }
        return true;
    }

    /* renamed from: h */
    public void m9525h(@Nullable Bitmap bitmap) {
        this.f7183f = bitmap;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public C3690o0(int i11, int i12, String str, String str2, String str3) {
        this.f7178a = i11;
        this.f7179b = i12;
        this.f7180c = str;
        this.f7181d = str2;
        this.f7182e = str3;
    }
}
