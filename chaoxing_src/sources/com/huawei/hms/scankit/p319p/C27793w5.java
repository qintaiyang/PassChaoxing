package com.huawei.hms.scankit.p319p;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.w5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27793w5 {

    /* renamed from: b */
    private float f104875b;

    /* renamed from: c */
    private float f104876c;

    /* renamed from: h */
    private long f104881h;

    /* renamed from: i */
    private float f104882i;

    /* renamed from: j */
    private float f104883j;

    /* renamed from: l */
    private float f104885l;

    /* renamed from: m */
    private float f104886m;

    /* renamed from: n */
    private int f104887n;

    /* renamed from: o */
    private int f104888o;

    /* renamed from: p */
    private long f104889p;

    /* renamed from: r */
    private InterfaceC27628f4 f104891r;

    /* renamed from: a */
    private float f104874a = 1.0f;

    /* renamed from: d */
    private int f104877d = 255;

    /* renamed from: e */
    private float f104878e = 0.0f;

    /* renamed from: f */
    private float f104879f = 0.0f;

    /* renamed from: q */
    private int f104890q = 0;

    /* renamed from: k */
    private float f104884k = 1.0f;

    /* renamed from: g */
    private int f104880g = 255;

    /* renamed from: a */
    public void m112278a(long j11, float f11, float f12, long j12, @NonNull InterfaceC27628f4 interfaceC27628f4) {
        float f13 = f11 - this.f104887n;
        this.f104885l = f13;
        float f14 = f12 - this.f104888o;
        this.f104886m = f14;
        this.f104882i = f13;
        this.f104883j = f14;
        this.f104889p = j11;
        this.f104881h = j12;
        this.f104891r = interfaceC27628f4;
    }

    /* renamed from: b */
    public void m112281b(float f11) {
        this.f104884k = f11;
    }

    /* renamed from: b */
    public int m112280b() {
        return this.f104890q;
    }

    /* renamed from: c */
    public float m112283c() {
        return this.f104882i;
    }

    /* renamed from: d */
    public float m112284d() {
        return this.f104883j;
    }

    /* renamed from: e */
    public int m112285e() {
        return this.f104877d;
    }

    /* renamed from: f */
    public float m112286f() {
        return this.f104884k;
    }

    public C27793w5(Bitmap bitmap) {
        if (bitmap != null) {
            this.f104887n = bitmap.getWidth() / 2;
            this.f104888o = bitmap.getHeight() / 2;
        }
    }

    /* renamed from: b */
    public void m112282b(int i11) {
        this.f104890q = i11;
    }

    /* renamed from: a */
    public boolean m112279a(long j11) {
        long j12 = j11 - this.f104881h;
        if (j12 > this.f104889p) {
            return false;
        }
        float f11 = j12;
        float f12 = j12 * j12;
        this.f104882i = this.f104885l + (this.f104878e * f11) + (this.f104875b * f12);
        this.f104883j = this.f104886m + (this.f104879f * f11) + (this.f104876c * f12);
        this.f104891r.mo111338a(this, j12);
        return true;
    }

    /* renamed from: a */
    public int m112275a() {
        return this.f104880g;
    }

    /* renamed from: a */
    public void m112277a(int i11) {
        this.f104880g = i11;
    }

    /* renamed from: a */
    public void m112276a(float f11) {
        this.f104874a = f11;
    }
}
