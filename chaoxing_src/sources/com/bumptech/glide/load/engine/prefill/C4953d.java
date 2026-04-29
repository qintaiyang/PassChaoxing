package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import p028c4.C2669l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.prefill.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4953d {

    /* renamed from: e */
    @VisibleForTesting
    public static final Bitmap.Config f14364e = Bitmap.Config.RGB_565;

    /* renamed from: a */
    public final int f14365a;

    /* renamed from: b */
    public final int f14366b;

    /* renamed from: c */
    public final Bitmap.Config f14367c;

    /* renamed from: d */
    public final int f14368d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.prefill.d$a */
    public static class a {

        /* renamed from: a */
        public final int f14369a;

        /* renamed from: b */
        public final int f14370b;

        /* renamed from: c */
        public Bitmap.Config f14371c;

        /* renamed from: d */
        public int f14372d;

        public a(int i9) {
            this(i9, i9);
        }

        public a(int i9, int i10) {
            this.f14372d = 1;
            if (i9 <= 0) {
                throw new IllegalArgumentException("Width must be > 0");
            }
            if (i10 <= 0) {
                throw new IllegalArgumentException("Height must be > 0");
            }
            this.f14369a = i9;
            this.f14370b = i10;
        }

        /* renamed from: a */
        public C4953d m14631a() {
            return new C4953d(this.f14369a, this.f14370b, this.f14371c, this.f14372d);
        }

        /* renamed from: b */
        public Bitmap.Config m14632b() {
            return this.f14371c;
        }

        /* renamed from: c */
        public a m14633c(@Nullable Bitmap.Config config) {
            this.f14371c = config;
            return this;
        }

        /* renamed from: d */
        public a m14634d(int i9) {
            if (i9 <= 0) {
                throw new IllegalArgumentException("Weight must be > 0");
            }
            this.f14372d = i9;
            return this;
        }
    }

    /* renamed from: a */
    public Bitmap.Config m14627a() {
        return this.f14367c;
    }

    /* renamed from: b */
    public int m14628b() {
        return this.f14366b;
    }

    /* renamed from: c */
    public int m14629c() {
        return this.f14368d;
    }

    /* renamed from: d */
    public int m14630d() {
        return this.f14365a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C4953d) {
            C4953d c4953d = (C4953d) obj;
            if (this.f14366b == c4953d.f14366b && this.f14365a == c4953d.f14365a && this.f14368d == c4953d.f14368d && this.f14367c == c4953d.f14367c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((((this.f14365a * 31) + this.f14366b) * 31) + this.f14367c.hashCode()) * 31) + this.f14368d;
    }

    public String toString() {
        return "PreFillSize{width=" + this.f14365a + ", height=" + this.f14366b + ", config=" + this.f14367c + ", weight=" + this.f14368d + '}';
    }

    public C4953d(int i9, int i10, Bitmap.Config config, int i11) {
        this.f14367c = (Bitmap.Config) C2669l.m2152e(config, "Config must not be null");
        this.f14365a = i9;
        this.f14366b = i10;
        this.f14368d = i11;
    }
}
