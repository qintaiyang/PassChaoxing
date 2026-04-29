package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.f9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3983f9 implements InterfaceC4144u3<Method> {

    /* renamed from: b */
    public static final long f8106b = C4279x.m11246a("declaringClass");

    /* renamed from: c */
    public static final long f8107c = C4279x.m11246a("name");

    /* renamed from: d */
    public static final long f8108d = C4279x.m11246a("parameterTypes");

    /* renamed from: c */
    public final Method m10809c(long j11, String str, String str2, List<String> list) {
        Class<?>[] clsArr;
        if ((j11 & JSONReader.Feature.SupportClassForName.mask) == 0) {
            throw new JSONException("ClassForName not support");
        }
        Class clsM11198n = C4271s0.m11198n(str2);
        if (list == null) {
            clsArr = new Class[0];
        } else {
            Class<?>[] clsArr2 = new Class[list.size()];
            for (int i11 = 0; i11 < list.size(); i11++) {
                clsArr2[i11] = C4271s0.m11198n(list.get(i11));
            }
            clsArr = clsArr2;
        }
        try {
            return clsM11198n.getDeclaredMethod(str, clsArr);
        } catch (NoSuchMethodException e11) {
            throw new JSONException("method not found", e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Method mo9749D(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (!jSONReader.mo10119k1('[')) {
            throw new JSONException("not support input " + jSONReader.m10045J0());
        }
        String strMo10101e3 = jSONReader.mo10101e3();
        String strMo10101e32 = jSONReader.mo10101e3();
        List listMo10091b2 = jSONReader.mo10091b2(String.class);
        if (jSONReader.mo10119k1(']')) {
            jSONReader.mo10119k1(',');
            return m10809c(jSONReader.m10153t0().m10184j() | j11, strMo10101e32, strMo10101e3, listMo10091b2);
        }
        throw new JSONException("not support input " + jSONReader.m10045J0());
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: A */
    public /* synthetic */ long mo9748A() {
        return C4001h3.m10847p(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public /* synthetic */ Method mo9750I(long j11) {
        return C4001h3.m10835d(this, j11);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: L */
    public /* synthetic */ Method mo9752L() {
        return C4001h3.m10834c(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: O */
    public /* synthetic */ Method mo9753O(JSONReader jSONReader) {
        return C4001h3.m10851t(this, jSONReader);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: P */
    public /* synthetic */ Method mo9754P(JSONReader jSONReader, long j11) {
        return C4001h3.m10852u(this, jSONReader, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: Q */
    public /* synthetic */ String mo9755Q() {
        return C4001h3.m10846o(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: b */
    public /* synthetic */ long mo9757b() {
        return C4001h3.m10841j(this);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public /* synthetic */ Class<Method> mo9759f() {
        return C4001h3.m10845n(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: g */
    public /* synthetic */ Method mo9760g(Map map, JSONReader.Feature... featureArr) {
        return C4001h3.m10838g(this, map, featureArr);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Method mo9756S(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10141p3() == 3) {
            return m10809c(jSONReader.m10153t0().m10184j() | j11, jSONReader.mo10101e3(), jSONReader.mo10101e3(), jSONReader.mo10091b2(String.class));
        }
        throw new JSONException("not support input " + jSONReader.m10045J0());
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
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public Method mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        return mo9758e(jSONReader, type, obj, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public Method mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (!jSONReader.mo10146r1()) {
            if (jSONReader.m10093c1(j11)) {
                if (jSONReader.mo10062S0()) {
                    return mo9756S(jSONReader, type, obj, j11);
                }
                return mo9749D(jSONReader, type, obj, j11);
            }
            throw new JSONException("not support input " + jSONReader.m10045J0());
        }
        String strMo10101e3 = null;
        String strMo10101e32 = null;
        List listMo10091b2 = null;
        while (!jSONReader.mo10143q1()) {
            long jMo10136o2 = jSONReader.mo10136o2();
            if (jMo10136o2 == f8106b) {
                strMo10101e32 = jSONReader.mo10101e3();
            } else if (jMo10136o2 == f8107c) {
                strMo10101e3 = jSONReader.mo10101e3();
            } else if (jMo10136o2 == f8108d) {
                listMo10091b2 = jSONReader.mo10091b2(String.class);
            } else {
                jSONReader.mo10137o3();
            }
        }
        if (!jSONReader.mo10062S0()) {
            jSONReader.mo10119k1(',');
        }
        return m10809c(jSONReader.m10153t0().m10184j() | j11, strMo10101e3, strMo10101e32, listMo10091b2);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: n */
    public /* synthetic */ AbstractC4030k mo9763n(long j11) {
        return C4001h3.m10844m(this, j11);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: p */
    public /* synthetic */ Method mo9764p(Collection collection) {
        return C4001h3.m10836e(this, collection);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: q */
    public /* synthetic */ Method mo9765q(Map map) {
        return C4001h3.m10839h(this, map);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: r */
    public /* synthetic */ InterfaceC4144u3 mo9766r(ObjectReaderProvider objectReaderProvider, long j11) {
        return C4001h3.m10833b(this, objectReaderProvider, j11);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.reflect.Method] */
    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: s */
    public /* synthetic */ Method mo9767s(Map map, long j11) {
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
