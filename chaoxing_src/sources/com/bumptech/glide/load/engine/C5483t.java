package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.InterfaceC5423d;
import com.bumptech.glide.load.engine.InterfaceC5462e;
import java.io.File;
import java.util.List;
import p504d4.C32387b;
import p758m3.InterfaceC37612b;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5483t implements InterfaceC5462e, InterfaceC5423d.a<Object> {

    /* renamed from: a */
    public final InterfaceC5462e.a f16109a;

    /* renamed from: b */
    public final C5465f<?> f16110b;

    /* renamed from: c */
    public int f16111c;

    /* renamed from: d */
    public int f16112d = -1;

    /* renamed from: e */
    public InterfaceC37612b f16113e;

    /* renamed from: f */
    public List<InterfaceC38890n<File, ?>> f16114f;

    /* renamed from: g */
    public int f16115g;

    /* renamed from: h */
    public volatile InterfaceC38890n.a<?> f16116h;

    /* renamed from: i */
    public File f16117i;

    /* renamed from: j */
    public C5484u f16118j;

    /* renamed from: b */
    private boolean m17913b() {
        return this.f16115g < this.f16114f.size();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5462e
    /* renamed from: a */
    public boolean mo17689a() {
        C32387b.m131949a("ResourceCacheGenerator.startNext");
        try {
            List<InterfaceC37612b> listM17806c = this.f16110b.m17806c();
            boolean z11 = false;
            if (listM17806c.isEmpty()) {
                C32387b.m131954f();
                return false;
            }
            List<Class<?>> listM17816m = this.f16110b.m17816m();
            if (listM17816m.isEmpty()) {
                if (File.class.equals(this.f16110b.m17821r())) {
                    C32387b.m131954f();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f16110b.m17812i() + " to " + this.f16110b.m17821r());
            }
            while (true) {
                if (this.f16114f != null && m17913b()) {
                    this.f16116h = null;
                    while (!z11 && m17913b()) {
                        List<InterfaceC38890n<File, ?>> list = this.f16114f;
                        int i11 = this.f16115g;
                        this.f16115g = i11 + 1;
                        this.f16116h = list.get(i11).mo105579a(this.f16117i, this.f16110b.m17823t(), this.f16110b.m17809f(), this.f16110b.m17814k());
                        if (this.f16116h != null && this.f16110b.m17824u(this.f16116h.f141843c.mo17628a())) {
                            this.f16116h.f141843c.mo17634c(this.f16110b.m17815l(), this);
                            z11 = true;
                        }
                    }
                    C32387b.m131954f();
                    return z11;
                }
                int i12 = this.f16112d + 1;
                this.f16112d = i12;
                if (i12 >= listM17816m.size()) {
                    int i13 = this.f16111c + 1;
                    this.f16111c = i13;
                    if (i13 >= listM17806c.size()) {
                        C32387b.m131954f();
                        return false;
                    }
                    this.f16112d = 0;
                }
                InterfaceC37612b interfaceC37612b = listM17806c.get(this.f16111c);
                Class<?> cls = listM17816m.get(this.f16112d);
                this.f16118j = new C5484u(this.f16110b.m17805b(), interfaceC37612b, this.f16110b.m17819p(), this.f16110b.m17823t(), this.f16110b.m17809f(), this.f16110b.m17822s(cls), cls, this.f16110b.m17814k());
                File fileMo156774a = this.f16110b.m17807d().mo156774a(this.f16118j);
                this.f16117i = fileMo156774a;
                if (fileMo156774a != null) {
                    this.f16113e = interfaceC37612b;
                    this.f16114f = this.f16110b.m17813j(fileMo156774a);
                    this.f16115g = 0;
                }
            }
        } catch (Throwable th2) {
            C32387b.m131954f();
            throw th2;
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5462e
    public void cancel() {
        InterfaceC38890n.a<?> aVar = this.f16116h;
        if (aVar != null) {
            aVar.f141843c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d.a
    /* renamed from: d */
    public void mo17640d(Object obj) {
        this.f16109a.onDataFetcherReady(this.f16113e, obj, this.f16116h.f141843c, DataSource.RESOURCE_DISK_CACHE, this.f16118j);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d.a
    /* renamed from: e */
    public void mo17641e(@NonNull Exception exc) {
        this.f16109a.onDataFetcherFailed(this.f16118j, exc, this.f16116h.f141843c, DataSource.RESOURCE_DISK_CACHE);
    }

    public C5483t(C5465f<?> c5465f, InterfaceC5462e.a aVar) {
        this.f16110b = c5465f;
        this.f16109a = aVar;
    }
}
