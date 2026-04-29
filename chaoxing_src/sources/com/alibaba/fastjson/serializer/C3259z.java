package com.alibaba.fastjson.serializer;

import a1.g0;
import com.alibaba.fastjson2.JSONWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;
import p282n0.C6256a;
import p379w1.AbstractC7494e;
import p379w1.C7470b2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.serializer.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3259z implements InterfaceC3251r {

    /* renamed from: b */
    public static final C3259z f5761b = new C3259z();

    @Override // com.alibaba.fastjson.serializer.InterfaceC3251r
    /* renamed from: B */
    public void mo6569B(C3241h c3241h, Object obj, Object obj2, Type type, int i9) throws IOException {
        c3241h.f5742a.m6566u((String) obj);
    }

    /* renamed from: a */
    public static <T> T m6622a(C6256a c6256a) {
        return (T) c6256a.m20800j().mo6819e3();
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

    @Override // com.alibaba.fastjson.serializer.InterfaceC3251r, p379w1.InterfaceC7577o2
    /* renamed from: c */
    public /* synthetic */ void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        C3250q.m6609a(this, jSONWriter, obj, obj2, type, j9);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
    /* renamed from: d */
    public <T> T m6623d(C6256a c6256a, Type type, Object obj) {
        ?? r12 = (T) c6256a.m20800j().mo6819e3();
        if (type == StringBuffer.class) {
            return (T) new StringBuffer((String) r12);
        }
        if (type == StringBuilder.class) {
            return (T) new StringBuilder((String) r12);
        }
        return r12;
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
