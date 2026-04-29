package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4271s0;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0040o;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1035w1.AbstractC40927e;
import p1035w1.C40903b2;
import p1035w1.C40917c7;
import p1035w1.InterfaceC41010o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.serializer.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3781w {

    /* renamed from: d */
    public static final C3781w f7482d;

    /* renamed from: e */
    public static final C3781w f7483e;

    /* renamed from: a */
    public final boolean f7484a;

    /* renamed from: b */
    public PropertyNamingStrategy f7485b;

    /* renamed from: c */
    public C40917c7 f7486c;

    public C3781w() {
        this(new C40917c7());
    }

    /* renamed from: b */
    public void m9896b(Class<? extends Enum>... clsArr) {
        for (Class<? extends Enum> cls : clsArr) {
            m9902i(cls, m9897c(cls));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.serializer.w$a */
    public static final class a implements InterfaceC41010o2 {

        /* renamed from: b */
        public final InterfaceC3776r f7487b;

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: c */
        public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            try {
                this.f7487b.mo9857B(new C3766h(jSONWriter), obj, obj2, type, 0);
            } catch (IOException e11) {
                throw new JSONException("serializer write error", e11);
            }
        }

        public a(InterfaceC3776r interfaceC3776r) {
            this.f7487b = interfaceC3776r;
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: C */
        public /* synthetic */ void mo9777C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166015r(this, jSONWriter, obj, obj2, type, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: E */
        public /* synthetic */ AbstractC40927e mo9778E(String str) {
            return C40903b2.m166000c(this, str);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: F */
        public /* synthetic */ boolean mo9779F(JSONWriter jSONWriter) {
            return C40903b2.m166002e(this, jSONWriter);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: G */
        public /* synthetic */ boolean mo9780G(JSONWriter jSONWriter) {
            return C40903b2.m166013p(this, jSONWriter);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: H */
        public /* synthetic */ void mo9781H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166009l(this, jSONWriter, obj, obj2, type, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: J */
        public /* synthetic */ List mo9782J() {
            return C40903b2.m166001d(this);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: M */
        public /* synthetic */ void mo9783M(InterfaceC0047v interfaceC0047v) {
            C40903b2.m166004g(this, interfaceC0047v);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: N */
        public /* synthetic */ AbstractC40927e mo9784N(long j11) {
            return C40903b2.m165999b(this, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: R */
        public /* synthetic */ void mo9785R(InterfaceC0040o interfaceC0040o) {
            C40903b2.m166003f(this, interfaceC0040o);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: b */
        public /* synthetic */ long mo9786b() {
            return C40903b2.m165998a(this);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: h */
        public /* synthetic */ void mo9788h(InterfaceC0032g0 interfaceC0032g0) {
            C40903b2.m166007j(this, interfaceC0032g0);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: j */
        public /* synthetic */ void mo9789j(InterfaceC0050y interfaceC0050y) {
            C40903b2.m166006i(this, interfaceC0050y);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: l */
        public /* synthetic */ void mo9790l(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166014q(this, jSONWriter, obj);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: m */
        public /* synthetic */ void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166012o(this, jSONWriter, obj, obj2, type, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: o */
        public /* synthetic */ void mo9792o(InterfaceC0049x interfaceC0049x) {
            C40903b2.m166005h(this, interfaceC0049x);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: t */
        public /* synthetic */ void mo9793t(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166010m(this, jSONWriter, obj);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: y */
        public /* synthetic */ void mo9794y(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166008k(this, jSONWriter, obj);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: z */
        public /* synthetic */ void mo9795z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166011n(this, jSONWriter, obj, obj2, type, j11);
        }
    }

    static {
        C3781w c3781w = new C3781w((C40917c7) null);
        f7482d = c3781w;
        f7483e = c3781w;
    }

    public C3781w(C40917c7 c40917c7) {
        this.f7484a = false;
        this.f7486c = c40917c7;
    }

    /* renamed from: e */
    public static C3781w m9894e() {
        return f7482d;
    }

    /* renamed from: g */
    public C40917c7 m9900g() {
        C40917c7 c40917c7 = this.f7486c;
        return c40917c7 == null ? C3885l.m10615s() : c40917c7;
    }

    @Deprecated
    /* renamed from: h */
    public boolean m9901h(Object obj, Object obj2) {
        return m9902i((Type) obj, (InterfaceC3776r) obj2);
    }

    /* renamed from: i */
    public boolean m9902i(Type type, InterfaceC3776r interfaceC3776r) {
        C40917c7 c40917c7M10615s = this.f7486c;
        if (c40917c7M10615s == null) {
            c40917c7M10615s = C3885l.m10615s();
        }
        return c40917c7M10615s.m166032o(type, new a(interfaceC3776r)) == null;
    }

    /* renamed from: a */
    public void m9895a(Class<?> cls, InterfaceC3782x interfaceC3782x) {
        m9900g().m166026g(cls).mo9785R(interfaceC3782x);
    }

    /* renamed from: c */
    public final InterfaceC3776r m9897c(Class<?> cls) {
        return new C3767i(m9900g().m166024e().m166172w(cls));
    }

    /* renamed from: d */
    public final InterfaceC3776r m9898d(Type type) {
        InterfaceC41010o2 interfaceC41010o2M166027h = m9900g().m166027h(type, C4271s0.m11190f(type));
        if (interfaceC41010o2M166027h instanceof InterfaceC3776r) {
            return (InterfaceC3776r) interfaceC41010o2M166027h;
        }
        return new C3767i(interfaceC41010o2M166027h);
    }

    /* renamed from: f */
    public InterfaceC3776r m9899f(Class<?> cls) {
        InterfaceC41010o2 interfaceC41010o2M166026g = m9900g().m166026g(cls);
        if (interfaceC41010o2M166026g instanceof InterfaceC3776r) {
            return (InterfaceC3776r) interfaceC41010o2M166026g;
        }
        return new C3767i(interfaceC41010o2M166026g);
    }

    public C3781w(boolean z11) {
        this.f7484a = z11;
    }

    /* renamed from: j */
    public void m9903j(boolean z11) {
    }
}
