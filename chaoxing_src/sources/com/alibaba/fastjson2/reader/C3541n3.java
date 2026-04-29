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
/* renamed from: com.alibaba.fastjson2.reader.n3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3541n3<T> extends C3629v3<T> {

    /* renamed from: A */
    public final long f6655A;

    /* renamed from: B */
    public final long f6656B;

    /* renamed from: C */
    public final long f6657C;

    /* renamed from: D */
    public InterfaceC3618u3 f6658D;

    /* renamed from: E */
    public InterfaceC3618u3 f6659E;

    /* renamed from: F */
    public InterfaceC3618u3 f6660F;

    /* renamed from: u */
    public final AbstractC3504k f6661u;

    /* renamed from: v */
    public final AbstractC3504k f6662v;

    /* renamed from: w */
    public final AbstractC3504k f6663w;

    /* renamed from: x */
    public final long f6664x;

    /* renamed from: y */
    public final long f6665y;

    /* renamed from: z */
    public final long f6666z;

    public C3541n3(Class cls, Supplier<T> supplier, long j9, JSONSchema jSONSchema, Function function, AbstractC3504k abstractC3504k, AbstractC3504k abstractC3504k2, AbstractC3504k abstractC3504k3) {
        this(cls, (String) null, (String) null, j9, jSONSchema, supplier, function, abstractC3504k, abstractC3504k2, abstractC3504k3);
    }

    public C3541n3(Class cls, String str, String str2, long j9, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC3504k... abstractC3504kArr) {
        super(cls, str, str2, j9, jSONSchema, supplier, function, abstractC3504kArr);
        AbstractC3504k abstractC3504k = abstractC3504kArr[0];
        this.f6661u = abstractC3504k;
        AbstractC3504k abstractC3504k2 = abstractC3504kArr[1];
        this.f6662v = abstractC3504k2;
        AbstractC3504k abstractC3504k3 = abstractC3504kArr[2];
        this.f6663w = abstractC3504k3;
        this.f6664x = abstractC3504k.f6554m;
        this.f6665y = abstractC3504k2.f6554m;
        this.f6666z = abstractC3504k3.f6554m;
        this.f6655A = abstractC3504k.f6555n;
        this.f6656B = abstractC3504k2.f6555n;
        this.f6657C = abstractC3504k3.f6555n;
        if (abstractC3504k.m7602F()) {
            this.f6332h = abstractC3504k;
        }
        if (abstractC3504k2.m7602F()) {
            this.f6332h = abstractC3504k2;
        }
        if (abstractC3504k3.m7602F()) {
            this.f6332h = abstractC3504k3;
        }
        this.f6333i = (abstractC3504k.f6550i == null && abstractC3504k2.f6550i == null && abstractC3504k3.f6550i == null) ? false : true;
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public T mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        Object objAllocateInstance;
        if (!this.f6334j) {
            jSONReader.m6852o0(this.f6326b);
        }
        if (jSONReader.mo6767L0()) {
            T t9 = (T) this.f6327c.get();
            int iMo6859p3 = jSONReader.mo6859p3();
            if (iMo6859p3 > 0) {
                this.f6661u.mo7406I(jSONReader, t9);
                if (iMo6859p3 > 1) {
                    this.f6662v.mo7406I(jSONReader, t9);
                    if (iMo6859p3 > 2) {
                        this.f6663w.mo7406I(jSONReader, t9);
                        for (int i9 = 3; i9 < iMo6859p3; i9++) {
                            jSONReader.mo6855o3();
                        }
                    }
                }
            }
            Function function = this.f6328d;
            return function != null ? (T) function.apply(t9) : t9;
        }
        InterfaceC3618u3 interfaceC3618u3Mo6840l0 = jSONReader.mo6840l0(this.f6326b, this.f6331g, this.f6329e | j9);
        if (interfaceC3618u3Mo6840l0 != null && interfaceC3618u3Mo6840l0.mo6471f() != this.f6326b) {
            return (T) interfaceC3618u3Mo6840l0.mo6463K(jSONReader, type, obj, j9);
        }
        if (!jSONReader.mo6834j1(InterfaceC3351j.a.f6112k)) {
            throw new JSONException(jSONReader.mo6765K0("expect object, but " + C3347i.m7273M(jSONReader.mo6755F0())));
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
            if (jMo6854o2 != 0) {
                if (jMo6854o2 == this.f6664x) {
                    this.f6661u.mo7406I(jSONReader, objAllocateInstance);
                } else if (jMo6854o2 == this.f6665y) {
                    this.f6662v.mo7406I(jSONReader, objAllocateInstance);
                } else if (jMo6854o2 == this.f6666z) {
                    this.f6663w.mo7406I(jSONReader, objAllocateInstance);
                } else if (jSONReader.m6817e1(this.f6329e | j9)) {
                    long jMo6889z0 = jSONReader.mo6889z0();
                    if (jMo6889z0 == this.f6664x) {
                        this.f6661u.mo7406I(jSONReader, objAllocateInstance);
                    } else if (jMo6889z0 == this.f6665y) {
                        this.f6662v.mo7406I(jSONReader, objAllocateInstance);
                    } else if (jMo6889z0 == this.f6666z) {
                        this.f6663w.mo7406I(jSONReader, objAllocateInstance);
                    } else {
                        m7496l(jSONReader, objAllocateInstance);
                    }
                } else {
                    m7496l(jSONReader, objAllocateInstance);
                }
            }
        }
        if (this.f6661u.m7602F()) {
            this.f6332h = this.f6661u;
        }
        if (this.f6662v.m7602F()) {
            this.f6332h = this.f6662v;
        }
        if (this.f6663w.m7602F()) {
            this.f6332h = this.f6663w;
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
            this.f6661u.mo7406I(jSONReader, t9);
            if (iMo6859p3 > 1) {
                this.f6662v.mo7406I(jSONReader, t9);
                if (iMo6859p3 > 2) {
                    this.f6663w.mo7406I(jSONReader, t9);
                    for (int i9 = 3; i9 < iMo6859p3; i9++) {
                        jSONReader.mo6855o3();
                    }
                }
            }
        }
        for (int i10 = 3; i10 < iMo6859p3; i10++) {
            jSONReader.mo6855o3();
        }
        Function function = this.f6328d;
        return function != null ? (T) function.apply(t9) : t9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public T mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (!this.f6334j) {
            jSONReader.m6852o0(this.f6326b);
        }
        if (jSONReader.mo6780S0()) {
            return (T) mo6463K(jSONReader, type, obj, j9);
        }
        if (jSONReader.mo6857p1()) {
            jSONReader.mo6837k1(',');
            return null;
        }
        long jM6856p0 = jSONReader.m6856p0(this.f6329e | j9);
        if (jSONReader.mo6767L0()) {
            if ((JSONReader.Feature.SupportArrayToBean.mask & jM6856p0) == 0) {
                return (T) m7497m(jSONReader, type, obj, jM6856p0);
            }
            jSONReader.mo6837k1('[');
            T t9 = (T) this.f6327c.get();
            if (this.f6333i) {
                mo7495j(t9);
            }
            this.f6661u.mo7406I(jSONReader, t9);
            this.f6662v.mo7406I(jSONReader, t9);
            this.f6663w.mo7406I(jSONReader, t9);
            if (!jSONReader.mo6837k1(']')) {
                throw new JSONException(jSONReader.mo6765K0("array to bean end error"));
            }
            jSONReader.mo6837k1(',');
            Function function = this.f6328d;
            return function != null ? (T) function.apply(t9) : t9;
        }
        jSONReader.mo6837k1('{');
        Object obj2 = this.f6327c.get();
        if (this.f6333i) {
            mo7495j(obj2);
        }
        int i9 = 0;
        while (true) {
            if (jSONReader.mo6837k1('}')) {
                break;
            }
            long jMo6854o2 = jSONReader.mo6854o2();
            if (jMo6854o2 != 0) {
                if (i9 == 0 && jMo6854o2 == InterfaceC3618u3.f6899a) {
                    long jMo6826g3 = jSONReader.mo6826g3();
                    JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
                    InterfaceC3618u3 interfaceC3618u3M6905m = c3311bM6871t0.m6905m(jMo6826g3);
                    if ((interfaceC3618u3M6905m != null || (interfaceC3618u3M6905m = c3311bM6871t0.m6906n(jSONReader.mo6751D0(), this.f6326b)) != null) && interfaceC3618u3M6905m != this) {
                        obj2 = (T) interfaceC3618u3M6905m.mo6470e(jSONReader, type, obj, j9);
                        break;
                    }
                } else if (jMo6854o2 == this.f6664x) {
                    this.f6661u.mo7406I(jSONReader, obj2);
                } else if (jMo6854o2 == this.f6665y) {
                    this.f6662v.mo7406I(jSONReader, obj2);
                } else if (jMo6854o2 == this.f6666z) {
                    this.f6663w.mo7406I(jSONReader, obj2);
                } else if (jSONReader.m6817e1(j9 | this.f6329e)) {
                    long jMo6889z0 = jSONReader.mo6889z0();
                    if (jMo6889z0 == this.f6655A) {
                        this.f6661u.mo7406I(jSONReader, obj2);
                    } else if (jMo6889z0 == this.f6656B) {
                        this.f6662v.mo7406I(jSONReader, obj2);
                    } else if (jMo6889z0 == this.f6657C) {
                        this.f6663w.mo7406I(jSONReader, obj2);
                    } else {
                        m7496l(jSONReader, obj2);
                    }
                } else {
                    m7496l(jSONReader, obj2);
                }
            }
            i9++;
        }
        jSONReader.mo6837k1(',');
        Function function2 = this.f6328d;
        if (function2 != null) {
            obj2 = (T) function2.apply(obj2);
        }
        JSONSchema jSONSchema = this.f6335k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(obj2);
        }
        return (T) obj2;
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5
    /* renamed from: j */
    public void mo7495j(T t9) {
        this.f6661u.m7604m(t9);
        this.f6662v.m7604m(t9);
        this.f6663w.m7604m(t9);
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public AbstractC3504k mo6474k(long j9) {
        if (j9 == this.f6664x) {
            return this.f6661u;
        }
        if (j9 == this.f6665y) {
            return this.f6662v;
        }
        if (j9 == this.f6666z) {
            return this.f6663w;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: n */
    public AbstractC3504k mo6475n(long j9) {
        if (j9 == this.f6655A) {
            return this.f6661u;
        }
        if (j9 == this.f6656B) {
            return this.f6662v;
        }
        if (j9 == this.f6657C) {
            return this.f6663w;
        }
        return null;
    }
}
