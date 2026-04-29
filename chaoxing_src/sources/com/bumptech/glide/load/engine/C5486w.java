package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC5423d;
import com.bumptech.glide.load.data.InterfaceC5424e;
import com.bumptech.glide.load.engine.InterfaceC5462e;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import p058c4.C3110h;
import p758m3.InterfaceC37611a;
import p758m3.InterfaceC37612b;
import p800o3.InterfaceC38072a;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5486w implements InterfaceC5462e, InterfaceC5462e.a {

    /* renamed from: h */
    public static final String f16131h = "SourceGenerator";

    /* renamed from: a */
    public final C5465f<?> f16132a;

    /* renamed from: b */
    public final InterfaceC5462e.a f16133b;

    /* renamed from: c */
    public volatile int f16134c;

    /* renamed from: d */
    public volatile C5442b f16135d;

    /* renamed from: e */
    public volatile Object f16136e;

    /* renamed from: f */
    public volatile InterfaceC38890n.a<?> f16137f;

    /* renamed from: g */
    public volatile C5460c f16138g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.w$a */
    public class a implements InterfaceC5423d.a<Object> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC38890n.a f16139a;

        public a(InterfaceC38890n.a aVar) {
            this.f16139a = aVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d.a
        /* renamed from: d */
        public void mo17640d(@Nullable Object obj) {
            if (C5486w.this.m17918d(this.f16139a)) {
                C5486w.this.m17919e(this.f16139a, obj);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5423d.a
        /* renamed from: e */
        public void mo17641e(@NonNull Exception exc) {
            if (C5486w.this.m17918d(this.f16139a)) {
                C5486w.this.m17920f(this.f16139a, exc);
            }
        }
    }

    /* renamed from: c */
    private boolean m17916c() {
        return this.f16134c < this.f16132a.m17810g().size();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5462e
    /* renamed from: a */
    public boolean mo17689a() {
        if (this.f16136e != null) {
            Object obj = this.f16136e;
            this.f16136e = null;
            try {
                if (!m17917b(obj)) {
                    return true;
                }
            } catch (IOException e11) {
                if (Log.isLoggable(f16131h, 3)) {
                    Log.d(f16131h, "Failed to properly rewind or write data to cache", e11);
                }
            }
        }
        if (this.f16135d != null && this.f16135d.mo17689a()) {
            return true;
        }
        this.f16135d = null;
        this.f16137f = null;
        boolean z11 = false;
        while (!z11 && m17916c()) {
            List<InterfaceC38890n.a<?>> listM17810g = this.f16132a.m17810g();
            int i11 = this.f16134c;
            this.f16134c = i11 + 1;
            this.f16137f = listM17810g.get(i11);
            if (this.f16137f != null && (this.f16132a.m17808e().mo17834c(this.f16137f.f141843c.getDataSource()) || this.f16132a.m17824u(this.f16137f.f141843c.mo17628a()))) {
                m17921g(this.f16137f);
                z11 = true;
            }
        }
        return z11;
    }

    /* renamed from: b */
    public final boolean m17917b(Object obj) throws Throwable {
        Throwable th2;
        long jM5062b = C3110h.m5062b();
        boolean z11 = false;
        try {
            InterfaceC5424e<T> interfaceC5424eM17818o = this.f16132a.m17818o(obj);
            Object objMo17622a = interfaceC5424eM17818o.mo17622a();
            InterfaceC37611a<X> interfaceC37611aM17820q = this.f16132a.m17820q(objMo17622a);
            C5461d c5461d = new C5461d(interfaceC37611aM17820q, objMo17622a, this.f16132a.m17814k());
            C5460c c5460c = new C5460c(this.f16137f.f141841a, this.f16132a.m17819p());
            InterfaceC38072a interfaceC38072aM17807d = this.f16132a.m17807d();
            interfaceC38072aM17807d.mo156775b(c5460c, c5461d);
            if (Log.isLoggable(f16131h, 2)) {
                Log.v(f16131h, "Finished encoding source to cache, key: " + c5460c + ", data: " + obj + ", encoder: " + interfaceC37611aM17820q + ", duration: " + C3110h.m5061a(jM5062b));
            }
            if (interfaceC38072aM17807d.mo156774a(c5460c) != null) {
                this.f16138g = c5460c;
                this.f16135d = new C5442b(Collections.singletonList(this.f16137f.f141841a), this.f16132a, this);
                this.f16137f.f141843c.mo17633b();
                return true;
            }
            if (Log.isLoggable(f16131h, 3)) {
                Log.d(f16131h, "Attempt to write: " + this.f16138g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f16133b.onDataFetcherReady(this.f16137f.f141841a, interfaceC5424eM17818o.mo17622a(), this.f16137f.f141843c, this.f16137f.f141843c.getDataSource(), this.f16137f.f141841a);
                return false;
            } catch (Throwable th3) {
                th2 = th3;
                z11 = true;
                if (z11) {
                    throw th2;
                }
                this.f16137f.f141843c.mo17633b();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5462e
    public void cancel() {
        InterfaceC38890n.a<?> aVar = this.f16137f;
        if (aVar != null) {
            aVar.f141843c.cancel();
        }
    }

    /* renamed from: d */
    public boolean m17918d(InterfaceC38890n.a<?> aVar) {
        InterfaceC38890n.a<?> aVar2 = this.f16137f;
        return aVar2 != null && aVar2 == aVar;
    }

    /* renamed from: e */
    public void m17919e(InterfaceC38890n.a<?> aVar, Object obj) {
        AbstractC5467h abstractC5467hM17808e = this.f16132a.m17808e();
        if (obj != null && abstractC5467hM17808e.mo17834c(aVar.f141843c.getDataSource())) {
            this.f16136e = obj;
            this.f16133b.reschedule();
        } else {
            InterfaceC5462e.a aVar2 = this.f16133b;
            InterfaceC37612b interfaceC37612b = aVar.f141841a;
            InterfaceC5423d<?> interfaceC5423d = aVar.f141843c;
            aVar2.onDataFetcherReady(interfaceC37612b, obj, interfaceC5423d, interfaceC5423d.getDataSource(), this.f16138g);
        }
    }

    /* renamed from: f */
    public void m17920f(InterfaceC38890n.a<?> aVar, @NonNull Exception exc) {
        InterfaceC5462e.a aVar2 = this.f16133b;
        C5460c c5460c = this.f16138g;
        InterfaceC5423d<?> interfaceC5423d = aVar.f141843c;
        aVar2.onDataFetcherFailed(c5460c, exc, interfaceC5423d, interfaceC5423d.getDataSource());
    }

    /* renamed from: g */
    public final void m17921g(InterfaceC38890n.a<?> aVar) {
        this.f16137f.f141843c.mo17634c(this.f16132a.m17815l(), new a(aVar));
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5462e.a
    public void onDataFetcherFailed(InterfaceC37612b interfaceC37612b, Exception exc, InterfaceC5423d<?> interfaceC5423d, DataSource dataSource) {
        this.f16133b.onDataFetcherFailed(interfaceC37612b, exc, interfaceC5423d, this.f16137f.f141843c.getDataSource());
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5462e.a
    public void onDataFetcherReady(InterfaceC37612b interfaceC37612b, Object obj, InterfaceC5423d<?> interfaceC5423d, DataSource dataSource, InterfaceC37612b interfaceC37612b2) {
        this.f16133b.onDataFetcherReady(interfaceC37612b, obj, interfaceC5423d, this.f16137f.f141843c.getDataSource(), interfaceC37612b);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5462e.a
    public void reschedule() {
        throw new UnsupportedOperationException();
    }

    public C5486w(C5465f<?> c5465f, InterfaceC5462e.a aVar) {
        this.f16132a = c5465f;
        this.f16133b = aVar;
    }
}
