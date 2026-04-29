package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.f9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3457f9 implements InterfaceC3618u3<Method> {

    /* renamed from: b */
    public static final long f6379b = C3753x.m7964a("declaringClass");

    /* renamed from: c */
    public static final long f6380c = C3753x.m7964a("name");

    /* renamed from: d */
    public static final long f6381d = C3753x.m7964a("parameterTypes");

    /* renamed from: c */
    public final Method m7527c(long j9, String str, String str2, List<String> list) {
        Class<?>[] clsArr;
        if ((j9 & JSONReader.Feature.SupportClassForName.mask) == 0) {
            throw new JSONException("ClassForName not support");
        }
        Class clsM7916n = C3745s0.m7916n(str2);
        if (list == null) {
            clsArr = new Class[0];
        } else {
            Class<?>[] clsArr2 = new Class[list.size()];
            for (int i9 = 0; i9 < list.size(); i9++) {
                clsArr2[i9] = C3745s0.m7916n(list.get(i9));
            }
            clsArr = clsArr2;
        }
        try {
            return clsM7916n.getDeclaredMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            throw new JSONException("method not found", e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Method mo6461D(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (!jSONReader.mo6837k1('[')) {
            throw new JSONException("not support input " + jSONReader.m6763J0());
        }
        String strMo6819e3 = jSONReader.mo6819e3();
        String strMo6819e32 = jSONReader.mo6819e3();
        List listMo6809b2 = jSONReader.mo6809b2(String.class);
        if (jSONReader.mo6837k1(']')) {
            jSONReader.mo6837k1(',');
            return m7527c(jSONReader.m6871t0().m6902j() | j9, strMo6819e32, strMo6819e3, listMo6809b2);
        }
        throw new JSONException("not support input " + jSONReader.m6763J0());
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: A */
    public /* synthetic */ long mo6460A() {
        return C3475h3.m7565p(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public /* synthetic */ Method mo6462I(long j9) {
        return C3475h3.m7553d(this, j9);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: L */
    public /* synthetic */ Method mo6464L() {
        return C3475h3.m7552c(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: O */
    public /* synthetic */ Method mo6465O(JSONReader jSONReader) {
        return C3475h3.m7569t(this, jSONReader);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: P */
    public /* synthetic */ Method mo6466P(JSONReader jSONReader, long j9) {
        return C3475h3.m7570u(this, jSONReader, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: Q */
    public /* synthetic */ String mo6467Q() {
        return C3475h3.m7564o(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: b */
    public /* synthetic */ long mo6469b() {
        return C3475h3.m7559j(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public /* synthetic */ Class<Method> mo6471f() {
        return C3475h3.m7563n(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: g */
    public /* synthetic */ Method mo6472g(Map map, JSONReader.Feature... featureArr) {
        return C3475h3.m7556g(this, map, featureArr);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Method mo6468S(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6859p3() == 3) {
            return m7527c(jSONReader.m6871t0().m6902j() | j9, jSONReader.mo6819e3(), jSONReader.mo6819e3(), jSONReader.mo6809b2(String.class));
        }
        throw new JSONException("not support input " + jSONReader.m6763J0());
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
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public Method mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        return mo6470e(jSONReader, type, obj, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public Method mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (!jSONReader.mo6864r1()) {
            if (jSONReader.m6811c1(j9)) {
                if (jSONReader.mo6780S0()) {
                    return mo6468S(jSONReader, type, obj, j9);
                }
                return mo6461D(jSONReader, type, obj, j9);
            }
            throw new JSONException("not support input " + jSONReader.m6763J0());
        }
        String strMo6819e3 = null;
        String strMo6819e32 = null;
        List listMo6809b2 = null;
        while (!jSONReader.mo6861q1()) {
            long jMo6854o2 = jSONReader.mo6854o2();
            if (jMo6854o2 == f6379b) {
                strMo6819e32 = jSONReader.mo6819e3();
            } else if (jMo6854o2 == f6380c) {
                strMo6819e3 = jSONReader.mo6819e3();
            } else if (jMo6854o2 == f6381d) {
                listMo6809b2 = jSONReader.mo6809b2(String.class);
            } else {
                jSONReader.mo6855o3();
            }
        }
        if (!jSONReader.mo6780S0()) {
            jSONReader.mo6837k1(',');
        }
        return m7527c(jSONReader.m6871t0().m6902j() | j9, strMo6819e3, strMo6819e32, listMo6809b2);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: n */
    public /* synthetic */ AbstractC3504k mo6475n(long j9) {
        return C3475h3.m7562m(this, j9);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: p */
    public /* synthetic */ Method mo6476p(Collection collection) {
        return C3475h3.m7554e(this, collection);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: q */
    public /* synthetic */ Method mo6477q(Map map) {
        return C3475h3.m7557h(this, map);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: r */
    public /* synthetic */ InterfaceC3618u3 mo6478r(ObjectReaderProvider objectReaderProvider, long j9) {
        return C3475h3.m7551b(this, objectReaderProvider, j9);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: s */
    public /* synthetic */ Method mo6479s(Map map, long j9) {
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
