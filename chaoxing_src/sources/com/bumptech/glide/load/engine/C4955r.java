package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import p028c4.C2669l;
import p182d4.AbstractC5699c;
import p182d4.C5697a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4955r<Z> implements InterfaceC4956s<Z>, C5697a.f {

    /* renamed from: e */
    public static final Pools.Pool<C4955r<?>> f14377e = C5697a.m19189e(20, new a());

    /* renamed from: a */
    public final AbstractC5699c f14378a = AbstractC5699c.m19202a();

    /* renamed from: b */
    public InterfaceC4956s<Z> f14379b;

    /* renamed from: c */
    public boolean f14380c;

    /* renamed from: d */
    public boolean f14381d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.r$a */
    public class a implements C5697a.d<C4955r<?>> {
        @Override // p182d4.C5697a.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4955r<?> create() {
            return new C4955r<>();
        }
    }

    /* renamed from: d */
    private void m14639d() {
        this.f14379b = null;
        f14377e.release(this);
    }

    /* renamed from: b */
    public final void m14640b(InterfaceC4956s<Z> interfaceC4956s) {
        this.f14381d = false;
        this.f14380c = true;
        this.f14379b = interfaceC4956s;
    }

    /* renamed from: e */
    public synchronized void m14641e() {
        this.f14378a.mo19204c();
        if (!this.f14380c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f14380c = false;
        if (this.f14381d) {
            recycle();
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public synchronized void recycle() {
        this.f14378a.mo19204c();
        this.f14381d = true;
        if (!this.f14380c) {
            this.f14379b.recycle();
            m14639d();
        }
    }

    @NonNull
    /* renamed from: c */
    public static <Z> C4955r<Z> m14638c(InterfaceC4956s<Z> interfaceC4956s) {
        C4955r<Z> c4955r = (C4955r) C2669l.m2151d(f14377e.acquire());
        c4955r.m14640b(interfaceC4956s);
        return c4955r;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    /* renamed from: a */
    public Class<Z> mo14610a() {
        return this.f14379b.mo14610a();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    @NonNull
    public Z get() {
        return this.f14379b.get();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4956s
    public int getSize() {
        return this.f14379b.getSize();
    }

    @Override // p182d4.C5697a.f
    @NonNull
    public AbstractC5699c getVerifier() {
        return this.f14378a;
    }
}
