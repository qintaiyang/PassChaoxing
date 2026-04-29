package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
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
public class C3921a7 implements InterfaceC4144u3 {

    /* renamed from: b */
    public final Type f7980b;

    /* renamed from: c */
    public final Class f7981c;

    /* renamed from: d */
    public final Type f7982d;

    /* renamed from: e */
    public final Class<?> f7983e;

    /* renamed from: f */
    public InterfaceC4144u3 f7984f;

    /* renamed from: g */
    public final String f7985g;

    /* renamed from: h */
    public final long f7986h;

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public AbstractC4030k mo9762k(long j11) {
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public Object mo9750I(long j11) {
        throw new UnsupportedOperationException();
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (jSONReader.mo10116j1(InterfaceC3877j.a.f7823c) && jSONReader.mo10108g3() != this.f7986h) {
            throw new JSONException("not support input typeName " + jSONReader.mo10033D0());
        }
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 > 0 && this.f7984f == null) {
            this.f7984f = jSONReader.m10153t0().m10186l(this.f7982d);
        }
        Object objNewInstance = Array.newInstance(this.f7983e, iMo10141p3);
        int i11 = 0;
        while (i11 < iMo10141p3) {
            JSONReader jSONReader2 = jSONReader;
            Array.set(objNewInstance, i11, this.f7984f.mo9751K(jSONReader2, this.f7982d, null, 0L));
            i11++;
            jSONReader = jSONReader2;
        }
        return objNewInstance;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Object objMo10101e3;
        if (this.f7984f == null) {
            this.f7984f = jSONReader.m10153t0().m10186l(this.f7982d);
        }
        if (jSONReader.mo10062S0()) {
            return mo9751K(jSONReader, type, obj, 0L);
        }
        JSONReader jSONReader2 = jSONReader;
        if (jSONReader2.mo10157u2()) {
            return null;
        }
        char cM10126m0 = jSONReader2.m10126m0();
        if (cM10126m0 == '\"') {
            if (jSONReader2.mo10101e3().isEmpty()) {
                return null;
            }
            throw new JSONException(jSONReader2.m10045J0());
        }
        ArrayList arrayList = new ArrayList();
        if (cM10126m0 != '[') {
            throw new JSONException(jSONReader2.m10045J0());
        }
        jSONReader2.mo10106g1();
        while (!jSONReader2.mo10119k1(']')) {
            JSONReader jSONReader3 = jSONReader2;
            InterfaceC4144u3 interfaceC4144u3 = this.f7984f;
            if (interfaceC4144u3 != null) {
                objMo10101e3 = interfaceC4144u3.mo9758e(jSONReader3, this.f7982d, null, 0L);
                jSONReader2 = jSONReader3;
            } else {
                jSONReader2 = jSONReader3;
                if (this.f7982d != String.class) {
                    throw new JSONException(jSONReader2.mo10047K0("TODO : " + this.f7982d));
                }
                objMo10101e3 = jSONReader2.mo10101e3();
            }
            arrayList.add(objMo10101e3);
            jSONReader2.mo10119k1(',');
        }
        jSONReader2.mo10119k1(',');
        Object objNewInstance = Array.newInstance(this.f7983e, arrayList.size());
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            Array.set(objNewInstance, i11, arrayList.get(i11));
        }
        return objNewInstance;
    }

    public C3921a7(GenericArrayType genericArrayType) {
        this.f7980b = genericArrayType;
        this.f7981c = C4271s0.m11190f(genericArrayType);
        Type genericComponentType = genericArrayType.getGenericComponentType();
        this.f7982d = genericComponentType;
        Class<?> clsM11195k = C4271s0.m11195k(genericComponentType);
        this.f7983e = clsM11195k;
        String str = "[" + C4271s0.m11196l(clsM11195k);
        this.f7985g = str;
        this.f7986h = C4279x.m11246a(str);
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
    /* renamed from: n */
    public /* synthetic */ AbstractC4030k mo9763n(long j11) {
        return C4001h3.m10844m(this, j11);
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
