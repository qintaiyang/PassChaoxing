package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3711b0;
import com.alibaba.fastjson2.util.C3749u0;
import java.lang.reflect.Type;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.l3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3519l3<T> extends C3629v3<T> {

    /* renamed from: u */
    public final AbstractC3504k f6634u;

    /* renamed from: v */
    public final long f6635v;

    /* renamed from: w */
    public final long f6636w;

    /* renamed from: x */
    public InterfaceC3618u3 f6637x;

    public C3519l3(Class cls, long j9, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC3504k abstractC3504k) {
        this(cls, null, null, j9, jSONSchema, supplier, function, abstractC3504k);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: O */
    public T mo6465O(JSONReader jSONReader) {
        return mo6470e(jSONReader, null, null, this.f6329e);
    }

    public C3519l3(Class cls, String str, String str2, long j9, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC3504k... abstractC3504kArr) {
        super(cls, str, str2, j9, jSONSchema, supplier, function, abstractC3504kArr);
        AbstractC3504k abstractC3504k = abstractC3504kArr[0];
        this.f6634u = abstractC3504k;
        this.f6635v = abstractC3504k.f6554m;
        this.f6636w = abstractC3504k.f6555n;
        if (abstractC3504k.m7602F()) {
            this.f6332h = abstractC3504k;
        }
        this.f6333i = abstractC3504k.f6550i != null;
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public T mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        Object objAllocateInstance;
        InterfaceC3618u3 interfaceC3618u3M6906n;
        if (!this.f6334j) {
            jSONReader.m6852o0(this.f6326b);
        }
        InterfaceC3618u3 interfaceC3618u3M7494h = m7494h(jSONReader, this.f6326b, this.f6329e | j9);
        if (interfaceC3618u3M7494h != null && interfaceC3618u3M7494h != this && interfaceC3618u3M7494h.mo6471f() != this.f6326b) {
            return (T) interfaceC3618u3M7494h.mo6463K(jSONReader, type, obj, j9);
        }
        if (jSONReader.mo6767L0()) {
            T t9 = (T) this.f6327c.get();
            int iMo6859p3 = jSONReader.mo6859p3();
            if (iMo6859p3 > 0) {
                this.f6634u.mo7406I(jSONReader, t9);
                for (int i9 = 1; i9 < iMo6859p3; i9++) {
                    jSONReader.mo6855o3();
                }
            }
            Function function = this.f6328d;
            return function != null ? (T) function.apply(t9) : t9;
        }
        int i10 = 0;
        if (!jSONReader.mo6834j1(InterfaceC3351j.a.f6112k)) {
            if (!jSONReader.m6820f1()) {
                throw new JSONException(jSONReader.mo6765K0("expect object, but " + C3347i.m7273M(jSONReader.mo6755F0())));
            }
            jSONReader.m6843l3(false);
        }
        Supplier<T> supplier = this.f6327c;
        if (supplier != null) {
            objAllocateInstance = (T) supplier.get();
        } else if (!C3711b0.f7087h || ((jSONReader.m6871t0().m6902j() | j9) & JSONReader.Feature.FieldBased.mask) == 0) {
            objAllocateInstance = null;
        } else {
            try {
                objAllocateInstance = C3749u0.f7221a.allocateInstance(this.f6326b);
            } catch (InstantiationException e10) {
                throw new JSONException(jSONReader.mo6765K0("create instance error"), e10);
            }
        }
        if (objAllocateInstance != null && this.f6333i) {
            mo7495j(objAllocateInstance);
        }
        while (!jSONReader.mo6834j1(InterfaceC3351j.a.f6110j)) {
            long jMo6854o2 = jSONReader.mo6854o2();
            if (jMo6854o2 == mo6460A() && i10 == 0) {
                long jMo6826g3 = jSONReader.mo6826g3();
                JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
                InterfaceC3618u3 interfaceC3618u3Mo6482w = mo6482w(c3311bM6871t0, jMo6826g3);
                if (interfaceC3618u3Mo6482w == null) {
                    String strMo6751D0 = jSONReader.mo6751D0();
                    interfaceC3618u3M6906n = c3311bM6871t0.m6906n(strMo6751D0, null);
                    if (interfaceC3618u3M6906n == null) {
                        throw new JSONException(jSONReader.mo6765K0("auotype not support : " + strMo6751D0));
                    }
                } else {
                    interfaceC3618u3M6906n = interfaceC3618u3Mo6482w;
                }
                if (interfaceC3618u3M6906n != this) {
                    return (T) interfaceC3618u3M6906n.mo6463K(jSONReader, type, obj, j9);
                }
            } else if (jMo6854o2 != 0) {
                if (jMo6854o2 == this.f6635v) {
                    this.f6634u.mo7432L(jSONReader, objAllocateInstance);
                } else if (jSONReader.m6817e1(this.f6329e | j9) && jSONReader.mo6889z0() == this.f6636w) {
                    this.f6634u.mo7406I(jSONReader, objAllocateInstance);
                } else {
                    m7496l(jSONReader, objAllocateInstance);
                }
            }
            i10++;
        }
        Function function2 = this.f6328d;
        if (function2 != null) {
            objAllocateInstance = (T) function2.apply(objAllocateInstance);
        }
        JSONSchema jSONSchema = this.f6335k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(objAllocateInstance);
        }
        return (T) objAllocateInstance;
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: S */
    public T mo6468S(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (!this.f6334j) {
            jSONReader.m6852o0(this.f6326b);
        }
        InterfaceC3618u3 interfaceC3618u3M7494h = m7494h(jSONReader, this.f6326b, this.f6329e | j9);
        if (interfaceC3618u3M7494h != null && interfaceC3618u3M7494h != this && interfaceC3618u3M7494h.mo6471f() != this.f6326b) {
            return (T) interfaceC3618u3M7494h.mo6468S(jSONReader, type, obj, j9);
        }
        T t9 = (T) this.f6327c.get();
        int iMo6859p3 = jSONReader.mo6859p3();
        if (iMo6859p3 > 0) {
            this.f6634u.mo7406I(jSONReader, t9);
            for (int i9 = 1; i9 < iMo6859p3; i9++) {
                jSONReader.mo6855o3();
            }
        }
        Function function = this.f6328d;
        return function != null ? (T) function.apply(t9) : t9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public T mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        InterfaceC3618u3 interfaceC3618u3;
        if (!this.f6334j) {
            jSONReader.m6852o0(this.f6326b);
        }
        if (jSONReader.mo6780S0()) {
            return mo6463K(jSONReader, type, obj, 0L);
        }
        if (jSONReader.mo6857p1() || jSONReader.mo6828h1()) {
            return null;
        }
        long jM6856p0 = jSONReader.m6856p0(this.f6329e | j9);
        if (jSONReader.mo6767L0()) {
            if ((JSONReader.Feature.SupportArrayToBean.mask & jM6856p0) == 0) {
                return m7497m(jSONReader, type, obj, jM6856p0);
            }
            jSONReader.mo6824g1();
            T t9 = (T) this.f6327c.get();
            this.f6634u.mo7406I(jSONReader, t9);
            if (jSONReader.mo6837k1(']')) {
                jSONReader.mo6837k1(',');
                Function function = this.f6328d;
                return function != null ? (T) function.apply(t9) : t9;
            }
            throw new JSONException(jSONReader.mo6765K0("array to bean end error, " + jSONReader.m6844m0()));
        }
        jSONReader.mo6837k1('{');
        Supplier<T> supplier = this.f6327c;
        T tMo6470e = supplier != null ? supplier.get() : null;
        if (this.f6333i) {
            mo7495j(tMo6470e);
        }
        int i9 = 0;
        while (true) {
            if (jSONReader.mo6837k1('}')) {
                break;
            }
            long jMo6854o2 = jSONReader.mo6854o2();
            if (i9 == 0 && jMo6854o2 == InterfaceC3618u3.f6899a) {
                long jMo6826g3 = jSONReader.mo6826g3();
                JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
                InterfaceC3618u3 interfaceC3618u3M6905m = c3311bM6871t0.m6905m(jMo6826g3);
                if ((interfaceC3618u3M6905m != null || (interfaceC3618u3M6905m = c3311bM6871t0.m6906n(jSONReader.mo6751D0(), this.f6326b)) != null) && (interfaceC3618u3 = interfaceC3618u3M6905m) != this) {
                    tMo6470e = interfaceC3618u3.mo6470e(jSONReader, type, obj, j9);
                    break;
                }
            } else if (jMo6854o2 == this.f6635v) {
                this.f6634u.mo7406I(jSONReader, tMo6470e);
            } else if (jSONReader.m6817e1(this.f6329e | j9) && jSONReader.mo6889z0() == this.f6636w) {
                this.f6634u.mo7406I(jSONReader, tMo6470e);
            } else {
                m7496l(jSONReader, tMo6470e);
            }
            i9++;
        }
        jSONReader.mo6837k1(',');
        Function function2 = this.f6328d;
        if (function2 != null) {
            tMo6470e = (T) function2.apply(tMo6470e);
        }
        JSONSchema jSONSchema = this.f6335k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(tMo6470e);
        }
        return tMo6470e;
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5
    /* renamed from: j */
    public void mo7495j(T t9) {
        this.f6634u.m7604m(t9);
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public AbstractC3504k mo6474k(long j9) {
        if (j9 == this.f6635v) {
            return this.f6634u;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: n */
    public AbstractC3504k mo6475n(long j9) {
        if (j9 == this.f6636w) {
            return this.f6634u;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: x */
    public boolean mo6483x(Object obj, String str, long j9, int i9) {
        if (this.f6635v != j9) {
            return false;
        }
        this.f6634u.mo7407e(obj, i9);
        return true;
    }
}
