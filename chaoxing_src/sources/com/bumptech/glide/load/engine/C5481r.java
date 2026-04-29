package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import p058c4.C3114l;
import p504d4.AbstractC32388c;
import p504d4.C32386a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5481r<Z> implements InterfaceC5482s<Z>, C32386a.f {

    /* renamed from: e */
    public static final Pools.Pool<C5481r<?>> f16104e = C32386a.m131944e(20, new a());

    /* renamed from: a */
    public final AbstractC32388c f16105a = AbstractC32388c.m131957a();

    /* renamed from: b */
    public InterfaceC5482s<Z> f16106b;

    /* renamed from: c */
    public boolean f16107c;

    /* renamed from: d */
    public boolean f16108d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.r$a */
    public class a implements C32386a.d<C5481r<?>> {
        @Override // p504d4.C32386a.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5481r<?> create() {
            return new C5481r<>();
        }
    }

    /* renamed from: d */
    private void m17909d() {
        this.f16106b = null;
        f16104e.release(this);
    }

    /* renamed from: b */
    public final void m17910b(InterfaceC5482s<Z> interfaceC5482s) {
        this.f16108d = false;
        this.f16107c = true;
        this.f16106b = interfaceC5482s;
    }

    /* renamed from: e */
    public synchronized void m17911e() {
        this.f16105a.mo131959c();
        if (!this.f16107c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f16107c = false;
        if (this.f16108d) {
            recycle();
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public synchronized void recycle() {
        this.f16105a.mo131959c();
        this.f16108d = true;
        if (!this.f16107c) {
            this.f16106b.recycle();
            m17909d();
        }
    }

    @NonNull
    /* renamed from: c */
    public static <Z> C5481r<Z> m17908c(InterfaceC5482s<Z> interfaceC5482s) {
        C5481r<Z> c5481r = (C5481r) C3114l.m5082d(f16104e.acquire());
        c5481r.m17910b(interfaceC5482s);
        return c5481r;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    /* renamed from: a */
    public Class<Z> mo17880a() {
        return this.f16106b.mo17880a();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    @NonNull
    public Z get() {
        return this.f16106b.get();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5482s
    public int getSize() {
        return this.f16106b.getSize();
    }

    @Override // p504d4.C32386a.f
    @NonNull
    public AbstractC32388c getVerifier() {
        return this.f16105a;
    }
}
