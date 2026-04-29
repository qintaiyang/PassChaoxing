package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.a7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3395a7 implements InterfaceC3618u3 {

    /* renamed from: b */
    public final Type f6253b;

    /* renamed from: c */
    public final Class f6254c;

    /* renamed from: d */
    public final Type f6255d;

    /* renamed from: e */
    public final Class<?> f6256e;

    /* renamed from: f */
    public InterfaceC3618u3 f6257f;

    /* renamed from: g */
    public final String f6258g;

    /* renamed from: h */
    public final long f6259h;

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public AbstractC3504k mo6474k(long j9) {
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public Object mo6462I(long j9) {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (jSONReader.mo6834j1(InterfaceC3351j.a.f6096c) && jSONReader.mo6826g3() != this.f6259h) {
            throw new JSONException("not support input typeName " + jSONReader.mo6751D0());
        }
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 > 0 && this.f6257f == null) {
            this.f6257f = jSONReader.m6871t0().m6904l(this.f6255d);
        }
        Object objNewInstance = Array.newInstance(this.f6256e, iMo6859p3);
        int i9 = 0;
        while (i9 < iMo6859p3) {
            JSONReader jSONReader2 = jSONReader;
            Array.set(objNewInstance, i9, this.f6257f.mo6463K(jSONReader2, this.f6255d, null, 0L));
            i9++;
            jSONReader = jSONReader2;
        }
        return objNewInstance;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Object objMo6819e3;
        if (this.f6257f == null) {
            this.f6257f = jSONReader.m6871t0().m6904l(this.f6255d);
        }
        if (jSONReader.mo6780S0()) {
            return mo6463K(jSONReader, type, obj, 0L);
        }
        JSONReader jSONReader2 = jSONReader;
        if (jSONReader2.mo6875u2()) {
            return null;
        }
        char cM6844m0 = jSONReader2.m6844m0();
        if (cM6844m0 == '\"') {
            if (jSONReader2.mo6819e3().isEmpty()) {
                return null;
            }
            throw new JSONException(jSONReader2.m6763J0());
        }
        ArrayList arrayList = new ArrayList();
        if (cM6844m0 != '[') {
            throw new JSONException(jSONReader2.m6763J0());
        }
        jSONReader2.mo6824g1();
        while (!jSONReader2.mo6837k1(']')) {
            JSONReader jSONReader3 = jSONReader2;
            InterfaceC3618u3 interfaceC3618u3 = this.f6257f;
            if (interfaceC3618u3 != null) {
                objMo6819e3 = interfaceC3618u3.mo6470e(jSONReader3, this.f6255d, null, 0L);
                jSONReader2 = jSONReader3;
            } else {
                jSONReader2 = jSONReader3;
                if (this.f6255d != String.class) {
                    throw new JSONException(jSONReader2.mo6765K0("TODO : " + this.f6255d));
                }
                objMo6819e3 = jSONReader2.mo6819e3();
            }
            arrayList.add(objMo6819e3);
            jSONReader2.mo6837k1(',');
        }
        jSONReader2.mo6837k1(',');
        Object objNewInstance = Array.newInstance(this.f6256e, arrayList.size());
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            Array.set(objNewInstance, i9, arrayList.get(i9));
        }
        return objNewInstance;
    }

    public C3395a7(GenericArrayType genericArrayType) {
        this.f6253b = genericArrayType;
        this.f6254c = C3745s0.m7908f(genericArrayType);
        Type genericComponentType = genericArrayType.getGenericComponentType();
        this.f6255d = genericComponentType;
        Class<?> clsM7913k = C3745s0.m7913k(genericComponentType);
        this.f6256e = clsM7913k;
        String str = "[" + C3745s0.m7914l(clsM7913k);
        this.f6258g = str;
        this.f6259h = C3753x.m7964a(str);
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
    /* renamed from: n */
    public /* synthetic */ AbstractC3504k mo6475n(long j9) {
        return C3475h3.m7562m(this, j9);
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
