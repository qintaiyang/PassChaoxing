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
/* renamed from: com.bumptech.glide.load.engine.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4916b implements InterfaceC4936e, InterfaceC4897d.a<Object> {

    /* renamed from: a */
    public final List<InterfaceC6223b> f14143a;

    /* renamed from: b */
    public final C4939f<?> f14144b;

    /* renamed from: c */
    public final InterfaceC4936e.a f14145c;

    /* renamed from: d */
    public int f14146d;

    /* renamed from: e */
    public InterfaceC6223b f14147e;

    /* renamed from: f */
    public List<InterfaceC6599n<File, ?>> f14148f;

    /* renamed from: g */
    public int f14149g;

    /* renamed from: h */
    public volatile InterfaceC6599n.a<?> f14150h;

    /* renamed from: i */
    public File f14151i;

    public C4916b(C4939f<?> c4939f, InterfaceC4936e.a aVar) {
        this(c4939f.m14536c(), c4939f, aVar);
    }

    public C4916b(List<InterfaceC6223b> list, C4939f<?> c4939f, InterfaceC4936e.a aVar) {
        this.f14146d = -1;
        this.f14143a = list;
        this.f14144b = c4939f;
        this.f14145c = aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (m14420b() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r0 = r7.f14148f;
        r3 = r7.f14149g;
        r7.f14149g = r3 + 1;
        r7.f14150h = r0.get(r3).mo21645a(r7.f14151i, r7.f14144b.m14553t(), r7.f14144b.m14539f(), r7.f14144b.m14544k());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0048, code lost:
    
        if (r7.f14150h == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
    
        if (r7.f14144b.m14554u(r7.f14150h.f19943c.mo14358a()) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
    
        r7.f14150h.f19943c.mo14364c(r7.f14144b.m14545l(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0067, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
    
        r7.f14150h = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if (r2 != false) goto L40;
     */
    @Override // com.bumptech.glide.load.engine.InterfaceC4936e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo14419a() {
        C5698b.m19194a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z9 = false;
                if (this.f14148f != null && m14420b()) {
                    break;
                }
                int i9 = this.f14146d + 1;
                this.f14146d = i9;
                if (i9 >= this.f14143a.size()) {
                    return false;
                }
                InterfaceC6223b interfaceC6223b = this.f14143a.get(this.f14146d);
                File fileMo21071a = this.f14144b.m14537d().mo21071a(new C4934c(interfaceC6223b, this.f14144b.m14549p()));
                this.f14151i = fileMo21071a;
                if (fileMo21071a != null) {
                    this.f14147e = interfaceC6223b;
                    this.f14148f = this.f14144b.m14543j(fileMo21071a);
                    this.f14149g = 0;
                }
            } finally {
                C5698b.m19199f();
            }
        }
    }

    /* renamed from: b */
    public final boolean m14420b() {
        return this.f14149g < this.f14148f.size();
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC4936e
    public void cancel() {
        InterfaceC6599n.a<?> aVar = this.f14150h;
        if (aVar != null) {
            aVar.f19943c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d.a
    /* renamed from: d */
    public void mo14370d(Object obj) {
        this.f14145c.onDataFetcherReady(this.f14147e, obj, this.f14150h.f19943c, DataSource.DATA_DISK_CACHE, this.f14147e);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4897d.a
    /* renamed from: e */
    public void mo14371e(@NonNull Exception exc) {
        this.f14145c.onDataFetcherFailed(this.f14147e, exc, this.f14150h.f19943c, DataSource.DATA_DISK_CACHE);
    }
}
