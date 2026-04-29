package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.prefill.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5479d {

    /* renamed from: e */
    @VisibleForTesting
    public static final Bitmap.Config f16091e = Bitmap.Config.RGB_565;

    /* renamed from: a */
    public final int f16092a;

    /* renamed from: b */
    public final int f16093b;

    /* renamed from: c */
    public final Bitmap.Config f16094c;

    /* renamed from: d */
    public final int f16095d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.prefill.d$a */
    public static class a {

        /* renamed from: a */
        public final int f16096a;

        /* renamed from: b */
        public final int f16097b;

        /* renamed from: c */
        public Bitmap.Config f16098c;

        /* renamed from: d */
        public int f16099d;

        public a(int i11) {
            this(i11, i11);
        }

        public a(int i11, int i12) {
            this.f16099d = 1;
            if (i11 <= 0) {
                throw new IllegalArgumentException("Width must be > 0");
            }
            if (i12 <= 0) {
                throw new IllegalArgumentException("Height must be > 0");
            }
            this.f16096a = i11;
            this.f16097b = i12;
        }

        /* renamed from: a */
        public C5479d m17901a() {
            return new C5479d(this.f16096a, this.f16097b, this.f16098c, this.f16099d);
        }

        /* renamed from: b */
        public Bitmap.Config m17902b() {
            return this.f16098c;
        }

        /* renamed from: c */
        public a m17903c(@Nullable Bitmap.Config config) {
            this.f16098c = config;
            return this;
        }

        /* renamed from: d */
        public a m17904d(int i11) {
            if (i11 <= 0) {
                throw new IllegalArgumentException("Weight must be > 0");
            }
            this.f16099d = i11;
            return this;
        }
    }

    /* renamed from: a */
    public Bitmap.Config m17897a() {
        return this.f16094c;
    }

    /* renamed from: b */
    public int m17898b() {
        return this.f16093b;
    }

    /* renamed from: c */
    public int m17899c() {
        return this.f16095d;
    }

    /* renamed from: d */
    public int m17900d() {
        return this.f16092a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C5479d) {
            C5479d c5479d = (C5479d) obj;
            if (this.f16093b == c5479d.f16093b && this.f16092a == c5479d.f16092a && this.f16095d == c5479d.f16095d && this.f16094c == c5479d.f16094c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((((this.f16092a * 31) + this.f16093b) * 31) + this.f16094c.hashCode()) * 31) + this.f16095d;
    }

    public String toString() {
        return "PreFillSize{width=" + this.f16092a + ", height=" + this.f16093b + ", config=" + this.f16094c + ", weight=" + this.f16095d + '}';
    }

    public C5479d(int i11, int i12, Bitmap.Config config, int i13) {
        this.f16094c = (Bitmap.Config) C3114l.m5083e(config, "Config must not be null");
        this.f16092a = i11;
        this.f16093b = i12;
        this.f16095d = i13;
    }
}
