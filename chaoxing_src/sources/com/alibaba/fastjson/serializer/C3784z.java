package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson2.JSONWriter;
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
import p772n0.C37826a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.serializer.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3784z implements InterfaceC3776r {

    /* renamed from: b */
    public static final C3784z f7488b = new C3784z();

    @Override // com.alibaba.fastjson.serializer.InterfaceC3776r
    /* renamed from: B */
    public void mo9857B(C3766h c3766h, Object obj, Object obj2, Type type, int i11) throws IOException {
        c3766h.f7469a.m9854u((String) obj);
    }

    /* renamed from: a */
    public static <T> T m9904a(C37826a c37826a) {
        return (T) c37826a.m155599j().mo10101e3();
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

    @Override // com.alibaba.fastjson.serializer.InterfaceC3776r, p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public /* synthetic */ void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        C3775q.m9893a(this, jSONWriter, obj, obj2, type, j11);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
    /* renamed from: d */
    public <T> T m9905d(C37826a c37826a, Type type, Object obj) {
        ?? r12 = (T) c37826a.m155599j().mo10101e3();
        if (type == StringBuffer.class) {
            return (T) new StringBuffer((String) r12);
        }
        if (type == StringBuilder.class) {
            return (T) new StringBuilder((String) r12);
        }
        return r12;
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
