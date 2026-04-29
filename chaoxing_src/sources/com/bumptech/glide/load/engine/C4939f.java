package com.bumptech.glide.load.engine;

import com.bumptech.glide.C4883e;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.data.InterfaceC4898e;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p275m3.C6226e;
import p275m3.InterfaceC6222a;
import p275m3.InterfaceC6223b;
import p275m3.InterfaceC6228g;
import p275m3.InterfaceC6229h;
import p295o3.InterfaceC6315a;
import p310p3.InterfaceC6599n;
import p330r3.C6756l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4939f<Transcode> {

    /* renamed from: a */
    public final List<InterfaceC6599n.a<?>> f14250a = new ArrayList();

    /* renamed from: b */
    public final List<InterfaceC6223b> f14251b = new ArrayList();

    /* renamed from: c */
    public C4883e f14252c;

    /* renamed from: d */
    public Object f14253d;

    /* renamed from: e */
    public int f14254e;

    /* renamed from: f */
    public int f14255f;

    /* renamed from: g */
    public Class<?> f14256g;

    /* renamed from: h */
    public DecodeJob.InterfaceC4912e f14257h;

    /* renamed from: i */
    public C6226e f14258i;

    /* renamed from: j */
    public Map<Class<?>, InterfaceC6229h<?>> f14259j;

    /* renamed from: k */
    public Class<Transcode> f14260k;

    /* renamed from: l */
    public boolean f14261l;

    /* renamed from: m */
    public boolean f14262m;

    /* renamed from: n */
    public InterfaceC6223b f14263n;

    /* renamed from: o */
    public Priority f14264o;

    /* renamed from: p */
    public AbstractC4941h f14265p;

    /* renamed from: q */
    public boolean f14266q;

    /* renamed from: r */
    public boolean f14267r;

    /* renamed from: a */
    public void m14534a() {
        this.f14252c = null;
        this.f14253d = null;
        this.f14263n = null;
        this.f14256g = null;
        this.f14260k = null;
        this.f14258i = null;
        this.f14264o = null;
        this.f14259j = null;
        this.f14265p = null;
        this.f14250a.clear();
        this.f14261l = false;
        this.f14251b.clear();
        this.f14262m = false;
    }

    /* renamed from: b */
    public InterfaceC4918b m14535b() {
        return this.f14252c.m14207b();
    }

    /* renamed from: c */
    public List<InterfaceC6223b> m14536c() {
        if (!this.f14262m) {
            this.f14262m = true;
            this.f14251b.clear();
            List<InterfaceC6599n.a<?>> listM14540g = m14540g();
            int size = listM14540g.size();
            for (int i9 = 0; i9 < size; i9++) {
                InterfaceC6599n.a<?> aVar = listM14540g.get(i9);
                if (!this.f14251b.contains(aVar.f19941a)) {
                    this.f14251b.add(aVar.f19941a);
                }
                for (int i10 = 0; i10 < aVar.f19942b.size(); i10++) {
                    if (!this.f14251b.contains(aVar.f19942b.get(i10))) {
                        this.f14251b.add(aVar.f19942b.get(i10));
                    }
                }
            }
        }
        return this.f14251b;
    }

    /* renamed from: d */
    public InterfaceC6315a m14537d() {
        return this.f14257h.mo14402a();
    }

    /* renamed from: e */
    public AbstractC4941h m14538e() {
        return this.f14265p;
    }

    /* renamed from: f */
    public int m14539f() {
        return this.f14255f;
    }

    /* renamed from: g */
    public List<InterfaceC6599n.a<?>> m14540g() {
        if (!this.f14261l) {
            this.f14261l = true;
            this.f14250a.clear();
            List listM14059i = this.f14252c.m14214i().m14059i(this.f14253d);
            int size = listM14059i.size();
            for (int i9 = 0; i9 < size; i9++) {
                InterfaceC6599n.a<?> aVarMo21645a = ((InterfaceC6599n) listM14059i.get(i9)).mo21645a(this.f14253d, this.f14254e, this.f14255f, this.f14258i);
                if (aVarMo21645a != null) {
                    this.f14250a.add(aVarMo21645a);
                }
            }
        }
        return this.f14250a;
    }

    /* renamed from: h */
    public <Data> C4954q<Data, ?, Transcode> m14541h(Class<Data> cls) {
        return this.f14252c.m14214i().m14058h(cls, this.f14256g, this.f14260k);
    }

    /* renamed from: i */
    public Class<?> m14542i() {
        return this.f14253d.getClass();
    }

    /* renamed from: j */
    public List<InterfaceC6599n<File, ?>> m14543j(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f14252c.m14214i().m14059i(file);
    }

    /* renamed from: k */
    public C6226e m14544k() {
        return this.f14258i;
    }

    /* renamed from: l */
    public Priority m14545l() {
        return this.f14264o;
    }

    /* renamed from: m */
    public List<Class<?>> m14546m() {
        return this.f14252c.m14214i().m14060j(this.f14253d.getClass(), this.f14256g, this.f14260k);
    }

    /* renamed from: n */
    public <Z> InterfaceC6228g<Z> m14547n(InterfaceC4956s<Z> interfaceC4956s) {
        return this.f14252c.m14214i().m14061k(interfaceC4956s);
    }

    /* renamed from: o */
    public <T> InterfaceC4898e<T> m14548o(T t9) {
        return this.f14252c.m14214i().m14062l(t9);
    }

    /* renamed from: p */
    public InterfaceC6223b m14549p() {
        return this.f14263n;
    }

    /* renamed from: q */
    public <X> InterfaceC6222a<X> m14550q(X x9) throws Registry.NoSourceEncoderAvailableException {
        return this.f14252c.m14214i().m14063m(x9);
    }

    /* renamed from: r */
    public Class<?> m14551r() {
        return this.f14260k;
    }

    /* renamed from: s */
    public <Z> InterfaceC6229h<Z> m14552s(Class<Z> cls) {
        InterfaceC6229h<Z> interfaceC6229h = (InterfaceC6229h) this.f14259j.get(cls);
        if (interfaceC6229h == null) {
            Iterator<Map.Entry<Class<?>, InterfaceC6229h<?>>> it = this.f14259j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, InterfaceC6229h<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    interfaceC6229h = (InterfaceC6229h) next.getValue();
                    break;
                }
            }
        }
        if (interfaceC6229h != null) {
            return interfaceC6229h;
        }
        if (!this.f14259j.isEmpty() || !this.f14266q) {
            return C6756l.m22188c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* renamed from: t */
    public int m14553t() {
        return this.f14254e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public <R> void m14555v(C4883e c4883e, Object obj, InterfaceC6223b interfaceC6223b, int i9, int i10, AbstractC4941h abstractC4941h, Class<?> cls, Class<R> cls2, Priority priority, C6226e c6226e, Map<Class<?>, InterfaceC6229h<?>> map, boolean z9, boolean z10, DecodeJob.InterfaceC4912e interfaceC4912e) {
        this.f14252c = c4883e;
        this.f14253d = obj;
        this.f14263n = interfaceC6223b;
        this.f14254e = i9;
        this.f14255f = i10;
        this.f14265p = abstractC4941h;
        this.f14256g = cls;
        this.f14257h = interfaceC4912e;
        this.f14260k = cls2;
        this.f14264o = priority;
        this.f14258i = c6226e;
        this.f14259j = map;
        this.f14266q = z9;
        this.f14267r = z10;
    }

    /* renamed from: w */
    public boolean m14556w(InterfaceC4956s<?> interfaceC4956s) {
        return this.f14252c.m14214i().m14064n(interfaceC4956s);
    }

    /* renamed from: x */
    public boolean m14557x() {
        return this.f14267r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u */
    public boolean m14554u(Class<?> cls) {
        if (m14541h(cls) != null) {
            return true;
        }
        return false;
    }

    /* renamed from: y */
    public boolean m14558y(InterfaceC6223b interfaceC6223b) {
        List<InterfaceC6599n.a<?>> listM14540g = m14540g();
        int size = listM14540g.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (listM14540g.get(i9).f19941a.equals(interfaceC6223b)) {
                return true;
            }
        }
        return false;
    }
}
