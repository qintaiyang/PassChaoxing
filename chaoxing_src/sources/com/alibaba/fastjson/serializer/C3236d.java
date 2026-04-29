package com.alibaba.fastjson.serializer;

import a1.g0;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC3504k;
import com.alibaba.fastjson2.reader.C3475h3;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import p282n0.C6256a;
import p292o0.C6305d;
import p292o0.InterfaceC6306e;
import p379w1.AbstractC7494e;
import p379w1.C7470b2;
import p379w1.InterfaceC7577o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.serializer.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3236d implements InterfaceC3251r, InterfaceC6306e {

    /* renamed from: b */
    public static final C3236d f5741b = new C3236d();

    @Override // com.alibaba.fastjson.serializer.InterfaceC3251r
    /* renamed from: B */
    public void mo6569B(C3241h c3241h, Object obj, Object obj2, Type type, int i9) throws IOException {
        JSONWriter jSONWriter = c3241h.f5742a.f5731b;
        InterfaceC7577o2 interfaceC7577o2M7079m = jSONWriter.m6983c0().m7079m(obj.getClass());
        interfaceC7577o2M7079m.mo6499c(jSONWriter, interfaceC7577o2M7079m, obj2, type, 0L);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: b */
    public long mo6498b() {
        return 0L;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: A */
    public /* synthetic */ long mo6460A() {
        return C3475h3.m7565p(this);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: C */
    public /* synthetic */ void mo6489C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        C7470b2.m24959r(this, jSONWriter, obj, obj2, type, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: D */
    public /* synthetic */ Object mo6461D(JSONReader jSONReader, Type type, Object obj, long j9) {
        return C3475h3.m7567r(this, jSONReader, type, obj, j9);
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

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public /* synthetic */ Object mo6462I(long j9) {
        return C3475h3.m7553d(this, j9);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: J */
    public /* synthetic */ List mo6494J() {
        return C7470b2.m24945d(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public /* synthetic */ Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        return C3475h3.m7568s(this, jSONReader, type, obj, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: L */
    public /* synthetic */ Object mo6464L() {
        return C3475h3.m7552c(this);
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

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: O */
    public /* synthetic */ Object mo6465O(JSONReader jSONReader) {
        return C3475h3.m7569t(this, jSONReader);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: P */
    public /* synthetic */ Object mo6466P(JSONReader jSONReader, long j9) {
        return C3475h3.m7570u(this, jSONReader, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: Q */
    public /* synthetic */ String mo6467Q() {
        return C3475h3.m7564o(this);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: R */
    public /* synthetic */ void mo6497R(a1.o oVar) {
        C7470b2.m24947f(this, oVar);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: S */
    public /* synthetic */ Object mo6468S(JSONReader jSONReader, Type type, Object obj, long j9) {
        return C3475h3.m7566q(this, jSONReader, type, obj, j9);
    }

    @Override // p292o0.InterfaceC6306e
    /* renamed from: a */
    public /* synthetic */ int mo6575a() {
        return C6305d.m21054a(this);
    }

    @Override // com.alibaba.fastjson.serializer.InterfaceC3251r, p379w1.InterfaceC7577o2
    /* renamed from: c */
    public /* synthetic */ void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        C3250q.m6609a(this, jSONWriter, obj, obj2, type, j9);
    }

    @Override // p292o0.InterfaceC6306e
    /* renamed from: d */
    public Object mo6576d(C6256a c6256a, Type type, Object obj) {
        JSONReader jSONReaderMo20814d = c6256a.m20798i().mo20814d();
        return jSONReaderMo20814d.m6871t0().m6904l(type).mo6470e(jSONReaderMo20814d, type, obj, 0L);
    }

    @Override // p292o0.InterfaceC6306e, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public /* synthetic */ Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        return C6305d.m21055b(this, jSONReader, type, obj, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public /* synthetic */ Class mo6471f() {
        return C3475h3.m7563n(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: g */
    public /* synthetic */ Object mo6472g(Map map, JSONReader.Feature... featureArr) {
        return C3475h3.m7556g(this, map, featureArr);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: h */
    public /* synthetic */ void mo6500h(g0 g0Var) {
        C7470b2.m24951j(this, g0Var);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: i */
    public /* synthetic */ Function mo6473i() {
        return C3475h3.m7558i(this);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: j */
    public /* synthetic */ void mo6501j(a1.y yVar) {
        C7470b2.m24950i(this, yVar);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public /* synthetic */ AbstractC3504k mo6474k(long j9) {
        return C3475h3.m7560k(this, j9);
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

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: n */
    public /* synthetic */ AbstractC3504k mo6475n(long j9) {
        return C3475h3.m7562m(this, j9);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: o */
    public /* synthetic */ void mo6504o(a1.x xVar) {
        C7470b2.m24949h(this, xVar);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: p */
    public /* synthetic */ Object mo6476p(Collection collection) {
        return C3475h3.m7554e(this, collection);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: q */
    public /* synthetic */ Object mo6477q(Map map) {
        return C3475h3.m7557h(this, map);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: r */
    public /* synthetic */ InterfaceC3618u3 mo6478r(ObjectReaderProvider objectReaderProvider, long j9) {
        return C3475h3.m7551b(this, objectReaderProvider, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: s */
    public /* synthetic */ Object mo6479s(Map map, long j9) {
        return C3475h3.m7555f(this, map, j9);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: t */
    public /* synthetic */ void mo6505t(JSONWriter jSONWriter, Object obj) {
        C7470b2.m24954m(this, jSONWriter, obj);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: u */
    public /* synthetic */ AbstractC3504k mo6480u(String str) {
        return C3475h3.m7561l(this, str);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: v */
    public /* synthetic */ boolean mo6481v(Object obj, String str, long j9, long j10) {
        return C3475h3.m7572w(this, obj, str, j9, j10);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: w */
    public /* synthetic */ InterfaceC3618u3 mo6482w(JSONReader.C3311b c3311b, long j9) {
        return C3475h3.m7550a(this, c3311b, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: x */
    public /* synthetic */ boolean mo6483x(Object obj, String str, long j9, int i9) {
        return C3475h3.m7571v(this, obj, str, j9, i9);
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
