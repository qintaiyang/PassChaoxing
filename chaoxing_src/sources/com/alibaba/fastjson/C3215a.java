package com.alibaba.fastjson;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.AbstractC3504k;
import com.alibaba.fastjson2.reader.C3475h3;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.function.Function;
import p233i1.C6011d;
import p233i1.InterfaceC6010c;
import p233i1.InterfaceC6012e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3215a implements InterfaceC6012e {

    /* renamed from: a */
    public final ObjectReaderProvider f5690a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson.a$a */
    public static class a implements InterfaceC3618u3 {
        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: p */
        public Object mo6476p(Collection collection) {
            return Collections.EMPTY_LIST;
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: A */
        public /* synthetic */ long mo6460A() {
            return C3475h3.m7565p(this);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: D */
        public /* synthetic */ Object mo6461D(JSONReader jSONReader, Type type, Object obj, long j9) {
            return C3475h3.m7567r(this, jSONReader, type, obj, j9);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: I */
        public /* synthetic */ Object mo6462I(long j9) {
            return C3475h3.m7553d(this, j9);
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

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: S */
        public /* synthetic */ Object mo6468S(JSONReader jSONReader, Type type, Object obj, long j9) {
            return C3475h3.m7566q(this, jSONReader, type, obj, j9);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: b */
        public /* synthetic */ long mo6469b() {
            return C3475h3.m7559j(this);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: e */
        public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
            if (jSONReader.mo6794X0()) {
                return jSONReader.mo6783T1(JSONObject.class);
            }
            if (jSONReader.mo6767L0()) {
                return jSONReader.mo6783T1(JSONArray.class);
            }
            throw new JSONException("read json error");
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

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: i */
        public /* synthetic */ Function mo6473i() {
            return C3475h3.m7558i(this);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: k */
        public /* synthetic */ AbstractC3504k mo6474k(long j9) {
            return C3475h3.m7560k(this, j9);
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: n */
        public /* synthetic */ AbstractC3504k mo6475n(long j9) {
            return C3475h3.m7562m(this, j9);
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
    }

    @Override // p233i1.InterfaceC6012e
    /* renamed from: c */
    public InterfaceC3618u3 mo6458c(ObjectReaderProvider objectReaderProvider, Type type) {
        if (type == AbstractC3221g.class) {
            return new a();
        }
        return null;
    }

    public C3215a(ObjectReaderProvider objectReaderProvider) {
        this.f5690a = objectReaderProvider;
    }

    @Override // p233i1.InterfaceC6012e
    /* renamed from: a */
    public /* synthetic */ ObjectReaderProvider mo6456a() {
        return C6011d.m20265c(this);
    }

    @Override // p233i1.InterfaceC6012e
    /* renamed from: b */
    public /* synthetic */ InterfaceC6010c mo6457b() {
        return C6011d.m20263a(this);
    }

    @Override // p233i1.InterfaceC6012e
    /* renamed from: d */
    public /* synthetic */ void mo6459d(ObjectReaderProvider objectReaderProvider) {
        C6011d.m20266d(this, objectReaderProvider);
    }
}
