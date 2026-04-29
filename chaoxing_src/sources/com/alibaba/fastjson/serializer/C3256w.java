package com.alibaba.fastjson.serializer;

import a1.g0;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3745s0;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import p379w1.AbstractC7494e;
import p379w1.C7470b2;
import p379w1.C7484c7;
import p379w1.InterfaceC7577o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.serializer.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3256w {

    /* renamed from: d */
    public static final C3256w f5755d;

    /* renamed from: e */
    public static final C3256w f5756e;

    /* renamed from: a */
    public final boolean f5757a;

    /* renamed from: b */
    public PropertyNamingStrategy f5758b;

    /* renamed from: c */
    public C7484c7 f5759c;

    public C3256w() {
        this(new C7484c7());
    }

    /* renamed from: b */
    public void m6612b(Class<? extends Enum>... clsArr) {
        for (Class<? extends Enum> cls : clsArr) {
            m6618i(cls, m6613c(cls));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.serializer.w$a */
    public static final class a implements InterfaceC7577o2 {

        /* renamed from: b */
        public final InterfaceC3251r f5760b;

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            try {
                this.f5760b.mo6569B(new C3241h(jSONWriter), obj, obj2, type, 0);
            } catch (IOException e10) {
                throw new JSONException("serializer write error", e10);
            }
        }

        public a(InterfaceC3251r interfaceC3251r) {
            this.f5760b = interfaceC3251r;
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: C */
        public /* synthetic */ void mo6489C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24959r(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: E */
        public /* synthetic */ AbstractC7494e mo6490E(String str) {
            return C7470b2.m24944c(this, str);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: F */
        public /* synthetic */ boolean mo6491F(JSONWriter jSONWriter) {
            return C7470b2.m24946e(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: G */
        public /* synthetic */ boolean mo6492G(JSONWriter jSONWriter) {
            return C7470b2.m24957p(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: H */
        public /* synthetic */ void mo6493H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24953l(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: J */
        public /* synthetic */ List mo6494J() {
            return C7470b2.m24945d(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: M */
        public /* synthetic */ void mo6495M(a1.v vVar) {
            C7470b2.m24948g(this, vVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: N */
        public /* synthetic */ AbstractC7494e mo6496N(long j9) {
            return C7470b2.m24943b(this, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: R */
        public /* synthetic */ void mo6497R(a1.o oVar) {
            C7470b2.m24947f(this, oVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: b */
        public /* synthetic */ long mo6498b() {
            return C7470b2.m24942a(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: h */
        public /* synthetic */ void mo6500h(g0 g0Var) {
            C7470b2.m24951j(this, g0Var);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: j */
        public /* synthetic */ void mo6501j(a1.y yVar) {
            C7470b2.m24950i(this, yVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: l */
        public /* synthetic */ void mo6502l(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24958q(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: m */
        public /* synthetic */ void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24956o(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: o */
        public /* synthetic */ void mo6504o(a1.x xVar) {
            C7470b2.m24949h(this, xVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: t */
        public /* synthetic */ void mo6505t(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24954m(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: y */
        public /* synthetic */ void mo6506y(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24952k(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: z */
        public /* synthetic */ void mo6507z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24955n(this, jSONWriter, obj, obj2, type, j9);
        }
    }

    static {
        C3256w c3256w = new C3256w((C7484c7) null);
        f5755d = c3256w;
        f5756e = c3256w;
    }

    public C3256w(C7484c7 c7484c7) {
        this.f5757a = false;
        this.f5759c = c7484c7;
    }

    /* renamed from: e */
    public static C3256w m6610e() {
        return f5755d;
    }

    /* renamed from: g */
    public C7484c7 m6616g() {
        C7484c7 c7484c7 = this.f5759c;
        return c7484c7 == null ? C3359l.m7333s() : c7484c7;
    }

    @Deprecated
    /* renamed from: h */
    public boolean m6617h(Object obj, Object obj2) {
        return m6618i((Type) obj, (InterfaceC3251r) obj2);
    }

    /* renamed from: i */
    public boolean m6618i(Type type, InterfaceC3251r interfaceC3251r) {
        C7484c7 c7484c7M7333s = this.f5759c;
        if (c7484c7M7333s == null) {
            c7484c7M7333s = C3359l.m7333s();
        }
        return c7484c7M7333s.m24976o(type, new a(interfaceC3251r)) == null;
    }

    /* renamed from: a */
    public void m6611a(Class<?> cls, InterfaceC3257x interfaceC3257x) {
        m6616g().m24970g(cls).mo6497R(interfaceC3257x);
    }

    /* renamed from: c */
    public final InterfaceC3251r m6613c(Class<?> cls) {
        return new C3242i(m6616g().m24968e().m25116w(cls));
    }

    /* renamed from: d */
    public final InterfaceC3251r m6614d(Type type) {
        InterfaceC7577o2 interfaceC7577o2M24971h = m6616g().m24971h(type, C3745s0.m7908f(type));
        if (interfaceC7577o2M24971h instanceof InterfaceC3251r) {
            return (InterfaceC3251r) interfaceC7577o2M24971h;
        }
        return new C3242i(interfaceC7577o2M24971h);
    }

    /* renamed from: f */
    public InterfaceC3251r m6615f(Class<?> cls) {
        InterfaceC7577o2 interfaceC7577o2M24970g = m6616g().m24970g(cls);
        if (interfaceC7577o2M24970g instanceof InterfaceC3251r) {
            return (InterfaceC3251r) interfaceC7577o2M24970g;
        }
        return new C3242i(interfaceC7577o2M24970g);
    }

    public C3256w(boolean z9) {
        this.f5757a = z9;
    }

    /* renamed from: j */
    public void m6619j(boolean z9) {
    }
}
