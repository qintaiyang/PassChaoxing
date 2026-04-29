package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import p028c4.C2669l;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4947n<Z> implements InterfaceC4956s<Z> {

    /* renamed from: a */
    public final boolean f14347a;

    /* renamed from: b */
    public final boolean f14348b;

    /* renamed from: c */
    public final InterfaceC4956s<Z> f14349c;

    /* renamed from: d */
    public final a f14350d;

    /* renamed from: e */
    public final InterfaceC6223b f14351e;

    /* renamed from: f */
    public int f14352f;

    /* renamed from: g */
    public boolean f14353g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.n$a */
    public interface a {
        /* renamed from: b */
        void mo14568b(InterfaceC6223b interfaceC6223b, C4947n<?> c4947n);
    }

    /* renamed from: b */
    public synchronized void m14611b() {
        if (this.f14353g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f14352f++;
    }

    /* renamed from: e */
    public void m14614e() {
        boolean z9;
        synchronized (this) {
            int i9 = this.f14352f;
            if (i9 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z9 = true;
            int i10 = i9 - 1;
            this.f14352f = i10;
            if (i10 != 0) {
                z9 = false;
            }
        }
        if (z9) {
            this.f14350d.mo14568b(this.f14351e, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public synchronized void recycle() {
        if (this.f14352f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f14353g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f14353g = true;
        if (this.f14348b) {
            this.f14349c.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f14347a + ", listener=" + this.f14350d + ", key=" + this.f14351e + ", acquired=" + this.f14352f + ", isRecycled=" + this.f14353g + ", resource=" + this.f14349c + '}';
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    /* renamed from: a */
    public Class<Z> mo14610a() {
        return this.f14349c.mo14610a();
    }

    /* renamed from: c */
    public InterfaceC4956s<Z> m14612c() {
        return this.f14349c;
    }

    /* renamed from: d */
    public boolean m14613d() {
        return this.f14347a;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    public Z get() {
        return this.f14349c.get();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public int getSize() {
        return this.f14349c.getSize();
    }

    public C4947n(InterfaceC4956s<Z> interfaceC4956s, boolean z9, boolean z10, InterfaceC6223b interfaceC6223b, a aVar) {
        this.f14349c = (InterfaceC4956s) C2669l.m2151d(interfaceC4956s);
        this.f14347a = z9;
        this.f14348b = z10;
        this.f14351e = interfaceC6223b;
        this.f14350d = (a) C2669l.m2151d(aVar);
    }
}
