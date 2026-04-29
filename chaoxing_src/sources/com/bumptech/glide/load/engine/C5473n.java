package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import p058c4.C3114l;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5473n<Z> implements InterfaceC5482s<Z> {

    /* renamed from: a */
    public final boolean f16074a;

    /* renamed from: b */
    public final boolean f16075b;

    /* renamed from: c */
    public final InterfaceC5482s<Z> f16076c;

    /* renamed from: d */
    public final a f16077d;

    /* renamed from: e */
    public final InterfaceC37612b f16078e;

    /* renamed from: f */
    public int f16079f;

    /* renamed from: g */
    public boolean f16080g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.n$a */
    public interface a {
        /* renamed from: b */
        void mo17838b(InterfaceC37612b interfaceC37612b, C5473n<?> c5473n);
    }

    /* renamed from: b */
    public synchronized void m17881b() {
        if (this.f16080g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f16079f++;
    }

    /* renamed from: e */
    public void m17884e() {
        boolean z11;
        synchronized (this) {
            int i11 = this.f16079f;
            if (i11 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z11 = true;
            int i12 = i11 - 1;
            this.f16079f = i12;
            if (i12 != 0) {
                z11 = false;
            }
        }
        if (z11) {
            this.f16077d.mo17838b(this.f16078e, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public synchronized void recycle() {
        if (this.f16079f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f16080g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f16080g = true;
        if (this.f16075b) {
            this.f16076c.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f16074a + ", listener=" + this.f16077d + ", key=" + this.f16078e + ", acquired=" + this.f16079f + ", isRecycled=" + this.f16080g + ", resource=" + this.f16076c + '}';
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    /* renamed from: a */
    public Class<Z> mo17880a() {
        return this.f16076c.mo17880a();
    }

    /* renamed from: c */
    public InterfaceC5482s<Z> m17882c() {
        return this.f16076c;
    }

    /* renamed from: d */
    public boolean m17883d() {
        return this.f16074a;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    public Z get() {
        return this.f16076c.get();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public int getSize() {
        return this.f16076c.getSize();
    }

    public C5473n(InterfaceC5482s<Z> interfaceC5482s, boolean z11, boolean z12, InterfaceC37612b interfaceC37612b, a aVar) {
        this.f16076c = (InterfaceC5482s) C3114l.m5082d(interfaceC5482s);
        this.f16074a = z11;
        this.f16075b = z12;
        this.f16078e = interfaceC37612b;
        this.f16077d = (a) C3114l.m5082d(aVar);
    }
}
