package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4275u0;
import java.lang.reflect.Type;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.q3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4100q3<T> extends C4155v3<T> {

    /* renamed from: A */
    public final long f8451A;

    /* renamed from: B */
    public final long f8452B;

    /* renamed from: C */
    public final long f8453C;

    /* renamed from: D */
    public final long f8454D;

    /* renamed from: E */
    public final long f8455E;

    /* renamed from: F */
    public final long f8456F;

    /* renamed from: G */
    public final long f8457G;

    /* renamed from: H */
    public final long f8458H;

    /* renamed from: I */
    public final long f8459I;

    /* renamed from: J */
    public final long f8460J;

    /* renamed from: K */
    public final long f8461K;

    /* renamed from: L */
    public final long f8462L;

    /* renamed from: M */
    public InterfaceC4144u3 f8463M;

    /* renamed from: N */
    public InterfaceC4144u3 f8464N;

    /* renamed from: O */
    public InterfaceC4144u3 f8465O;

    /* renamed from: P */
    public InterfaceC4144u3 f8466P;

    /* renamed from: Q */
    public InterfaceC4144u3 f8467Q;

    /* renamed from: R */
    public InterfaceC4144u3 f8468R;

    /* renamed from: u */
    public final AbstractC4030k f8469u;

    /* renamed from: v */
    public final AbstractC4030k f8470v;

    /* renamed from: w */
    public final AbstractC4030k f8471w;

    /* renamed from: x */
    public final AbstractC4030k f8472x;

    /* renamed from: y */
    public final AbstractC4030k f8473y;

    /* renamed from: z */
    public final AbstractC4030k f8474z;

    public C4100q3(Class cls, Supplier<T> supplier, long j11, JSONSchema jSONSchema, Function function, AbstractC4030k abstractC4030k, AbstractC4030k abstractC4030k2, AbstractC4030k abstractC4030k3, AbstractC4030k abstractC4030k4, AbstractC4030k abstractC4030k5, AbstractC4030k abstractC4030k6) {
        this(cls, null, null, j11, jSONSchema, supplier, function, abstractC4030k, abstractC4030k2, abstractC4030k3, abstractC4030k4, abstractC4030k5, abstractC4030k6);
    }

    public C4100q3(Class cls, String str, String str2, long j11, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC4030k... abstractC4030kArr) {
        super(cls, str, str2, j11, jSONSchema, supplier, function, abstractC4030kArr);
        AbstractC4030k abstractC4030k = abstractC4030kArr[0];
        this.f8469u = abstractC4030k;
        AbstractC4030k abstractC4030k2 = abstractC4030kArr[1];
        this.f8470v = abstractC4030k2;
        AbstractC4030k abstractC4030k3 = abstractC4030kArr[2];
        this.f8471w = abstractC4030k3;
        AbstractC4030k abstractC4030k4 = abstractC4030kArr[3];
        this.f8472x = abstractC4030k4;
        AbstractC4030k abstractC4030k5 = abstractC4030kArr[4];
        this.f8473y = abstractC4030k5;
        AbstractC4030k abstractC4030k6 = abstractC4030kArr[5];
        this.f8474z = abstractC4030k6;
        this.f8451A = abstractC4030k.f8281m;
        this.f8452B = abstractC4030k2.f8281m;
        this.f8453C = abstractC4030k3.f8281m;
        this.f8454D = abstractC4030k4.f8281m;
        this.f8455E = abstractC4030k5.f8281m;
        this.f8456F = abstractC4030k6.f8281m;
        this.f8457G = abstractC4030k.f8282n;
        this.f8458H = abstractC4030k2.f8282n;
        this.f8459I = abstractC4030k3.f8282n;
        this.f8460J = abstractC4030k4.f8282n;
        this.f8461K = abstractC4030k5.f8282n;
        this.f8462L = abstractC4030k6.f8282n;
        if (abstractC4030k.m10884F()) {
            this.f8059h = abstractC4030k;
        }
        if (abstractC4030k2.m10884F()) {
            this.f8059h = abstractC4030k2;
        }
        if (abstractC4030k3.m10884F()) {
            this.f8059h = abstractC4030k3;
        }
        if (abstractC4030k4.m10884F()) {
            this.f8059h = abstractC4030k4;
        }
        if (abstractC4030k5.m10884F()) {
            this.f8059h = abstractC4030k5;
        }
        if (abstractC4030k6.m10884F()) {
            this.f8059h = abstractC4030k6;
        }
        this.f8060i = (abstractC4030k.f8277i == null && abstractC4030k2.f8277i == null && abstractC4030k3.f8277i == null && abstractC4030k4.f8277i == null && abstractC4030k5.f8277i == null && abstractC4030k6.f8277i == null) ? false : true;
    }

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public T mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        Object objAllocateInstance;
        if (!this.f8061j) {
            jSONReader.m10134o0(this.f8053b);
        }
        if (jSONReader.mo10049L0()) {
            T t11 = (T) this.f8054c.get();
            int iMo10141p3 = jSONReader.mo10141p3();
            if (iMo10141p3 > 0) {
                this.f8469u.mo10688I(jSONReader, t11);
                if (iMo10141p3 > 1) {
                    this.f8470v.mo10688I(jSONReader, t11);
                    if (iMo10141p3 > 2) {
                        this.f8471w.mo10688I(jSONReader, t11);
                        if (iMo10141p3 > 3) {
                            this.f8472x.mo10688I(jSONReader, t11);
                            if (iMo10141p3 > 4) {
                                this.f8473y.mo10688I(jSONReader, t11);
                                if (iMo10141p3 > 5) {
                                    this.f8474z.mo10688I(jSONReader, t11);
                                    for (int i11 = 6; i11 < iMo10141p3; i11++) {
                                        jSONReader.mo10137o3();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Function function = this.f8055d;
            return function != null ? (T) function.apply(t11) : t11;
        }
        InterfaceC4144u3 interfaceC4144u3Mo10122l0 = jSONReader.mo10122l0(this.f8053b, this.f8058g, this.f8056e | j11);
        if (interfaceC4144u3Mo10122l0 != null && interfaceC4144u3Mo10122l0.mo9759f() != this.f8053b) {
            return (T) interfaceC4144u3Mo10122l0.mo9751K(jSONReader, type, obj, j11);
        }
        if (!jSONReader.mo10116j1(InterfaceC3877j.a.f7839k)) {
            throw new JSONException(jSONReader.mo10047K0("expect object, but " + C3873i.m10555M(jSONReader.mo10037F0())));
        }
        Supplier<T> supplier = this.f8054c;
        if (supplier != null) {
            objAllocateInstance = (T) supplier.get();
        } else if (!C4237b0.f8814h || ((jSONReader.m10153t0().m10184j() | j11) & JSONReader.Feature.FieldBased.mask) == 0) {
            objAllocateInstance = null;
        } else {
            try {
                objAllocateInstance = C4275u0.f8948a.allocateInstance(this.f8053b);
            } catch (InstantiationException e11) {
                throw new JSONException(jSONReader.mo10047K0("create instance error"), e11);
            }
        }
        if (objAllocateInstance != null && this.f8060i) {
            mo10777j(objAllocateInstance);
        }
        while (!jSONReader.mo10116j1((byte) -91)) {
            long jMo10136o2 = jSONReader.mo10136o2();
            if (jMo10136o2 != 0) {
                if (jMo10136o2 == this.f8451A) {
                    this.f8469u.mo10688I(jSONReader, objAllocateInstance);
                } else if (jMo10136o2 == this.f8452B) {
                    this.f8470v.mo10688I(jSONReader, objAllocateInstance);
                } else if (jMo10136o2 == this.f8453C) {
                    this.f8471w.mo10688I(jSONReader, objAllocateInstance);
                } else if (jMo10136o2 == this.f8454D) {
                    this.f8472x.mo10688I(jSONReader, objAllocateInstance);
                } else if (jMo10136o2 == this.f8455E) {
                    this.f8473y.mo10688I(jSONReader, objAllocateInstance);
                } else if (jMo10136o2 == this.f8456F) {
                    this.f8474z.mo10688I(jSONReader, objAllocateInstance);
                } else if (jSONReader.m10099e1(this.f8056e | j11)) {
                    long jMo10171z0 = jSONReader.mo10171z0();
                    if (jMo10171z0 == this.f8457G) {
                        this.f8469u.mo10688I(jSONReader, objAllocateInstance);
                    } else if (jMo10171z0 == this.f8458H) {
                        this.f8470v.mo10688I(jSONReader, objAllocateInstance);
                    } else if (jMo10171z0 == this.f8459I) {
                        this.f8471w.mo10688I(jSONReader, objAllocateInstance);
                    } else if (jMo10171z0 == this.f8460J) {
                        this.f8472x.mo10688I(jSONReader, objAllocateInstance);
                    } else if (jMo10171z0 == this.f8461K) {
                        this.f8473y.mo10688I(jSONReader, objAllocateInstance);
                    } else if (jMo10171z0 == this.f8462L) {
                        this.f8474z.mo10688I(jSONReader, objAllocateInstance);
                    } else {
                        m10778l(jSONReader, objAllocateInstance);
                    }
                } else {
                    m10778l(jSONReader, objAllocateInstance);
                }
            }
        }
        Function function2 = this.f8055d;
        if (function2 != null) {
            objAllocateInstance = (T) function2.apply(objAllocateInstance);
        }
        JSONSchema jSONSchema = this.f8062k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(objAllocateInstance);
        }
        return (T) objAllocateInstance;
    }

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: S */
    public T mo9756S(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (!this.f8061j) {
            jSONReader.m10134o0(this.f8053b);
        }
        InterfaceC4144u3 interfaceC4144u3M10776h = m10776h(jSONReader, this.f8053b, this.f8056e | j11);
        if (interfaceC4144u3M10776h != null && interfaceC4144u3M10776h != this && interfaceC4144u3M10776h.mo9759f() != this.f8053b) {
            return (T) interfaceC4144u3M10776h.mo9756S(jSONReader, type, obj, j11);
        }
        T t11 = (T) this.f8054c.get();
        int iMo10141p3 = jSONReader.mo10141p3();
        if (iMo10141p3 > 0) {
            this.f8469u.mo10688I(jSONReader, t11);
            if (iMo10141p3 > 1) {
                this.f8470v.mo10688I(jSONReader, t11);
                if (iMo10141p3 > 2) {
                    this.f8471w.mo10688I(jSONReader, t11);
                    if (iMo10141p3 > 3) {
                        this.f8472x.mo10688I(jSONReader, t11);
                        if (iMo10141p3 > 4) {
                            this.f8473y.mo10688I(jSONReader, t11);
                            if (iMo10141p3 > 5) {
                                this.f8474z.mo10688I(jSONReader, t11);
                                for (int i11 = 6; i11 < iMo10141p3; i11++) {
                                    jSONReader.mo10137o3();
                                }
                            }
                        }
                    }
                }
            }
        }
        Function function = this.f8055d;
        return function != null ? (T) function.apply(t11) : t11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public T mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (!this.f8061j) {
            jSONReader.m10134o0(this.f8053b);
        }
        if (jSONReader.mo10062S0()) {
            return (T) mo9751K(jSONReader, type, obj, j11);
        }
        if (jSONReader.mo10139p1()) {
            jSONReader.mo10119k1(',');
            return null;
        }
        long jM10138p0 = jSONReader.m10138p0(this.f8056e | j11);
        if (jSONReader.mo10049L0()) {
            if ((JSONReader.Feature.SupportArrayToBean.mask & jM10138p0) == 0) {
                return (T) m10779m(jSONReader, type, obj, jM10138p0);
            }
            jSONReader.mo10119k1('[');
            T t11 = (T) this.f8054c.get();
            if (this.f8060i) {
                mo10777j(t11);
            }
            this.f8469u.mo10688I(jSONReader, t11);
            this.f8470v.mo10688I(jSONReader, t11);
            this.f8471w.mo10688I(jSONReader, t11);
            this.f8472x.mo10688I(jSONReader, t11);
            this.f8473y.mo10688I(jSONReader, t11);
            this.f8474z.mo10688I(jSONReader, t11);
            if (!jSONReader.mo10119k1(']')) {
                throw new JSONException(jSONReader.mo10047K0("array to bean end error"));
            }
            jSONReader.mo10119k1(',');
            Function function = this.f8055d;
            return function != null ? (T) function.apply(t11) : t11;
        }
        jSONReader.mo10119k1('{');
        Object obj2 = this.f8054c.get();
        if (this.f8060i) {
            mo10777j(obj2);
        }
        int i11 = 0;
        while (true) {
            if (jSONReader.mo10119k1('}')) {
                break;
            }
            long jMo10136o2 = jSONReader.mo10136o2();
            if (i11 == 0 && jMo10136o2 == InterfaceC4144u3.f8626a) {
                long jMo10108g3 = jSONReader.mo10108g3();
                JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
                InterfaceC4144u3 interfaceC4144u3M10187m = c3837bM10153t0.m10187m(jMo10108g3);
                if ((interfaceC4144u3M10187m != null || (interfaceC4144u3M10187m = c3837bM10153t0.m10188n(jSONReader.mo10033D0(), this.f8053b)) != null) && interfaceC4144u3M10187m != this) {
                    obj2 = (T) interfaceC4144u3M10187m.mo9758e(jSONReader, type, obj, j11);
                    break;
                }
            } else if (jMo10136o2 == this.f8451A) {
                this.f8469u.mo10688I(jSONReader, obj2);
            } else if (jMo10136o2 == this.f8452B) {
                this.f8470v.mo10688I(jSONReader, obj2);
            } else if (jMo10136o2 == this.f8453C) {
                this.f8471w.mo10688I(jSONReader, obj2);
            } else if (jMo10136o2 == this.f8454D) {
                this.f8472x.mo10688I(jSONReader, obj2);
            } else if (jMo10136o2 == this.f8455E) {
                this.f8473y.mo10688I(jSONReader, obj2);
            } else if (jMo10136o2 == this.f8456F) {
                this.f8474z.mo10688I(jSONReader, obj2);
            } else if (jSONReader.m10099e1(this.f8056e | j11)) {
                long jMo10171z0 = jSONReader.mo10171z0();
                if (jMo10171z0 == this.f8457G) {
                    this.f8469u.mo10688I(jSONReader, obj2);
                } else if (jMo10171z0 == this.f8458H) {
                    this.f8470v.mo10688I(jSONReader, obj2);
                } else if (jMo10171z0 == this.f8459I) {
                    this.f8471w.mo10688I(jSONReader, obj2);
                } else if (jMo10171z0 == this.f8460J) {
                    this.f8472x.mo10688I(jSONReader, obj2);
                } else if (jMo10171z0 == this.f8461K) {
                    this.f8473y.mo10688I(jSONReader, obj2);
                } else if (jMo10171z0 == this.f8462L) {
                    this.f8474z.mo10688I(jSONReader, obj2);
                } else {
                    m10778l(jSONReader, obj2);
                }
            } else {
                m10778l(jSONReader, obj2);
            }
            i11++;
        }
        jSONReader.mo10119k1(',');
        Function function2 = this.f8055d;
        if (function2 != null) {
            obj2 = (T) function2.apply(obj2);
        }
        JSONSchema jSONSchema = this.f8062k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(obj2);
        }
        return (T) obj2;
    }

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5
    /* renamed from: j */
    public void mo10777j(T t11) {
        this.f8469u.m10886m(t11);
        this.f8470v.m10886m(t11);
        this.f8471w.m10886m(t11);
        this.f8472x.m10886m(t11);
        this.f8473y.m10886m(t11);
        this.f8474z.m10886m(t11);
    }

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public AbstractC4030k mo9762k(long j11) {
        if (j11 == this.f8451A) {
            return this.f8469u;
        }
        if (j11 == this.f8452B) {
            return this.f8470v;
        }
        if (j11 == this.f8453C) {
            return this.f8471w;
        }
        if (j11 == this.f8454D) {
            return this.f8472x;
        }
        if (j11 == this.f8455E) {
            return this.f8473y;
        }
        if (j11 == this.f8456F) {
            return this.f8474z;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.C4155v3, com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: n */
    public AbstractC4030k mo9763n(long j11) {
        if (j11 == this.f8457G) {
            return this.f8469u;
        }
        if (j11 == this.f8458H) {
            return this.f8470v;
        }
        if (j11 == this.f8459I) {
            return this.f8471w;
        }
        if (j11 == this.f8460J) {
            return this.f8472x;
        }
        if (j11 == this.f8461K) {
            return this.f8473y;
        }
        if (j11 == this.f8462L) {
            return this.f8474z;
        }
        return null;
    }
}
