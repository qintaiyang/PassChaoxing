package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC4897d;
import com.bumptech.glide.load.data.InterfaceC4898e;
import com.bumptech.glide.load.engine.InterfaceC4936e;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import p028c4.C2665h;
import p275m3.InterfaceC6222a;
import p275m3.InterfaceC6223b;
import p295o3.InterfaceC6315a;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4960w implements InterfaceC4936e, InterfaceC4936e.a {

    /* renamed from: h */
    public static final String f14404h = "SourceGenerator";

    /* renamed from: a */
    public final C4939f<?> f14405a;

    /* renamed from: b */
    public final InterfaceC4936e.a f14406b;

    /* renamed from: c */
    public volatile int f14407c;

    /* renamed from: d */
    public volatile C4916b f14408d;

    /* renamed from: e */
    public volatile Object f14409e;

    /* renamed from: f */
    public volatile InterfaceC6599n.a<?> f14410f;

    /* renamed from: g */
    public volatile C4934c f14411g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.w$a */
    public class a implements InterfaceC4897d.a<Object> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC6599n.a f14412a;

        public a(InterfaceC6599n.a aVar) {
            this.f14412a = aVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d.a
        /* renamed from: d */
        public void mo14370d(@Nullable Object obj) {
            if (C4960w.this.m14648d(this.f14412a)) {
                C4960w.this.m14649e(this.f14412a, obj);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4897d.a
        /* renamed from: e */
        public void mo14371e(@NonNull Exception exc) {
            if (C4960w.this.m14648d(this.f14412a)) {
                C4960w.this.m14650f(this.f14412a, exc);
            }
        }
    }

    /* renamed from: c */
    private boolean m14646c() {
        return this.f14407c < this.f14405a.m14540g().size();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4936e
    /* renamed from: a */
    public boolean mo14419a() {
        if (this.f14409e != null) {
            Object obj = this.f14409e;
            this.f14409e = null;
            try {
                if (!m14647b(obj)) {
                    return true;
                }
            } catch (IOException e10) {
                if (Log.isLoggable(f14404h, 3)) {
                    Log.d(f14404h, "Failed to properly rewind or write data to cache", e10);
                }
            }
        }
        if (this.f14408d != null && this.f14408d.mo14419a()) {
            return true;
        }
        this.f14408d = null;
        this.f14410f = null;
        boolean z9 = false;
        while (!z9 && m14646c()) {
            List<InterfaceC6599n.a<?>> listM14540g = this.f14405a.m14540g();
            int i9 = this.f14407c;
            this.f14407c = i9 + 1;
            this.f14410f = listM14540g.get(i9);
            if (this.f14410f != null && (this.f14405a.m14538e().mo14564c(this.f14410f.f19943c.getDataSource()) || this.f14405a.m14554u(this.f14410f.f19943c.mo14358a()))) {
                m14651g(this.f14410f);
                z9 = true;
            }
        }
        return z9;
    }

    /* renamed from: b */
    public final boolean m14647b(Object obj) throws Throwable {
        Throwable th;
        long jM2131b = C2665h.m2131b();
        boolean z9 = false;
        try {
            InterfaceC4898e<T> interfaceC4898eM14548o = this.f14405a.m14548o(obj);
            Object objMo14352a = interfaceC4898eM14548o.mo14352a();
            InterfaceC6222a<X> interfaceC6222aM14550q = this.f14405a.m14550q(objMo14352a);
            C4935d c4935d = new C4935d(interfaceC6222aM14550q, objMo14352a, this.f14405a.m14544k());
            C4934c c4934c = new C4934c(this.f14410f.f19941a, this.f14405a.m14549p());
            InterfaceC6315a interfaceC6315aM14537d = this.f14405a.m14537d();
            interfaceC6315aM14537d.mo21072b(c4934c, c4935d);
            if (Log.isLoggable(f14404h, 2)) {
                Log.v(f14404h, "Finished encoding source to cache, key: " + c4934c + ", data: " + obj + ", encoder: " + interfaceC6222aM14550q + ", duration: " + C2665h.m2130a(jM2131b));
            }
            if (interfaceC6315aM14537d.mo21071a(c4934c) != null) {
                this.f14411g = c4934c;
                this.f14408d = new C4916b(Collections.singletonList(this.f14410f.f19941a), this.f14405a, this);
                this.f14410f.f19943c.mo14363b();
                return true;
            }
            if (Log.isLoggable(f14404h, 3)) {
                Log.d(f14404h, "Attempt to write: " + this.f14411g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f14406b.onDataFetcherReady(this.f14410f.f19941a, interfaceC4898eM14548o.mo14352a(), this.f14410f.f19943c, this.f14410f.f19943c.getDataSource(), this.f14410f.f19941a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z9 = true;
                if (z9) {
                    throw th;
                }
                this.f14410f.f19943c.mo14363b();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4936e
    public void cancel() {
        InterfaceC6599n.a<?> aVar = this.f14410f;
        if (aVar != null) {
            aVar.f19943c.cancel();
        }
    }

    /* renamed from: d */
    public boolean m14648d(InterfaceC6599n.a<?> aVar) {
        InterfaceC6599n.a<?> aVar2 = this.f14410f;
        return aVar2 != null && aVar2 == aVar;
    }

    /* renamed from: e */
    public void m14649e(InterfaceC6599n.a<?> aVar, Object obj) {
        AbstractC4941h abstractC4941hM14538e = this.f14405a.m14538e();
        if (obj != null && abstractC4941hM14538e.mo14564c(aVar.f19943c.getDataSource())) {
            this.f14409e = obj;
            this.f14406b.reschedule();
        } else {
            InterfaceC4936e.a aVar2 = this.f14406b;
            InterfaceC6223b interfaceC6223b = aVar.f19941a;
            InterfaceC4897d<?> interfaceC4897d = aVar.f19943c;
            aVar2.onDataFetcherReady(interfaceC6223b, obj, interfaceC4897d, interfaceC4897d.getDataSource(), this.f14411g);
        }
    }

    /* renamed from: f */
    public void m14650f(InterfaceC6599n.a<?> aVar, @NonNull Exception exc) {
        InterfaceC4936e.a aVar2 = this.f14406b;
        C4934c c4934c = this.f14411g;
        InterfaceC4897d<?> interfaceC4897d = aVar.f19943c;
        aVar2.onDataFetcherFailed(c4934c, exc, interfaceC4897d, interfaceC4897d.getDataSource());
    }

    /* renamed from: g */
    public final void m14651g(InterfaceC6599n.a<?> aVar) {
        this.f14410f.f19943c.mo14364c(this.f14405a.m14545l(), new a(aVar));
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4936e.a
    public void onDataFetcherFailed(InterfaceC6223b interfaceC6223b, Exception exc, InterfaceC4897d<?> interfaceC4897d, DataSource dataSource) {
        this.f14406b.onDataFetcherFailed(interfaceC6223b, exc, interfaceC4897d, this.f14410f.f19943c.getDataSource());
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4936e.a
    public void onDataFetcherReady(InterfaceC6223b interfaceC6223b, Object obj, InterfaceC4897d<?> interfaceC4897d, DataSource dataSource, InterfaceC6223b interfaceC6223b2) {
        this.f14406b.onDataFetcherReady(interfaceC6223b, obj, interfaceC4897d, this.f14410f.f19943c.getDataSource(), interfaceC6223b);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4936e.a
    public void reschedule() {
        throw new UnsupportedOperationException();
    }

    public C4960w(C4939f<?> c4939f, InterfaceC4936e.a aVar) {
        this.f14405a = c4939f;
        this.f14406b = aVar;
    }
}
