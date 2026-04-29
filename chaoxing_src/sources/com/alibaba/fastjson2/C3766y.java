package com.alibaba.fastjson2;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC3504k;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import java.util.function.BiFunction;
import p379w1.AbstractC7494e;
import p379w1.InterfaceC7577o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3766y implements C3359l.a {

    /* renamed from: a */
    public static final C3766y f7261a = new C3766y();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.y$a */
    public static class a extends JSONPath.C3270e0 {

        /* renamed from: e */
        public final Class f7262e;

        /* renamed from: f */
        public final AbstractC3504k f7263f;

        /* renamed from: g */
        public final AbstractC7494e f7264g;

        @Override // com.alibaba.fastjson2.JSONPath.C3270e0, com.alibaba.fastjson2.JSONPath.AbstractC3288n0
        /* renamed from: c */
        public void mo6690c(JSONPath.C3267d c3267d) {
            AbstractC7494e abstractC7494e = this.f7264g;
            if (abstractC7494e == null) {
                throw new UnsupportedOperationException();
            }
            JSONPath.C3267d c3267d2 = c3267d.f5799b;
            Object obj = c3267d2 == null ? c3267d.f5803f : c3267d2.f5804g;
            if (obj == null) {
                return;
            }
            c3267d.f5804g = abstractC7494e.mo24935a(obj);
        }

        public a(Class cls, InterfaceC3618u3 interfaceC3618u3, AbstractC3504k abstractC3504k, InterfaceC7577o2 interfaceC7577o2, AbstractC7494e abstractC7494e, String str, long j9) {
            super(str, j9);
            this.f7262e = cls;
            this.f7263f = abstractC3504k;
            this.f7264g = abstractC7494e;
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3270e0, com.alibaba.fastjson2.JSONPath.AbstractC3288n0
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo6689a(JSONReader jSONReader, JSONPath.C3267d c3267d) {
            super.mo6689a(jSONReader, c3267d);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3270e0, com.alibaba.fastjson2.JSONPath.AbstractC3288n0
        /* renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo6697b(JSONPath.C3267d c3267d) {
            return super.mo6697b(c3267d);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3270e0, com.alibaba.fastjson2.JSONPath.AbstractC3288n0
        /* renamed from: d */
        public /* bridge */ /* synthetic */ boolean mo6691d(JSONPath.C3267d c3267d) {
            return super.mo6691d(c3267d);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3270e0, com.alibaba.fastjson2.JSONPath.AbstractC3288n0
        /* renamed from: e */
        public /* bridge */ /* synthetic */ void mo6692e(JSONPath.C3267d c3267d, Object obj) {
            super.mo6692e(c3267d, obj);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3270e0, com.alibaba.fastjson2.JSONPath.AbstractC3288n0
        /* renamed from: f */
        public /* bridge */ /* synthetic */ void mo6693f(JSONPath.C3267d c3267d, BiFunction biFunction) {
            super.mo6693f(c3267d, biFunction);
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3288n0
        /* renamed from: g */
        public /* bridge */ /* synthetic */ void mo6700g(JSONPath.C3267d c3267d, int i9) {
            super.mo6700g(c3267d, i9);
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3288n0
        /* renamed from: h */
        public /* bridge */ /* synthetic */ void mo6701h(JSONPath.C3267d c3267d, long j9) {
            super.mo6701h(c3267d, j9);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3270e0
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.y$b */
    public static class b extends JSONPath {

        /* renamed from: m */
        public final Class f7265m;

        /* renamed from: n */
        public final InterfaceC3618u3 f7266n;

        /* renamed from: o */
        public final AbstractC3504k f7267o;

        /* renamed from: p */
        public final InterfaceC7577o2 f7268p;

        /* renamed from: q */
        public final AbstractC7494e f7269q;

        public b(String str, Class cls, InterfaceC3618u3 interfaceC3618u3, AbstractC3504k abstractC3504k, InterfaceC7577o2 interfaceC7577o2, AbstractC7494e abstractC7494e) {
            super(str, new JSONPath.Feature[0]);
            this.f7265m = cls;
            this.f7266n = interfaceC3618u3;
            this.f7267o = abstractC3504k;
            this.f7268p = interfaceC7577o2;
            this.f7269q = abstractC7494e;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: z */
        public boolean mo6687z() {
            return true;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: I */
        public boolean mo6664I(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: L */
        public void mo6665L(Object obj, Object obj2) {
            AbstractC3504k abstractC3504k = this.f7267o;
            if (abstractC3504k == null) {
                throw new UnsupportedOperationException();
            }
            abstractC3504k.mo7409i(obj, obj2);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: M */
        public void mo6666M(Object obj, Object obj2, JSONReader.Feature... featureArr) {
            AbstractC3504k abstractC3504k = this.f7267o;
            if (abstractC3504k == null) {
                throw new UnsupportedOperationException();
            }
            abstractC3504k.mo7409i(obj, obj2);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: P */
        public void mo6667P(Object obj, BiFunction biFunction) {
            AbstractC7494e abstractC7494e = this.f7269q;
            if (abstractC7494e == null) {
                throw new UnsupportedOperationException();
            }
            Object objMo24935a = abstractC7494e.mo24935a(obj);
            Object objApply = biFunction.apply(obj, objMo24935a);
            if (objApply == objMo24935a) {
                return;
            }
            AbstractC3504k abstractC3504k = this.f7267o;
            if (abstractC3504k == null) {
                throw new UnsupportedOperationException();
            }
            abstractC3504k.mo7409i(obj, objApply);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: R */
        public void mo6669R(Object obj, int i9) {
            AbstractC3504k abstractC3504k = this.f7267o;
            if (abstractC3504k == null) {
                throw new UnsupportedOperationException();
            }
            abstractC3504k.mo7407e(obj, i9);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: S */
        public void mo6670S(Object obj, long j9) {
            AbstractC3504k abstractC3504k = this.f7267o;
            if (abstractC3504k == null) {
                throw new UnsupportedOperationException();
            }
            abstractC3504k.mo7408h(obj, j9);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: f */
        public boolean mo6674f(Object obj) {
            AbstractC7494e abstractC7494e = this.f7269q;
            return (abstractC7494e == null || abstractC7494e.mo24935a(obj) == null) ? false : true;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: h */
        public Object mo6675h(Object obj) {
            AbstractC7494e abstractC7494e = this.f7269q;
            if (abstractC7494e != null) {
                return abstractC7494e.mo24935a(obj);
            }
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: l */
        public Object mo6676l(JSONReader jSONReader) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: t */
        public String mo6682t(JSONReader jSONReader) {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.y$c */
    public static class c extends JSONPath.C3304v0 {

        /* renamed from: p */
        public final a f7270p;

        /* renamed from: q */
        public final a f7271q;

        public c(String str, a aVar, a aVar2) {
            super(str, aVar, aVar2, new JSONPath.Feature[0]);
            this.f7270p = aVar;
            this.f7271q = aVar2;
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3304v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: L */
        public void mo6665L(Object obj, Object obj2) {
            Object objMo24935a = this.f7270p.f7264g.mo24935a(obj);
            if (objMo24935a == null) {
                return;
            }
            this.f7271q.f7263f.mo7409i(objMo24935a, obj2);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3304v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: P */
        public void mo6667P(Object obj, BiFunction biFunction) {
            Object objMo24935a;
            Object objApply;
            Object objMo24935a2 = this.f7270p.f7264g.mo24935a(obj);
            if (objMo24935a2 == null || (objApply = biFunction.apply(objMo24935a2, objMo24935a)) == (objMo24935a = this.f7271q.f7264g.mo24935a(objMo24935a2))) {
                return;
            }
            AbstractC3504k abstractC3504k = this.f7271q.f7263f;
            if (abstractC3504k == null) {
                throw new UnsupportedOperationException();
            }
            abstractC3504k.mo7409i(objMo24935a2, objApply);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3304v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: R */
        public void mo6669R(Object obj, int i9) {
            Object objMo24935a = this.f7270p.f7264g.mo24935a(obj);
            if (objMo24935a == null) {
                return;
            }
            this.f7271q.f7263f.mo7407e(objMo24935a, i9);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3304v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: S */
        public void mo6670S(Object obj, long j9) {
            Object objMo24935a = this.f7270p.f7264g.mo24935a(obj);
            if (objMo24935a == null) {
                return;
            }
            this.f7271q.f7263f.mo7408h(objMo24935a, j9);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3304v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: h */
        public Object mo6675h(Object obj) {
            Object objMo24935a = this.f7270p.f7264g.mo24935a(obj);
            if (objMo24935a == null) {
                return null;
            }
            return this.f7271q.f7264g.mo24935a(objMo24935a);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3304v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: I */
        public /* bridge */ /* synthetic */ boolean mo6664I(Object obj) {
            return super.mo6664I(obj);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3304v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: M */
        public /* bridge */ /* synthetic */ void mo6666M(Object obj, Object obj2, JSONReader.Feature[] featureArr) {
            super.mo6666M(obj, obj2, featureArr);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3304v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: f */
        public /* bridge */ /* synthetic */ boolean mo6674f(Object obj) {
            return super.mo6674f(obj);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3304v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: l */
        public /* bridge */ /* synthetic */ Object mo6676l(JSONReader jSONReader) {
            return super.mo6676l(jSONReader);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3304v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: t */
        public /* bridge */ /* synthetic */ String mo6682t(JSONReader jSONReader) {
            return super.mo6682t(jSONReader);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3304v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: z */
        public /* bridge */ /* synthetic */ boolean mo6687z() {
            return super.mo6687z();
        }
    }

    @Override // com.alibaba.fastjson2.C3359l.a
    /* renamed from: a */
    public JSONPath mo7341a(Class cls, JSONPath jSONPath) {
        if (jSONPath instanceof JSONPath.C3294q0) {
            return m8007c(cls, (JSONPath.C3294q0) jSONPath);
        }
        if (!(jSONPath instanceof JSONPath.C3304v0)) {
            return jSONPath;
        }
        JSONPath.C3304v0 c3304v0 = (JSONPath.C3304v0) jSONPath;
        JSONPath.AbstractC3288n0 abstractC3288n0M8006b = m8006b(cls, jSONPath, c3304v0.f5881m, null);
        JSONPath.AbstractC3288n0 abstractC3288n0M8006b2 = m8006b(cls, jSONPath, c3304v0.f5882n, abstractC3288n0M8006b);
        return (abstractC3288n0M8006b == c3304v0.f5881m && abstractC3288n0M8006b2 == c3304v0.f5882n) ? jSONPath : ((abstractC3288n0M8006b instanceof a) && (abstractC3288n0M8006b2 instanceof a)) ? new c(c3304v0.f5774c, (a) abstractC3288n0M8006b, (a) abstractC3288n0M8006b2) : new JSONPath.C3304v0(c3304v0.f5774c, abstractC3288n0M8006b, abstractC3288n0M8006b2, new JSONPath.Feature[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONPath.AbstractC3288n0 m8006b(Class cls, JSONPath jSONPath, JSONPath.AbstractC3288n0 abstractC3288n0, JSONPath.AbstractC3288n0 abstractC3288n02) {
        InterfaceC3618u3 interfaceC3618u3;
        AbstractC3504k abstractC3504k;
        InterfaceC3618u3 interfaceC3618u3M6904l;
        InterfaceC7577o2 interfaceC7577o2;
        AbstractC7494e abstractC7494e;
        InterfaceC7577o2 interfaceC7577o2M7079m;
        if (!(abstractC3288n0 instanceof JSONPath.C3270e0)) {
            return abstractC3288n0;
        }
        JSONPath.C3270e0 c3270e0 = (JSONPath.C3270e0) abstractC3288n0;
        String str = c3270e0.f5822a;
        JSONReader.C3311b c3311bM6684w = jSONPath.m6684w();
        JSONWriter.C3313a c3313aM6685x = jSONPath.m6685x();
        if (abstractC3288n02 == null) {
            interfaceC3618u3M6904l = c3311bM6684w.m6904l(cls);
        } else {
            if (!(abstractC3288n02 instanceof a) || (abstractC3504k = ((a) abstractC3288n02).f7263f) == null) {
                interfaceC3618u3 = null;
                AbstractC3504k abstractC3504kMo6480u = interfaceC3618u3 == null ? interfaceC3618u3.mo6480u(str) : null;
                if (abstractC3288n02 != null) {
                    interfaceC7577o2M7079m = c3313aM6685x.m7079m(cls);
                } else {
                    if (!(abstractC3288n02 instanceof a) || (abstractC7494e = ((a) abstractC3288n02).f7264g) == null) {
                        interfaceC7577o2 = null;
                        return new a(cls, interfaceC3618u3, abstractC3504kMo6480u, interfaceC7577o2, interfaceC7577o2 != null ? interfaceC7577o2.mo6490E(str) : null, str, c3270e0.f5823b);
                    }
                    interfaceC7577o2M7079m = c3313aM6685x.m7079m(abstractC7494e.f23245c);
                }
                interfaceC7577o2 = interfaceC7577o2M7079m;
                return new a(cls, interfaceC3618u3, abstractC3504kMo6480u, interfaceC7577o2, interfaceC7577o2 != null ? interfaceC7577o2.mo6490E(str) : null, str, c3270e0.f5823b);
            }
            interfaceC3618u3M6904l = c3311bM6684w.m6904l(abstractC3504k.f6545d);
        }
        interfaceC3618u3 = interfaceC3618u3M6904l;
        if (interfaceC3618u3 == null) {
        }
        if (abstractC3288n02 != null) {
        }
        interfaceC7577o2 = interfaceC7577o2M7079m;
        return new a(cls, interfaceC3618u3, abstractC3504kMo6480u, interfaceC7577o2, interfaceC7577o2 != null ? interfaceC7577o2.mo6490E(str) : null, str, c3270e0.f5823b);
    }

    /* renamed from: c */
    public JSONPath m8007c(Class cls, JSONPath.C3294q0 c3294q0) {
        String str = c3294q0.f5864n;
        InterfaceC3618u3 interfaceC3618u3M6904l = c3294q0.m6684w().m6904l(cls);
        AbstractC3504k abstractC3504kMo6480u = interfaceC3618u3M6904l.mo6480u(str);
        InterfaceC7577o2 interfaceC7577o2M7079m = c3294q0.m6685x().m7079m(cls);
        return new b(c3294q0.f5774c, cls, interfaceC3618u3M6904l, abstractC3504kMo6480u, interfaceC7577o2M7079m, interfaceC7577o2M7079m.mo6490E(str));
    }
}
