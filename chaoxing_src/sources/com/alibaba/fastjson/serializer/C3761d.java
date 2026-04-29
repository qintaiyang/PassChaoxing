package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC4030k;
import com.alibaba.fastjson2.reader.C4001h3;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0040o;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1035w1.AbstractC40927e;
import p1035w1.C40903b2;
import p1035w1.InterfaceC41010o2;
import p772n0.C37826a;
import p797o0.C38036d;
import p797o0.InterfaceC38037e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.serializer.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3761d implements InterfaceC3776r, InterfaceC38037e {

    /* renamed from: b */
    public static final C3761d f7468b = new C3761d();

    @Override // com.alibaba.fastjson.serializer.InterfaceC3776r
    /* renamed from: B */
    public void mo9857B(C3766h c3766h, Object obj, Object obj2, Type type, int i11) throws IOException {
        JSONWriter jSONWriter = c3766h.f7469a.f7458b;
        InterfaceC41010o2 interfaceC41010o2M10361m = jSONWriter.m10265c0().m10361m(obj.getClass());
        interfaceC41010o2M10361m.mo9787c(jSONWriter, interfaceC41010o2M10361m, obj2, type, 0L);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: b */
    public long mo9786b() {
        return 0L;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: A */
    public /* synthetic */ long mo9748A() {
        return C4001h3.m10847p(this);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: C */
    public /* synthetic */ void mo9777C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        C40903b2.m166015r(this, jSONWriter, obj, obj2, type, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: D */
    public /* synthetic */ Object mo9749D(JSONReader jSONReader, Type type, Object obj, long j11) {
        return C4001h3.m10849r(this, jSONReader, type, obj, j11);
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

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public /* synthetic */ Object mo9750I(long j11) {
        return C4001h3.m10835d(this, j11);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: J */
    public /* synthetic */ List mo9782J() {
        return C40903b2.m166001d(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public /* synthetic */ Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        return C4001h3.m10850s(this, jSONReader, type, obj, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: L */
    public /* synthetic */ Object mo9752L() {
        return C4001h3.m10834c(this);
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

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: O */
    public /* synthetic */ Object mo9753O(JSONReader jSONReader) {
        return C4001h3.m10851t(this, jSONReader);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: P */
    public /* synthetic */ Object mo9754P(JSONReader jSONReader, long j11) {
        return C4001h3.m10852u(this, jSONReader, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: Q */
    public /* synthetic */ String mo9755Q() {
        return C4001h3.m10846o(this);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: R */
    public /* synthetic */ void mo9785R(InterfaceC0040o interfaceC0040o) {
        C40903b2.m166003f(this, interfaceC0040o);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: S */
    public /* synthetic */ Object mo9756S(JSONReader jSONReader, Type type, Object obj, long j11) {
        return C4001h3.m10848q(this, jSONReader, type, obj, j11);
    }

    @Override // p797o0.InterfaceC38037e
    /* renamed from: a */
    public /* synthetic */ int mo9862a() {
        return C38036d.m156703a(this);
    }

    @Override // com.alibaba.fastjson.serializer.InterfaceC3776r, p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public /* synthetic */ void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        C3775q.m9893a(this, jSONWriter, obj, obj2, type, j11);
    }

    @Override // p797o0.InterfaceC38037e
    /* renamed from: d */
    public Object mo9863d(C37826a c37826a, Type type, Object obj) {
        JSONReader jSONReaderMo155613d = c37826a.m155597i().mo155613d();
        return jSONReaderMo155613d.m10153t0().m10186l(type).mo9758e(jSONReaderMo155613d, type, obj, 0L);
    }

    @Override // p797o0.InterfaceC38037e, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public /* synthetic */ Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        return C38036d.m156704b(this, jSONReader, type, obj, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public /* synthetic */ Class mo9759f() {
        return C4001h3.m10845n(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: g */
    public /* synthetic */ Object mo9760g(Map map, JSONReader.Feature... featureArr) {
        return C4001h3.m10838g(this, map, featureArr);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: h */
    public /* synthetic */ void mo9788h(InterfaceC0032g0 interfaceC0032g0) {
        C40903b2.m166007j(this, interfaceC0032g0);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: i */
    public /* synthetic */ Function mo9761i() {
        return C4001h3.m10840i(this);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: j */
    public /* synthetic */ void mo9789j(InterfaceC0050y interfaceC0050y) {
        C40903b2.m166006i(this, interfaceC0050y);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public /* synthetic */ AbstractC4030k mo9762k(long j11) {
        return C4001h3.m10842k(this, j11);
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

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: n */
    public /* synthetic */ AbstractC4030k mo9763n(long j11) {
        return C4001h3.m10844m(this, j11);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: o */
    public /* synthetic */ void mo9792o(InterfaceC0049x interfaceC0049x) {
        C40903b2.m166005h(this, interfaceC0049x);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public /* synthetic */ Object mo9764p(Collection collection) {
        return C4001h3.m10836e(this, collection);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: q */
    public /* synthetic */ Object mo9765q(Map map) {
        return C4001h3.m10839h(this, map);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: r */
    public /* synthetic */ InterfaceC4144u3 mo9766r(ObjectReaderProvider objectReaderProvider, long j11) {
        return C4001h3.m10833b(this, objectReaderProvider, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: s */
    public /* synthetic */ Object mo9767s(Map map, long j11) {
        return C4001h3.m10837f(this, map, j11);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: t */
    public /* synthetic */ void mo9793t(JSONWriter jSONWriter, Object obj) {
        C40903b2.m166010m(this, jSONWriter, obj);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: u */
    public /* synthetic */ AbstractC4030k mo9768u(String str) {
        return C4001h3.m10843l(this, str);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: v */
    public /* synthetic */ boolean mo9769v(Object obj, String str, long j11, long j12) {
        return C4001h3.m10854w(this, obj, str, j11, j12);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: w */
    public /* synthetic */ InterfaceC4144u3 mo9770w(JSONReader.C3837b c3837b, long j11) {
        return C4001h3.m10832a(this, c3837b, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: x */
    public /* synthetic */ boolean mo9771x(Object obj, String str, long j11, int i11) {
        return C4001h3.m10853v(this, obj, str, j11, i11);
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
