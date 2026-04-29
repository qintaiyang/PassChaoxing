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
/* renamed from: com.alibaba.fastjson2.reader.p3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3563p3<T> extends C3629v3<T> {

    /* renamed from: A */
    public final long f6693A;

    /* renamed from: B */
    public final long f6694B;

    /* renamed from: C */
    public final long f6695C;

    /* renamed from: D */
    public final long f6696D;

    /* renamed from: E */
    public final long f6697E;

    /* renamed from: F */
    public final long f6698F;

    /* renamed from: G */
    public final long f6699G;

    /* renamed from: H */
    public final long f6700H;

    /* renamed from: I */
    public final long f6701I;

    /* renamed from: J */
    public InterfaceC3618u3 f6702J;

    /* renamed from: K */
    public InterfaceC3618u3 f6703K;

    /* renamed from: L */
    public InterfaceC3618u3 f6704L;

    /* renamed from: M */
    public InterfaceC3618u3 f6705M;

    /* renamed from: N */
    public InterfaceC3618u3 f6706N;

    /* renamed from: u */
    public final AbstractC3504k f6707u;

    /* renamed from: v */
    public final AbstractC3504k f6708v;

    /* renamed from: w */
    public final AbstractC3504k f6709w;

    /* renamed from: x */
    public final AbstractC3504k f6710x;

    /* renamed from: y */
    public final AbstractC3504k f6711y;

    /* renamed from: z */
    public final long f6712z;

    public C3563p3(Class cls, Supplier<T> supplier, long j9, JSONSchema jSONSchema, Function function, AbstractC3504k abstractC3504k, AbstractC3504k abstractC3504k2, AbstractC3504k abstractC3504k3, AbstractC3504k abstractC3504k4, AbstractC3504k abstractC3504k5) {
        this(cls, null, null, j9, jSONSchema, supplier, function, abstractC3504k, abstractC3504k2, abstractC3504k3, abstractC3504k4, abstractC3504k5);
    }

    public C3563p3(Class cls, String str, String str2, long j9, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC3504k... abstractC3504kArr) {
        super(cls, str, str2, j9, jSONSchema, supplier, function, abstractC3504kArr);
        AbstractC3504k abstractC3504k = abstractC3504kArr[0];
        this.f6707u = abstractC3504k;
        AbstractC3504k abstractC3504k2 = abstractC3504kArr[1];
        this.f6708v = abstractC3504k2;
        AbstractC3504k abstractC3504k3 = abstractC3504kArr[2];
        this.f6709w = abstractC3504k3;
        AbstractC3504k abstractC3504k4 = abstractC3504kArr[3];
        this.f6710x = abstractC3504k4;
        AbstractC3504k abstractC3504k5 = abstractC3504kArr[4];
        this.f6711y = abstractC3504k5;
        this.f6712z = abstractC3504k.f6554m;
        this.f6693A = abstractC3504k2.f6554m;
        this.f6694B = abstractC3504k3.f6554m;
        this.f6695C = abstractC3504k4.f6554m;
        this.f6696D = abstractC3504k5.f6554m;
        this.f6697E = abstractC3504k.f6555n;
        this.f6698F = abstractC3504k2.f6555n;
        this.f6699G = abstractC3504k3.f6555n;
        this.f6700H = abstractC3504k4.f6555n;
        this.f6701I = abstractC3504k5.f6555n;
        if (abstractC3504k.m7602F()) {
            this.f6332h = abstractC3504k;
        }
        if (abstractC3504k2.m7602F()) {
            this.f6332h = abstractC3504k2;
        }
        if (abstractC3504k3.m7602F()) {
            this.f6332h = abstractC3504k3;
        }
        if (abstractC3504k4.m7602F()) {
            this.f6332h = abstractC3504k4;
        }
        if (abstractC3504k5.m7602F()) {
            this.f6332h = abstractC3504k5;
        }
        this.f6333i = (abstractC3504k.f6550i == null && abstractC3504k2.f6550i == null && abstractC3504k3.f6550i == null && abstractC3504k4.f6550i == null && abstractC3504k5.f6550i == null) ? false : true;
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
                this.f6707u.mo7406I(jSONReader, t9);
                if (iMo6859p3 > 1) {
                    this.f6708v.mo7406I(jSONReader, t9);
                    if (iMo6859p3 > 2) {
                        this.f6709w.mo7406I(jSONReader, t9);
                        if (iMo6859p3 > 3) {
                            this.f6710x.mo7406I(jSONReader, t9);
                            if (iMo6859p3 > 4) {
                                this.f6711y.mo7406I(jSONReader, t9);
                                for (int i9 = 5; i9 < iMo6859p3; i9++) {
                                    jSONReader.mo6855o3();
                                }
                            }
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
            throw new JSONException("expect object, but " + C3347i.m7273M(jSONReader.mo6755F0()));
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
                if (jMo6854o2 == this.f6712z) {
                    this.f6707u.mo7406I(jSONReader, objAllocateInstance);
                } else if (jMo6854o2 == this.f6693A) {
                    this.f6708v.mo7406I(jSONReader, objAllocateInstance);
                } else if (jMo6854o2 == this.f6694B) {
                    this.f6709w.mo7406I(jSONReader, objAllocateInstance);
                } else if (jMo6854o2 == this.f6695C) {
                    this.f6710x.mo7406I(jSONReader, objAllocateInstance);
                } else if (jMo6854o2 == this.f6696D) {
                    this.f6711y.mo7406I(jSONReader, objAllocateInstance);
                } else if (jSONReader.m6817e1(this.f6329e | j9)) {
                    long jMo6889z0 = jSONReader.mo6889z0();
                    if (jMo6889z0 == this.f6697E) {
                        this.f6707u.mo7406I(jSONReader, objAllocateInstance);
                    } else if (jMo6889z0 == this.f6698F) {
                        this.f6708v.mo7406I(jSONReader, objAllocateInstance);
                    } else if (jMo6889z0 == this.f6699G) {
                        this.f6709w.mo7406I(jSONReader, objAllocateInstance);
                    } else if (jMo6889z0 == this.f6700H) {
                        this.f6710x.mo7406I(jSONReader, objAllocateInstance);
                    } else if (jMo6889z0 == this.f6701I) {
                        this.f6711y.mo7406I(jSONReader, objAllocateInstance);
                    } else {
                        m7496l(jSONReader, objAllocateInstance);
                    }
                } else {
                    m7496l(jSONReader, objAllocateInstance);
                }
            }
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
            this.f6707u.mo7406I(jSONReader, t9);
            if (iMo6859p3 > 1) {
                this.f6708v.mo7406I(jSONReader, t9);
                if (iMo6859p3 > 2) {
                    this.f6709w.mo7406I(jSONReader, t9);
                    if (iMo6859p3 > 3) {
                        this.f6710x.mo7406I(jSONReader, t9);
                        if (iMo6859p3 > 4) {
                            this.f6711y.mo7406I(jSONReader, t9);
                            for (int i9 = 5; i9 < iMo6859p3; i9++) {
                                jSONReader.mo6855o3();
                            }
                        }
                    }
                }
            }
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
            this.f6707u.mo7406I(jSONReader, t9);
            this.f6708v.mo7406I(jSONReader, t9);
            this.f6709w.mo7406I(jSONReader, t9);
            this.f6710x.mo7406I(jSONReader, t9);
            this.f6711y.mo7406I(jSONReader, t9);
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
            if (i9 == 0 && jMo6854o2 == InterfaceC3618u3.f6899a) {
                long jMo6826g3 = jSONReader.mo6826g3();
                JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
                InterfaceC3618u3 interfaceC3618u3M6905m = c3311bM6871t0.m6905m(jMo6826g3);
                if ((interfaceC3618u3M6905m != null || (interfaceC3618u3M6905m = c3311bM6871t0.m6906n(jSONReader.mo6751D0(), this.f6326b)) != null) && interfaceC3618u3M6905m != this) {
                    obj2 = (T) interfaceC3618u3M6905m.mo6470e(jSONReader, type, obj, j9);
                    break;
                }
                i9++;
            } else {
                if (jMo6854o2 == -1) {
                    break;
                }
                if (jMo6854o2 == this.f6712z) {
                    this.f6707u.mo7406I(jSONReader, obj2);
                } else if (jMo6854o2 == this.f6693A) {
                    this.f6708v.mo7406I(jSONReader, obj2);
                } else if (jMo6854o2 == this.f6694B) {
                    this.f6709w.mo7406I(jSONReader, obj2);
                } else if (jMo6854o2 == this.f6695C) {
                    this.f6710x.mo7406I(jSONReader, obj2);
                } else if (jMo6854o2 == this.f6696D) {
                    this.f6711y.mo7406I(jSONReader, obj2);
                } else if (jSONReader.m6817e1(this.f6329e | j9)) {
                    long jMo6889z0 = jSONReader.mo6889z0();
                    if (jMo6889z0 == this.f6697E) {
                        this.f6707u.mo7406I(jSONReader, obj2);
                    } else if (jMo6889z0 == this.f6698F) {
                        this.f6708v.mo7406I(jSONReader, obj2);
                    } else if (jMo6889z0 == this.f6699G) {
                        this.f6709w.mo7406I(jSONReader, obj2);
                    } else if (jMo6889z0 == this.f6700H) {
                        this.f6710x.mo7406I(jSONReader, obj2);
                    } else if (jMo6889z0 == this.f6701I) {
                        this.f6711y.mo7406I(jSONReader, obj2);
                    } else {
                        m7496l(jSONReader, obj2);
                    }
                } else {
                    m7496l(jSONReader, obj2);
                }
                i9++;
            }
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
        this.f6707u.m7604m(t9);
        this.f6708v.m7604m(t9);
        this.f6709w.m7604m(t9);
        this.f6710x.m7604m(t9);
        this.f6711y.m7604m(t9);
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public AbstractC3504k mo6474k(long j9) {
        if (j9 == this.f6712z) {
            return this.f6707u;
        }
        if (j9 == this.f6693A) {
            return this.f6708v;
        }
        if (j9 == this.f6694B) {
            return this.f6709w;
        }
        if (j9 == this.f6695C) {
            return this.f6710x;
        }
        if (j9 == this.f6696D) {
            return this.f6711y;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.C3629v3, com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: n */
    public AbstractC3504k mo6475n(long j9) {
        if (j9 == this.f6697E) {
            return this.f6707u;
        }
        if (j9 == this.f6698F) {
            return this.f6708v;
        }
        if (j9 == this.f6699G) {
            return this.f6709w;
        }
        if (j9 == this.f6700H) {
            return this.f6710x;
        }
        if (j9 == this.f6701I) {
            return this.f6711y;
        }
        return null;
    }
}
