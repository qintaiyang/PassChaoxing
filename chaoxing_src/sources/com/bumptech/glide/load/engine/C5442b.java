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
/* renamed from: com.bumptech.glide.load.engine.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5442b implements InterfaceC5462e, InterfaceC5423d.a<Object> {

    /* renamed from: a */
    public final List<InterfaceC37612b> f15870a;

    /* renamed from: b */
    public final C5465f<?> f15871b;

    /* renamed from: c */
    public final InterfaceC5462e.a f15872c;

    /* renamed from: d */
    public int f15873d;

    /* renamed from: e */
    public InterfaceC37612b f15874e;

    /* renamed from: f */
    public List<InterfaceC38890n<File, ?>> f15875f;

    /* renamed from: g */
    public int f15876g;

    /* renamed from: h */
    public volatile InterfaceC38890n.a<?> f15877h;

    /* renamed from: i */
    public File f15878i;

    public C5442b(C5465f<?> c5465f, InterfaceC5462e.a aVar) {
        this(c5465f.m17806c(), c5465f, aVar);
    }

    public C5442b(List<InterfaceC37612b> list, C5465f<?> c5465f, InterfaceC5462e.a aVar) {
        this.f15873d = -1;
        this.f15870a = list;
        this.f15871b = c5465f;
        this.f15872c = aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (m17690b() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r0 = r7.f15875f;
        r3 = r7.f15876g;
        r7.f15876g = r3 + 1;
        r7.f15877h = r0.get(r3).mo105579a(r7.f15878i, r7.f15871b.m17823t(), r7.f15871b.m17809f(), r7.f15871b.m17814k());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
    
        if (r7.f15877h == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
    
        if (r7.f15871b.m17824u(r7.f15877h.f141843c.mo17628a()) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
    
        r7.f15877h.f141843c.mo17634c(r7.f15871b.m17815l(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0067, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
    
        r7.f15877h = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if (r2 != false) goto L40;
     */
    @Override // com.bumptech.glide.load.engine.InterfaceC5462e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo17689a() {
        C32387b.m131949a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z11 = false;
                if (this.f15875f != null && m17690b()) {
                    break;
                }
                int i11 = this.f15873d + 1;
                this.f15873d = i11;
                if (i11 >= this.f15870a.size()) {
                    return false;
                }
                InterfaceC37612b interfaceC37612b = this.f15870a.get(this.f15873d);
                File fileMo156774a = this.f15871b.m17807d().mo156774a(new C5460c(interfaceC37612b, this.f15871b.m17819p()));
                this.f15878i = fileMo156774a;
                if (fileMo156774a != null) {
                    this.f15874e = interfaceC37612b;
                    this.f15875f = this.f15871b.m17813j(fileMo156774a);
                    this.f15876g = 0;
                }
            } finally {
                C32387b.m131954f();
            }
        }
    }

    /* renamed from: b */
    public final boolean m17690b() {
        return this.f15876g < this.f15875f.size();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC5462e
    public void cancel() {
        InterfaceC38890n.a<?> aVar = this.f15877h;
        if (aVar != null) {
            aVar.f141843c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d.a
    /* renamed from: d */
    public void mo17640d(Object obj) {
        this.f15872c.onDataFetcherReady(this.f15874e, obj, this.f15877h.f141843c, DataSource.DATA_DISK_CACHE, this.f15874e);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d.a
    /* renamed from: e */
    public void mo17641e(@NonNull Exception exc) {
        this.f15872c.onDataFetcherFailed(this.f15874e, exc, this.f15877h.f141843c, DataSource.DATA_DISK_CACHE);
    }
}
