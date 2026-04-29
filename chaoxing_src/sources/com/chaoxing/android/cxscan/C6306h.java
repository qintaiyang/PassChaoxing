package com.chaoxing.android.cxscan;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxscan.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6306h {

    /* renamed from: a */
    public final Code[] f19416a;

    /* renamed from: b */
    public final double f19417b;

    /* renamed from: c */
    @Nullable
    public final Throwable f19418c;

    public C6306h(Code[] codeArr, @Nullable Throwable th2) {
        this.f19416a = codeArr;
        this.f19418c = th2;
        this.f19417b = -1.0d;
    }

    /* renamed from: a */
    public static C6306h m22822a(@Nullable Throwable th2) {
        return new C6306h(null, th2);
    }

    /* renamed from: c */
    public static C6306h m22823c(@NonNull Code[] codeArr) {
        return new C6306h(codeArr, null);
    }

    /* renamed from: d */
    public static C6306h m22824d(double d11) {
        return new C6306h(d11);
    }

    /* renamed from: b */
    public boolean m22825b() {
        Code[] codeArr = this.f19416a;
        return codeArr != null && codeArr.length > 0;
    }

    public C6306h(double d11) {
        this.f19417b = d11;
        this.f19416a = null;
        this.f19418c = null;
    }
}
