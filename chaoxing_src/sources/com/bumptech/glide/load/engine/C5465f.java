package com.bumptech.glide.load.engine;

import com.bumptech.glide.C5409e;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.data.InterfaceC5424e;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p758m3.C37615e;
import p758m3.InterfaceC37611a;
import p758m3.InterfaceC37612b;
import p758m3.InterfaceC37617g;
import p758m3.InterfaceC37618h;
import p800o3.InterfaceC38072a;
import p849p3.InterfaceC38890n;
import p908r3.C39397l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5465f<Transcode> {

    /* renamed from: a */
    public final List<InterfaceC38890n.a<?>> f15977a = new ArrayList();

    /* renamed from: b */
    public final List<InterfaceC37612b> f15978b = new ArrayList();

    /* renamed from: c */
    public C5409e f15979c;

    /* renamed from: d */
    public Object f15980d;

    /* renamed from: e */
    public int f15981e;

    /* renamed from: f */
    public int f15982f;

    /* renamed from: g */
    public Class<?> f15983g;

    /* renamed from: h */
    public DecodeJob.InterfaceC5438e f15984h;

    /* renamed from: i */
    public C37615e f15985i;

    /* renamed from: j */
    public Map<Class<?>, InterfaceC37618h<?>> f15986j;

    /* renamed from: k */
    public Class<Transcode> f15987k;

    /* renamed from: l */
    public boolean f15988l;

    /* renamed from: m */
    public boolean f15989m;

    /* renamed from: n */
    public InterfaceC37612b f15990n;

    /* renamed from: o */
    public Priority f15991o;

    /* renamed from: p */
    public AbstractC5467h f15992p;

    /* renamed from: q */
    public boolean f15993q;

    /* renamed from: r */
    public boolean f15994r;

    /* renamed from: a */
    public void m17804a() {
        this.f15979c = null;
        this.f15980d = null;
        this.f15990n = null;
        this.f15983g = null;
        this.f15987k = null;
        this.f15985i = null;
        this.f15991o = null;
        this.f15986j = null;
        this.f15992p = null;
        this.f15977a.clear();
        this.f15988l = false;
        this.f15978b.clear();
        this.f15989m = false;
    }

    /* renamed from: b */
    public InterfaceC5444b m17805b() {
        return this.f15979c.m17477b();
    }

    /* renamed from: c */
    public List<InterfaceC37612b> m17806c() {
        if (!this.f15989m) {
            this.f15989m = true;
            this.f15978b.clear();
            List<InterfaceC38890n.a<?>> listM17810g = m17810g();
            int size = listM17810g.size();
            for (int i11 = 0; i11 < size; i11++) {
                InterfaceC38890n.a<?> aVar = listM17810g.get(i11);
                if (!this.f15978b.contains(aVar.f141841a)) {
                    this.f15978b.add(aVar.f141841a);
                }
                for (int i12 = 0; i12 < aVar.f141842b.size(); i12++) {
                    if (!this.f15978b.contains(aVar.f141842b.get(i12))) {
                        this.f15978b.add(aVar.f141842b.get(i12));
                    }
                }
            }
        }
        return this.f15978b;
    }

    /* renamed from: d */
    public InterfaceC38072a m17807d() {
        return this.f15984h.mo17672a();
    }

    /* renamed from: e */
    public AbstractC5467h m17808e() {
        return this.f15992p;
    }

    /* renamed from: f */
    public int m17809f() {
        return this.f15982f;
    }

    /* renamed from: g */
    public List<InterfaceC38890n.a<?>> m17810g() {
        if (!this.f15988l) {
            this.f15988l = true;
            this.f15977a.clear();
            List listM17329i = this.f15979c.m17484i().m17329i(this.f15980d);
            int size = listM17329i.size();
            for (int i11 = 0; i11 < size; i11++) {
                InterfaceC38890n.a<?> aVarMo105579a = ((InterfaceC38890n) listM17329i.get(i11)).mo105579a(this.f15980d, this.f15981e, this.f15982f, this.f15985i);
                if (aVarMo105579a != null) {
                    this.f15977a.add(aVarMo105579a);
                }
            }
        }
        return this.f15977a;
    }

    /* renamed from: h */
    public <Data> C5480q<Data, ?, Transcode> m17811h(Class<Data> cls) {
        return this.f15979c.m17484i().m17328h(cls, this.f15983g, this.f15987k);
    }

    /* renamed from: i */
    public Class<?> m17812i() {
        return this.f15980d.getClass();
    }

    /* renamed from: j */
    public List<InterfaceC38890n<File, ?>> m17813j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f15979c.m17484i().m17329i(file);
    }

    /* renamed from: k */
    public C37615e m17814k() {
        return this.f15985i;
    }

    /* renamed from: l */
    public Priority m17815l() {
        return this.f15991o;
    }

    /* renamed from: m */
    public List<Class<?>> m17816m() {
        return this.f15979c.m17484i().m17330j(this.f15980d.getClass(), this.f15983g, this.f15987k);
    }

    /* renamed from: n */
    public <Z> InterfaceC37617g<Z> m17817n(InterfaceC5482s<Z> interfaceC5482s) {
        return this.f15979c.m17484i().m17331k(interfaceC5482s);
    }

    /* renamed from: o */
    public <T> InterfaceC5424e<T> m17818o(T t11) {
        return this.f15979c.m17484i().m17332l(t11);
    }

    /* renamed from: p */
    public InterfaceC37612b m17819p() {
        return this.f15990n;
    }

    /* renamed from: q */
    public <X> InterfaceC37611a<X> m17820q(X x11) throws Registry.NoSourceEncoderAvailableException {
        return this.f15979c.m17484i().m17333m(x11);
    }

    /* renamed from: r */
    public Class<?> m17821r() {
        return this.f15987k;
    }

    /* renamed from: s */
    public <Z> InterfaceC37618h<Z> m17822s(Class<Z> cls) {
        InterfaceC37618h<Z> interfaceC37618h = (InterfaceC37618h) this.f15986j.get(cls);
        if (interfaceC37618h == null) {
            Iterator<Map.Entry<Class<?>, InterfaceC37618h<?>>> it = this.f15986j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, InterfaceC37618h<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    interfaceC37618h = (InterfaceC37618h) next.getValue();
                    break;
                }
            }
        }
        if (interfaceC37618h != null) {
            return interfaceC37618h;
        }
        if (!this.f15986j.isEmpty() || !this.f15993q) {
            return C39397l.m160183c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* renamed from: t */
    public int m17823t() {
        return this.f15981e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public <R> void m17825v(C5409e c5409e, Object obj, InterfaceC37612b interfaceC37612b, int i11, int i12, AbstractC5467h abstractC5467h, Class<?> cls, Class<R> cls2, Priority priority, C37615e c37615e, Map<Class<?>, InterfaceC37618h<?>> map, boolean z11, boolean z12, DecodeJob.InterfaceC5438e interfaceC5438e) {
        this.f15979c = c5409e;
        this.f15980d = obj;
        this.f15990n = interfaceC37612b;
        this.f15981e = i11;
        this.f15982f = i12;
        this.f15992p = abstractC5467h;
        this.f15983g = cls;
        this.f15984h = interfaceC5438e;
        this.f15987k = cls2;
        this.f15991o = priority;
        this.f15985i = c37615e;
        this.f15986j = map;
        this.f15993q = z11;
        this.f15994r = z12;
    }

    /* renamed from: w */
    public boolean m17826w(InterfaceC5482s<?> interfaceC5482s) {
        return this.f15979c.m17484i().m17334n(interfaceC5482s);
    }

    /* renamed from: x */
    public boolean m17827x() {
        return this.f15994r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public boolean m17824u(Class<?> cls) {
        if (m17811h(cls) != null) {
            return true;
        }
        return false;
    }

    /* renamed from: y */
    public boolean m17828y(InterfaceC37612b interfaceC37612b) {
        List<InterfaceC38890n.a<?>> listM17810g = m17810g();
        int size = listM17810g.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (listM17810g.get(i11).f141841a.equals(interfaceC37612b)) {
                return true;
            }
        }
        return false;
    }
}
