package com.alibaba.fastjson;

import a1.g0;
import a1.o;
import a1.v;
import a1.x;
import a1.y;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.List;
import p233i1.C6015h;
import p233i1.InterfaceC6014g;
import p233i1.InterfaceC6016i;
import p379w1.AbstractC7494e;
import p379w1.C7470b2;
import p379w1.C7484c7;
import p379w1.C7610s3;
import p379w1.InterfaceC7577o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3216b implements InterfaceC6016i {

    /* renamed from: a */
    public final C7484c7 f5691a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.b$a */
    public static class a implements InterfaceC7577o2 {

        /* renamed from: b */
        public static final a f5692b = new a();

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            if (obj == null) {
                jSONWriter.mo6995g2();
            } else {
                jSONWriter.mo7007k2(((InterfaceC3223i) obj).toJSONString());
            }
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
        public /* synthetic */ void mo6495M(v vVar) {
            C7470b2.m24948g(this, vVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: N */
        public /* synthetic */ AbstractC7494e mo6496N(long j9) {
            return C7470b2.m24943b(this, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: R */
        public /* synthetic */ void mo6497R(o oVar) {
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
        public /* synthetic */ void mo6501j(y yVar) {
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
        public /* synthetic */ void mo6504o(x xVar) {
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

    @Override // p233i1.InterfaceC6016i
    /* renamed from: d */
    public InterfaceC7577o2 mo6487d(Type type, Class cls) {
        if (cls == null || !InterfaceC3223i.class.isAssignableFrom(cls)) {
            return null;
        }
        return a.f5692b;
    }

    public C3216b(C7484c7 c7484c7) {
        this.f5691a = c7484c7;
    }

    @Override // p233i1.InterfaceC6016i
    /* renamed from: a */
    public /* synthetic */ C7484c7 mo6484a() {
        return C6015h.m20276d(this);
    }

    @Override // p233i1.InterfaceC6016i
    /* renamed from: b */
    public /* synthetic */ InterfaceC6014g mo6485b() {
        return C6015h.m20274b(this);
    }

    @Override // p233i1.InterfaceC6016i
    /* renamed from: c */
    public /* synthetic */ void mo6486c(C7484c7 c7484c7) {
        C6015h.m20277e(this, c7484c7);
    }

    @Override // p233i1.InterfaceC6016i
    /* renamed from: e */
    public /* synthetic */ boolean mo6488e(C7610s3 c7610s3, Class cls, List list) {
        return C6015h.m20273a(this, c7610s3, cls, list);
    }
}
