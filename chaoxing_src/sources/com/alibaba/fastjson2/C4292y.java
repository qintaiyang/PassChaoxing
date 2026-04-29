package com.alibaba.fastjson2;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC4030k;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import java.util.function.BiFunction;
import p1035w1.AbstractC40927e;
import p1035w1.InterfaceC41010o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4292y implements C3885l.a {

    /* renamed from: a */
    public static final C4292y f8988a = new C4292y();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.y$a */
    public static class a extends JSONPath.C3795e0 {

        /* renamed from: e */
        public final Class f8989e;

        /* renamed from: f */
        public final AbstractC4030k f8990f;

        /* renamed from: g */
        public final AbstractC40927e f8991g;

        @Override // com.alibaba.fastjson2.JSONPath.C3795e0, com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: c */
        public void mo9972c(JSONPath.C3792d c3792d) {
            AbstractC40927e abstractC40927e = this.f8991g;
            if (abstractC40927e == null) {
                throw new UnsupportedOperationException();
            }
            JSONPath.C3792d c3792d2 = c3792d.f7526b;
            Object obj = c3792d2 == null ? c3792d.f7530f : c3792d2.f7531g;
            if (obj == null) {
                return;
            }
            c3792d.f7531g = abstractC40927e.mo165991a(obj);
        }

        public a(Class cls, InterfaceC4144u3 interfaceC4144u3, AbstractC4030k abstractC4030k, InterfaceC41010o2 interfaceC41010o2, AbstractC40927e abstractC40927e, String str, long j11) {
            super(str, j11);
            this.f8989e = cls;
            this.f8990f = abstractC4030k;
            this.f8991g = abstractC40927e;
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3795e0, com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo9971a(JSONReader jSONReader, JSONPath.C3792d c3792d) {
            super.mo9971a(jSONReader, c3792d);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3795e0, com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo9979b(JSONPath.C3792d c3792d) {
            return super.mo9979b(c3792d);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3795e0, com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: d */
        public /* bridge */ /* synthetic */ boolean mo9973d(JSONPath.C3792d c3792d) {
            return super.mo9973d(c3792d);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3795e0, com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: e */
        public /* bridge */ /* synthetic */ void mo9974e(JSONPath.C3792d c3792d, Object obj) {
            super.mo9974e(c3792d, obj);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3795e0, com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: f */
        public /* bridge */ /* synthetic */ void mo9975f(JSONPath.C3792d c3792d, BiFunction biFunction) {
            super.mo9975f(c3792d, biFunction);
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: g */
        public /* bridge */ /* synthetic */ void mo9982g(JSONPath.C3792d c3792d, int i11) {
            super.mo9982g(c3792d, i11);
        }

        @Override // com.alibaba.fastjson2.JSONPath.AbstractC3813n0
        /* renamed from: h */
        public /* bridge */ /* synthetic */ void mo9983h(JSONPath.C3792d c3792d, long j11) {
            super.mo9983h(c3792d, j11);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3795e0
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.y$b */
    public static class b extends JSONPath {

        /* renamed from: m */
        public final Class f8992m;

        /* renamed from: n */
        public final InterfaceC4144u3 f8993n;

        /* renamed from: o */
        public final AbstractC4030k f8994o;

        /* renamed from: p */
        public final InterfaceC41010o2 f8995p;

        /* renamed from: q */
        public final AbstractC40927e f8996q;

        public b(String str, Class cls, InterfaceC4144u3 interfaceC4144u3, AbstractC4030k abstractC4030k, InterfaceC41010o2 interfaceC41010o2, AbstractC40927e abstractC40927e) {
            super(str, new JSONPath.Feature[0]);
            this.f8992m = cls;
            this.f8993n = interfaceC4144u3;
            this.f8994o = abstractC4030k;
            this.f8995p = interfaceC41010o2;
            this.f8996q = abstractC40927e;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: z */
        public boolean mo9969z() {
            return true;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: I */
        public boolean mo9946I(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: L */
        public void mo9947L(Object obj, Object obj2) {
            AbstractC4030k abstractC4030k = this.f8994o;
            if (abstractC4030k == null) {
                throw new UnsupportedOperationException();
            }
            abstractC4030k.mo10691i(obj, obj2);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: M */
        public void mo9948M(Object obj, Object obj2, JSONReader.Feature... featureArr) {
            AbstractC4030k abstractC4030k = this.f8994o;
            if (abstractC4030k == null) {
                throw new UnsupportedOperationException();
            }
            abstractC4030k.mo10691i(obj, obj2);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: P */
        public void mo9949P(Object obj, BiFunction biFunction) {
            AbstractC40927e abstractC40927e = this.f8996q;
            if (abstractC40927e == null) {
                throw new UnsupportedOperationException();
            }
            Object objMo165991a = abstractC40927e.mo165991a(obj);
            Object objApply = biFunction.apply(obj, objMo165991a);
            if (objApply == objMo165991a) {
                return;
            }
            AbstractC4030k abstractC4030k = this.f8994o;
            if (abstractC4030k == null) {
                throw new UnsupportedOperationException();
            }
            abstractC4030k.mo10691i(obj, objApply);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: R */
        public void mo9951R(Object obj, int i11) {
            AbstractC4030k abstractC4030k = this.f8994o;
            if (abstractC4030k == null) {
                throw new UnsupportedOperationException();
            }
            abstractC4030k.mo10689e(obj, i11);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: S */
        public void mo9952S(Object obj, long j11) {
            AbstractC4030k abstractC4030k = this.f8994o;
            if (abstractC4030k == null) {
                throw new UnsupportedOperationException();
            }
            abstractC4030k.mo10690h(obj, j11);
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: f */
        public boolean mo9956f(Object obj) {
            AbstractC40927e abstractC40927e = this.f8996q;
            return (abstractC40927e == null || abstractC40927e.mo165991a(obj) == null) ? false : true;
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: h */
        public Object mo9957h(Object obj) {
            AbstractC40927e abstractC40927e = this.f8996q;
            if (abstractC40927e != null) {
                return abstractC40927e.mo165991a(obj);
            }
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: l */
        public Object mo9958l(JSONReader jSONReader) {
            throw new UnsupportedOperationException();
        }

        @Override // com.alibaba.fastjson2.JSONPath
        /* renamed from: t */
        public String mo9964t(JSONReader jSONReader) {
            throw new UnsupportedOperationException();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.y$c */
    public static class c extends JSONPath.C3829v0 {

        /* renamed from: p */
        public final a f8997p;

        /* renamed from: q */
        public final a f8998q;

        public c(String str, a aVar, a aVar2) {
            super(str, aVar, aVar2, new JSONPath.Feature[0]);
            this.f8997p = aVar;
            this.f8998q = aVar2;
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3829v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: L */
        public void mo9947L(Object obj, Object obj2) {
            Object objMo165991a = this.f8997p.f8991g.mo165991a(obj);
            if (objMo165991a == null) {
                return;
            }
            this.f8998q.f8990f.mo10691i(objMo165991a, obj2);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3829v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: P */
        public void mo9949P(Object obj, BiFunction biFunction) {
            Object objMo165991a;
            Object objApply;
            Object objMo165991a2 = this.f8997p.f8991g.mo165991a(obj);
            if (objMo165991a2 == null || (objApply = biFunction.apply(objMo165991a2, objMo165991a)) == (objMo165991a = this.f8998q.f8991g.mo165991a(objMo165991a2))) {
                return;
            }
            AbstractC4030k abstractC4030k = this.f8998q.f8990f;
            if (abstractC4030k == null) {
                throw new UnsupportedOperationException();
            }
            abstractC4030k.mo10691i(objMo165991a2, objApply);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3829v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: R */
        public void mo9951R(Object obj, int i11) {
            Object objMo165991a = this.f8997p.f8991g.mo165991a(obj);
            if (objMo165991a == null) {
                return;
            }
            this.f8998q.f8990f.mo10689e(objMo165991a, i11);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3829v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: S */
        public void mo9952S(Object obj, long j11) {
            Object objMo165991a = this.f8997p.f8991g.mo165991a(obj);
            if (objMo165991a == null) {
                return;
            }
            this.f8998q.f8990f.mo10690h(objMo165991a, j11);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3829v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: h */
        public Object mo9957h(Object obj) {
            Object objMo165991a = this.f8997p.f8991g.mo165991a(obj);
            if (objMo165991a == null) {
                return null;
            }
            return this.f8998q.f8991g.mo165991a(objMo165991a);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3829v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: I */
        public /* bridge */ /* synthetic */ boolean mo9946I(Object obj) {
            return super.mo9946I(obj);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3829v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: M */
        public /* bridge */ /* synthetic */ void mo9948M(Object obj, Object obj2, JSONReader.Feature[] featureArr) {
            super.mo9948M(obj, obj2, featureArr);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3829v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: f */
        public /* bridge */ /* synthetic */ boolean mo9956f(Object obj) {
            return super.mo9956f(obj);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3829v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: l */
        public /* bridge */ /* synthetic */ Object mo9958l(JSONReader jSONReader) {
            return super.mo9958l(jSONReader);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3829v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: t */
        public /* bridge */ /* synthetic */ String mo9964t(JSONReader jSONReader) {
            return super.mo9964t(jSONReader);
        }

        @Override // com.alibaba.fastjson2.JSONPath.C3829v0, com.alibaba.fastjson2.JSONPath
        /* renamed from: z */
        public /* bridge */ /* synthetic */ boolean mo9969z() {
            return super.mo9969z();
        }
    }

    @Override // com.alibaba.fastjson2.C3885l.a
    /* renamed from: a */
    public JSONPath mo10623a(Class cls, JSONPath jSONPath) {
        if (jSONPath instanceof JSONPath.C3819q0) {
            return m11289c(cls, (JSONPath.C3819q0) jSONPath);
        }
        if (!(jSONPath instanceof JSONPath.C3829v0)) {
            return jSONPath;
        }
        JSONPath.C3829v0 c3829v0 = (JSONPath.C3829v0) jSONPath;
        JSONPath.AbstractC3813n0 abstractC3813n0M11288b = m11288b(cls, jSONPath, c3829v0.f7608m, null);
        JSONPath.AbstractC3813n0 abstractC3813n0M11288b2 = m11288b(cls, jSONPath, c3829v0.f7609n, abstractC3813n0M11288b);
        return (abstractC3813n0M11288b == c3829v0.f7608m && abstractC3813n0M11288b2 == c3829v0.f7609n) ? jSONPath : ((abstractC3813n0M11288b instanceof a) && (abstractC3813n0M11288b2 instanceof a)) ? new c(c3829v0.f7501c, (a) abstractC3813n0M11288b, (a) abstractC3813n0M11288b2) : new JSONPath.C3829v0(c3829v0.f7501c, abstractC3813n0M11288b, abstractC3813n0M11288b2, new JSONPath.Feature[0]);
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
    public JSONPath.AbstractC3813n0 m11288b(Class cls, JSONPath jSONPath, JSONPath.AbstractC3813n0 abstractC3813n0, JSONPath.AbstractC3813n0 abstractC3813n02) {
        InterfaceC4144u3 interfaceC4144u3;
        AbstractC4030k abstractC4030k;
        InterfaceC4144u3 interfaceC4144u3M10186l;
        InterfaceC41010o2 interfaceC41010o2;
        AbstractC40927e abstractC40927e;
        InterfaceC41010o2 interfaceC41010o2M10361m;
        if (!(abstractC3813n0 instanceof JSONPath.C3795e0)) {
            return abstractC3813n0;
        }
        JSONPath.C3795e0 c3795e0 = (JSONPath.C3795e0) abstractC3813n0;
        String str = c3795e0.f7549a;
        JSONReader.C3837b c3837bM9966w = jSONPath.m9966w();
        JSONWriter.C3839a c3839aM9967x = jSONPath.m9967x();
        if (abstractC3813n02 == null) {
            interfaceC4144u3M10186l = c3837bM9966w.m10186l(cls);
        } else {
            if (!(abstractC3813n02 instanceof a) || (abstractC4030k = ((a) abstractC3813n02).f8990f) == null) {
                interfaceC4144u3 = null;
                AbstractC4030k abstractC4030kMo9768u = interfaceC4144u3 == null ? interfaceC4144u3.mo9768u(str) : null;
                if (abstractC3813n02 != null) {
                    interfaceC41010o2M10361m = c3839aM9967x.m10361m(cls);
                } else {
                    if (!(abstractC3813n02 instanceof a) || (abstractC40927e = ((a) abstractC3813n02).f8991g) == null) {
                        interfaceC41010o2 = null;
                        return new a(cls, interfaceC4144u3, abstractC4030kMo9768u, interfaceC41010o2, interfaceC41010o2 != null ? interfaceC41010o2.mo9778E(str) : null, str, c3795e0.f7550b);
                    }
                    interfaceC41010o2M10361m = c3839aM9967x.m10361m(abstractC40927e.f148902c);
                }
                interfaceC41010o2 = interfaceC41010o2M10361m;
                return new a(cls, interfaceC4144u3, abstractC4030kMo9768u, interfaceC41010o2, interfaceC41010o2 != null ? interfaceC41010o2.mo9778E(str) : null, str, c3795e0.f7550b);
            }
            interfaceC4144u3M10186l = c3837bM9966w.m10186l(abstractC4030k.f8272d);
        }
        interfaceC4144u3 = interfaceC4144u3M10186l;
        if (interfaceC4144u3 == null) {
        }
        if (abstractC3813n02 != null) {
        }
        interfaceC41010o2 = interfaceC41010o2M10361m;
        return new a(cls, interfaceC4144u3, abstractC4030kMo9768u, interfaceC41010o2, interfaceC41010o2 != null ? interfaceC41010o2.mo9778E(str) : null, str, c3795e0.f7550b);
    }

    /* renamed from: c */
    public JSONPath m11289c(Class cls, JSONPath.C3819q0 c3819q0) {
        String str = c3819q0.f7591n;
        InterfaceC4144u3 interfaceC4144u3M10186l = c3819q0.m9966w().m10186l(cls);
        AbstractC4030k abstractC4030kMo9768u = interfaceC4144u3M10186l.mo9768u(str);
        InterfaceC41010o2 interfaceC41010o2M10361m = c3819q0.m9967x().m10361m(cls);
        return new b(c3819q0.f7501c, cls, interfaceC4144u3M10186l, abstractC4030kMo9768u, interfaceC41010o2M10361m, interfaceC41010o2M10361m.mo9778E(str));
    }
}
