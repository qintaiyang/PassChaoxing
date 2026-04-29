package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Supplier;
import p1035w1.C41018p2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.v3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4155v3<T> extends AbstractC3955d5<T> {

    /* renamed from: l */
    public final String f8642l;

    /* renamed from: m */
    public final long f8643m;

    /* renamed from: n */
    public final AbstractC4030k[] f8644n;

    /* renamed from: o */
    public final long[] f8645o;

    /* renamed from: p */
    public final short[] f8646p;

    /* renamed from: q */
    public final long[] f8647q;

    /* renamed from: r */
    public final short[] f8648r;

    /* renamed from: s */
    public final Constructor f8649s;

    /* renamed from: t */
    public volatile boolean f8650t;

    public C4155v3(Class cls, Supplier<T> supplier, AbstractC4030k... abstractC4030kArr) {
        this(cls, null, null, 0L, null, supplier, null, abstractC4030kArr);
    }

    public C4155v3(Class cls, String str, String str2, long j11, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC4030k... abstractC4030kArr) throws SecurityException {
        super(cls, supplier, str2, j11, jSONSchema, function);
        Constructor constructorM11103z = cls == null ? null : BeanUtils.m11103z(cls, true);
        this.f8649s = constructorM11103z;
        if (constructorM11103z != null) {
            constructorM11103z.setAccessible(true);
        }
        if (str == null || str.isEmpty()) {
            this.f8642l = C41018p2.f149107x;
            this.f8643m = InterfaceC4144u3.f8626a;
        } else {
            this.f8642l = str;
            this.f8643m = C4279x.m11246a(str);
        }
        this.f8644n = abstractC4030kArr;
        int length = abstractC4030kArr.length;
        long[] jArr = new long[length];
        int length2 = abstractC4030kArr.length;
        long[] jArr2 = new long[length2];
        for (int i11 = 0; i11 < abstractC4030kArr.length; i11++) {
            AbstractC4030k abstractC4030k = abstractC4030kArr[i11];
            String str3 = abstractC4030k.f8270b;
            jArr[i11] = abstractC4030k.f8281m;
            jArr2[i11] = abstractC4030k.f8282n;
            if (abstractC4030k.m10884F()) {
                this.f8059h = abstractC4030k;
            }
            if (abstractC4030k.f8277i != null) {
                this.f8060i = true;
            }
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, length);
        this.f8645o = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
        this.f8646p = new short[jArrCopyOf.length];
        for (int i12 = 0; i12 < length; i12++) {
            this.f8646p[Arrays.binarySearch(this.f8645o, jArr[i12])] = (short) i12;
        }
        long[] jArrCopyOf2 = Arrays.copyOf(jArr2, length2);
        this.f8647q = jArrCopyOf2;
        Arrays.sort(jArrCopyOf2);
        this.f8648r = new short[jArrCopyOf2.length];
        for (int i13 = 0; i13 < length2; i13++) {
            this.f8648r[Arrays.binarySearch(this.f8647q, jArr2[i13])] = (short) i13;
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: A */
    public final long mo9748A() {
        return this.f8643m;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: D */
    public T mo9749D(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (!this.f8061j) {
            jSONReader.m10134o0(this.f8053b);
        }
        jSONReader.mo10119k1('[');
        T t11 = (T) this.f8054c.get();
        for (AbstractC4030k abstractC4030k : this.f8644n) {
            abstractC4030k.mo10688I(jSONReader, t11);
        }
        if (!jSONReader.mo10119k1(']')) {
            throw new JSONException(jSONReader.mo10047K0("array to bean end error"));
        }
        jSONReader.mo10119k1(',');
        Function function = this.f8055d;
        return function != null ? (T) function.apply(t11) : t11;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: I */
    public T mo9750I(long j11) {
        Constructor constructor;
        if (this.f8650t && (constructor = this.f8649s) != null) {
            try {
                T t11 = (T) constructor.newInstance(null);
                if (this.f8060i) {
                    mo10777j(t11);
                }
                return t11;
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
                throw new JSONException("create instance error, " + this.f8053b, e11);
            }
        }
        try {
            T t12 = (T) m10980z(j11);
            if (!this.f8060i) {
                return t12;
            }
            mo10777j(t12);
            return t12;
        } catch (InstantiationException e12) {
            this.f8650t = true;
            Constructor constructor2 = this.f8649s;
            if (constructor2 == null) {
                throw new JSONException("create instance error, " + this.f8053b, e12);
            }
            try {
                T t13 = (T) constructor2.newInstance(null);
                if (this.f8060i) {
                    mo10777j(t13);
                }
                return t13;
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e13) {
                throw new JSONException("create instance error, " + this.f8053b, e13);
            }
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: Q */
    public final String mo9755Q() {
        return this.f8642l;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: S */
    public T mo9756S(JSONReader jSONReader, Type type, Object obj, long j11) {
        AbstractC4030k[] abstractC4030kArr;
        if (!this.f8061j) {
            jSONReader.m10134o0(this.f8053b);
        }
        InterfaceC4144u3 interfaceC4144u3M10776h = m10776h(jSONReader, this.f8053b, this.f8056e | j11);
        if (interfaceC4144u3M10776h != null && interfaceC4144u3M10776h != this && interfaceC4144u3M10776h.mo9759f() != this.f8053b) {
            return (T) interfaceC4144u3M10776h.mo9756S(jSONReader, type, obj, j11);
        }
        int iMo10141p3 = jSONReader.mo10141p3();
        T tMo9750I = mo9750I(0L);
        int i11 = 0;
        while (true) {
            abstractC4030kArr = this.f8644n;
            if (i11 >= abstractC4030kArr.length) {
                break;
            }
            if (i11 < iMo10141p3) {
                abstractC4030kArr[i11].mo10688I(jSONReader, tMo9750I);
            }
            i11++;
        }
        for (int length = abstractC4030kArr.length; length < iMo10141p3; length++) {
            jSONReader.mo10137o3();
        }
        Function function = this.f8055d;
        return function != null ? (T) function.apply(tMo9750I) : tMo9750I;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: b */
    public final long mo9757b() {
        return this.f8056e;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: i */
    public final Function mo9761i() {
        return this.f8055d;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5
    /* renamed from: j */
    public void mo10777j(T t11) {
        for (AbstractC4030k abstractC4030k : this.f8644n) {
            Object obj = abstractC4030k.f8277i;
            if (obj != null) {
                abstractC4030k.mo10691i(t11, obj);
            }
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: k */
    public AbstractC4030k mo9762k(long j11) {
        int iBinarySearch = Arrays.binarySearch(this.f8645o, j11);
        if (iBinarySearch < 0) {
            return null;
        }
        return this.f8644n[this.f8646p[iBinarySearch]];
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: n */
    public AbstractC4030k mo9763n(long j11) {
        int iBinarySearch = Arrays.binarySearch(this.f8647q, j11);
        if (iBinarySearch < 0) {
            return null;
        }
        return this.f8644n[this.f8648r[iBinarySearch]];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z */
    public Object m10980z(long j11) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Constructor constructor;
        if ((j11 & JSONReader.Feature.UseDefaultConstructorAsPossible.mask) == 0 || (constructor = this.f8649s) == null || constructor.getParameterCount() != 0) {
            Supplier<T> supplier = this.f8054c;
            if (supplier != null) {
                return supplier.get();
            }
            throw new JSONException("create instance error, " + this.f8053b);
        }
        try {
            Object objNewInstance = this.f8649s.newInstance(null);
            if (this.f8060i) {
                mo10777j(objNewInstance);
            }
            return objNewInstance;
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
            throw new JSONException("create instance error, " + this.f8053b, e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3955d5, com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public T mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10139p1()) {
            return null;
        }
        InterfaceC4144u3 interfaceC4144u3Mo10122l0 = jSONReader.mo10122l0(this.f8053b, this.f8058g, this.f8056e | j11);
        if (interfaceC4144u3Mo10122l0 != null && interfaceC4144u3Mo10122l0.mo9759f() != this.f8053b) {
            return (T) interfaceC4144u3Mo10122l0.mo9751K(jSONReader, type, obj, j11);
        }
        if (!this.f8061j) {
            jSONReader.m10134o0(this.f8053b);
        }
        if (jSONReader.mo10049L0()) {
            if (jSONReader.m10090b1()) {
                return mo9756S(jSONReader, type, obj, j11);
            }
            throw new JSONException(jSONReader.mo10047K0("expect object, but " + C3873i.m10555M(jSONReader.mo10037F0())));
        }
        jSONReader.mo10146r1();
        int i11 = 0;
        T tMo9750I = null;
        while (!jSONReader.mo10143q1()) {
            long jMo10136o2 = jSONReader.mo10136o2();
            if (jMo10136o2 == this.f8643m && i11 == 0) {
                long jMo10115i3 = jSONReader.mo10115i3();
                JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
                InterfaceC4144u3 interfaceC4144u3Mo9770w = mo9770w(c3837bM10153t0, jMo10115i3);
                if (interfaceC4144u3Mo9770w == null) {
                    String strMo10033D0 = jSONReader.mo10033D0();
                    InterfaceC4144u3 interfaceC4144u3M10188n = c3837bM10153t0.m10188n(strMo10033D0, null);
                    if (interfaceC4144u3M10188n != null) {
                        interfaceC4144u3Mo9770w = interfaceC4144u3M10188n;
                    } else {
                        throw new JSONException(jSONReader.mo10047K0("auotype not support : " + strMo10033D0));
                    }
                }
                if (interfaceC4144u3Mo9770w != this) {
                    jSONReader.m10125l3(true);
                    return (T) interfaceC4144u3Mo9770w.mo9751K(jSONReader, type, obj, j11);
                }
            } else if (jMo10136o2 != 0) {
                AbstractC4030k abstractC4030kMo9762k = mo9762k(jMo10136o2);
                if (abstractC4030kMo9762k == null && jSONReader.m10099e1(this.f8056e | j11)) {
                    long jMo10171z0 = jSONReader.mo10171z0();
                    if (jMo10171z0 != jMo10136o2) {
                        abstractC4030kMo9762k = mo9763n(jMo10171z0);
                    }
                }
                if (abstractC4030kMo9762k == null) {
                    m10778l(jSONReader, tMo9750I);
                } else {
                    if (tMo9750I == null) {
                        tMo9750I = mo9750I(jSONReader.m10153t0().m10184j() | j11);
                    }
                    abstractC4030kMo9762k.mo10688I(jSONReader, tMo9750I);
                }
            }
            i11++;
        }
        if (tMo9750I == null) {
            tMo9750I = mo9750I(jSONReader.m10153t0().m10184j() | j11);
        }
        JSONSchema jSONSchema = this.f8062k;
        if (jSONSchema != null) {
            jSONSchema.m11018j(tMo9750I);
        }
        return tMo9750I;
    }

    /* renamed from: t */
    public Object m10978t(JSONReader jSONReader, Class cls, long j11) {
        long jMo10108g3 = jSONReader.mo10108g3();
        JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
        InterfaceC4144u3 interfaceC4144u3M10187m = c3837bM10153t0.m10187m(jMo10108g3);
        if (interfaceC4144u3M10187m == null) {
            String strMo10033D0 = jSONReader.mo10033D0();
            InterfaceC4144u3 interfaceC4144u3M10189o = c3837bM10153t0.m10189o(strMo10033D0, cls, this.f8056e | j11 | c3837bM10153t0.m10184j());
            if (interfaceC4144u3M10189o != null) {
                interfaceC4144u3M10187m = interfaceC4144u3M10189o;
            } else {
                throw new JSONException(jSONReader.mo10047K0("auotype not support : " + strMo10033D0));
            }
        }
        return interfaceC4144u3M10187m.mo9758e(jSONReader, null, null, j11);
    }

    /* renamed from: y */
    public T m10979y(JSONReader jSONReader) {
        InterfaceC4144u3 interfaceC4144u3;
        long jMo10108g3 = jSONReader.mo10108g3();
        JSONReader.C3837b c3837bM10153t0 = jSONReader.m10153t0();
        InterfaceC4144u3 interfaceC4144u3Mo9770w = mo9770w(c3837bM10153t0, jMo10108g3);
        if (interfaceC4144u3Mo9770w == null) {
            String strMo10033D0 = jSONReader.mo10033D0();
            InterfaceC4144u3 interfaceC4144u3M10188n = c3837bM10153t0.m10188n(strMo10033D0, null);
            if (interfaceC4144u3M10188n != null) {
                interfaceC4144u3 = interfaceC4144u3M10188n;
            } else {
                throw new JSONException(jSONReader.mo10047K0("auotype not support : " + strMo10033D0));
            }
        } else {
            interfaceC4144u3 = interfaceC4144u3Mo9770w;
        }
        return (T) interfaceC4144u3.mo9751K(jSONReader, null, null, this.f8056e);
    }
}
