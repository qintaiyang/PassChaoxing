package com.alibaba.fastjson;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.AbstractC4030k;
import com.alibaba.fastjson2.reader.C4001h3;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.function.Function;
import p642i1.C33755d;
import p642i1.InterfaceC33754c;
import p642i1.InterfaceC33756e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3740a implements InterfaceC33756e {

    /* renamed from: a */
    public final ObjectReaderProvider f7417a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.a$a */
    public static class a implements InterfaceC4144u3 {
        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: p */
        public Object mo9764p(Collection collection) {
            return Collections.EMPTY_LIST;
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: A */
        public /* synthetic */ long mo9748A() {
            return C4001h3.m10847p(this);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: D */
        public /* synthetic */ Object mo9749D(JSONReader jSONReader, Type type, Object obj, long j11) {
            return C4001h3.m10849r(this, jSONReader, type, obj, j11);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: I */
        public /* synthetic */ Object mo9750I(long j11) {
            return C4001h3.m10835d(this, j11);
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

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: S */
        public /* synthetic */ Object mo9756S(JSONReader jSONReader, Type type, Object obj, long j11) {
            return C4001h3.m10848q(this, jSONReader, type, obj, j11);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: b */
        public /* synthetic */ long mo9757b() {
            return C4001h3.m10841j(this);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: e */
        public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
            if (jSONReader.mo10076X0()) {
                return jSONReader.mo10065T1(JSONObject.class);
            }
            if (jSONReader.mo10049L0()) {
                return jSONReader.mo10065T1(JSONArray.class);
            }
            throw new JSONException("read json error");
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

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: i */
        public /* synthetic */ Function mo9761i() {
            return C4001h3.m10840i(this);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: k */
        public /* synthetic */ AbstractC4030k mo9762k(long j11) {
            return C4001h3.m10842k(this, j11);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: n */
        public /* synthetic */ AbstractC4030k mo9763n(long j11) {
            return C4001h3.m10844m(this, j11);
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
    }

    @Override // p642i1.InterfaceC33756e
    /* renamed from: c */
    public InterfaceC4144u3 mo9746c(ObjectReaderProvider objectReaderProvider, Type type) {
        if (type == AbstractC3746g.class) {
            return new a();
        }
        return null;
    }

    public C3740a(ObjectReaderProvider objectReaderProvider) {
        this.f7417a = objectReaderProvider;
    }

    @Override // p642i1.InterfaceC33756e
    /* renamed from: a */
    public /* synthetic */ ObjectReaderProvider mo9744a() {
        return C33755d.m136703c(this);
    }

    @Override // p642i1.InterfaceC33756e
    /* renamed from: b */
    public /* synthetic */ InterfaceC33754c mo9745b() {
        return C33755d.m136701a(this);
    }

    @Override // p642i1.InterfaceC33756e
    /* renamed from: d */
    public /* synthetic */ void mo9747d(ObjectReaderProvider objectReaderProvider) {
        C33755d.m136704d(this, objectReaderProvider);
    }
}
