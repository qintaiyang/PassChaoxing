package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC4897d;
import com.bumptech.glide.load.engine.InterfaceC4936e;
import java.io.File;
import java.util.List;
import p182d4.C5698b;
import p275m3.InterfaceC6223b;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4957t implements InterfaceC4936e, InterfaceC4897d.a<Object> {

    /* renamed from: a */
    public final InterfaceC4936e.a f14382a;

    /* renamed from: b */
    public final C4939f<?> f14383b;

    /* renamed from: c */
    public int f14384c;

    /* renamed from: d */
    public int f14385d = -1;

    /* renamed from: e */
    public InterfaceC6223b f14386e;

    /* renamed from: f */
    public List<InterfaceC6599n<File, ?>> f14387f;

    /* renamed from: g */
    public int f14388g;

    /* renamed from: h */
    public volatile InterfaceC6599n.a<?> f14389h;

    /* renamed from: i */
    public File f14390i;

    /* renamed from: j */
    public C4958u f14391j;

    /* renamed from: b */
    private boolean m14643b() {
        return this.f14388g < this.f14387f.size();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4936e
    /* renamed from: a */
    public boolean mo14419a() {
        C5698b.m19194a("ResourceCacheGenerator.startNext");
        try {
            List<InterfaceC6223b> listM14536c = this.f14383b.m14536c();
            boolean z9 = false;
            if (listM14536c.isEmpty()) {
                C5698b.m19199f();
                return false;
            }
            List<Class<?>> listM14546m = this.f14383b.m14546m();
            if (listM14546m.isEmpty()) {
                if (File.class.equals(this.f14383b.m14551r())) {
                    C5698b.m19199f();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f14383b.m14542i() + " to " + this.f14383b.m14551r());
            }
            while (true) {
                if (this.f14387f != null && m14643b()) {
                    this.f14389h = null;
                    while (!z9 && m14643b()) {
                        List<InterfaceC6599n<File, ?>> list = this.f14387f;
                        int i9 = this.f14388g;
                        this.f14388g = i9 + 1;
                        this.f14389h = list.get(i9).mo21645a(this.f14390i, this.f14383b.m14553t(), this.f14383b.m14539f(), this.f14383b.m14544k());
                        if (this.f14389h != null && this.f14383b.m14554u(this.f14389h.f19943c.mo14358a())) {
                            this.f14389h.f19943c.mo14364c(this.f14383b.m14545l(), this);
                            z9 = true;
                        }
                    }
                    C5698b.m19199f();
                    return z9;
                }
                int i10 = this.f14385d + 1;
                this.f14385d = i10;
                if (i10 >= listM14546m.size()) {
                    int i11 = this.f14384c + 1;
                    this.f14384c = i11;
                    if (i11 >= listM14536c.size()) {
                        C5698b.m19199f();
                        return false;
                    }
                    this.f14385d = 0;
                }
                InterfaceC6223b interfaceC6223b = listM14536c.get(this.f14384c);
                Class<?> cls = listM14546m.get(this.f14385d);
                this.f14391j = new C4958u(this.f14383b.m14535b(), interfaceC6223b, this.f14383b.m14549p(), this.f14383b.m14553t(), this.f14383b.m14539f(), this.f14383b.m14552s(cls), cls, this.f14383b.m14544k());
                File fileMo21071a = this.f14383b.m14537d().mo21071a(this.f14391j);
                this.f14390i = fileMo21071a;
                if (fileMo21071a != null) {
                    this.f14386e = interfaceC6223b;
                    this.f14387f = this.f14383b.m14543j(fileMo21071a);
                    this.f14388g = 0;
                }
            }
        } catch (Throwable th) {
            C5698b.m19199f();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4936e
    public void cancel() {
        InterfaceC6599n.a<?> aVar = this.f14389h;
        if (aVar != null) {
            aVar.f19943c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d.a
    /* renamed from: d */
    public void mo14370d(Object obj) {
        this.f14382a.onDataFetcherReady(this.f14386e, obj, this.f14389h.f19943c, DataSource.RESOURCE_DISK_CACHE, this.f14391j);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d.a
    /* renamed from: e */
    public void mo14371e(@NonNull Exception exc) {
        this.f14382a.onDataFetcherFailed(this.f14391j, exc, this.f14389h.f19943c, DataSource.RESOURCE_DISK_CACHE);
    }

    public C4957t(C4939f<?> c4939f, InterfaceC4936e.a aVar) {
        this.f14383b = c4939f;
        this.f14382a = aVar;
    }
}
