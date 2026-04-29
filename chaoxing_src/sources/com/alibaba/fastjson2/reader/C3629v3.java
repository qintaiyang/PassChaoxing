package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Supplier;
import p379w1.C7585p2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.v3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3629v3<T> extends AbstractC3429d5<T> {

    /* renamed from: l */
    public final String f6915l;

    /* renamed from: m */
    public final long f6916m;

    /* renamed from: n */
    public final AbstractC3504k[] f6917n;

    /* renamed from: o */
    public final long[] f6918o;

    /* renamed from: p */
    public final short[] f6919p;

    /* renamed from: q */
    public final long[] f6920q;

    /* renamed from: r */
    public final short[] f6921r;

    /* renamed from: s */
    public final Constructor f6922s;

    /* renamed from: t */
    public volatile boolean f6923t;

    public C3629v3(Class cls, Supplier<T> supplier, AbstractC3504k... abstractC3504kArr) {
        this(cls, null, null, 0L, null, supplier, null, abstractC3504kArr);
    }

    public C3629v3(Class cls, String str, String str2, long j9, JSONSchema jSONSchema, Supplier<T> supplier, Function function, AbstractC3504k... abstractC3504kArr) throws SecurityException {
        super(cls, supplier, str2, j9, jSONSchema, function);
        Constructor constructorM7821z = cls == null ? null : BeanUtils.m7821z(cls, true);
        this.f6922s = constructorM7821z;
        if (constructorM7821z != null) {
            constructorM7821z.setAccessible(true);
        }
        if (str == null || str.isEmpty()) {
            this.f6915l = C7585p2.f23450x;
            this.f6916m = InterfaceC3618u3.f6899a;
        } else {
            this.f6915l = str;
            this.f6916m = C3753x.m7964a(str);
        }
        this.f6917n = abstractC3504kArr;
        int length = abstractC3504kArr.length;
        long[] jArr = new long[length];
        int length2 = abstractC3504kArr.length;
        long[] jArr2 = new long[length2];
        for (int i9 = 0; i9 < abstractC3504kArr.length; i9++) {
            AbstractC3504k abstractC3504k = abstractC3504kArr[i9];
            String str3 = abstractC3504k.f6543b;
            jArr[i9] = abstractC3504k.f6554m;
            jArr2[i9] = abstractC3504k.f6555n;
            if (abstractC3504k.m7602F()) {
                this.f6332h = abstractC3504k;
            }
            if (abstractC3504k.f6550i != null) {
                this.f6333i = true;
            }
        }
        long[] jArrCopyOf = Arrays.copyOf(jArr, length);
        this.f6918o = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
        this.f6919p = new short[jArrCopyOf.length];
        for (int i10 = 0; i10 < length; i10++) {
            this.f6919p[Arrays.binarySearch(this.f6918o, jArr[i10])] = (short) i10;
        }
        long[] jArrCopyOf2 = Arrays.copyOf(jArr2, length2);
        this.f6920q = jArrCopyOf2;
        Arrays.sort(jArrCopyOf2);
        this.f6921r = new short[jArrCopyOf2.length];
        for (int i11 = 0; i11 < length2; i11++) {
            this.f6921r[Arrays.binarySearch(this.f6920q, jArr2[i11])] = (short) i11;
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: A */
    public final long mo6460A() {
        return this.f6916m;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: D */
    public T mo6461D(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (!this.f6334j) {
            jSONReader.m6852o0(this.f6326b);
        }
        jSONReader.mo6837k1('[');
        T t9 = (T) this.f6327c.get();
        for (AbstractC3504k abstractC3504k : this.f6917n) {
            abstractC3504k.mo7406I(jSONReader, t9);
        }
        if (!jSONReader.mo6837k1(']')) {
            throw new JSONException(jSONReader.mo6765K0("array to bean end error"));
        }
        jSONReader.mo6837k1(',');
        Function function = this.f6328d;
        return function != null ? (T) function.apply(t9) : t9;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: I */
    public T mo6462I(long j9) {
        Constructor constructor;
        if (this.f6923t && (constructor = this.f6922s) != null) {
            try {
                T t9 = (T) constructor.newInstance(null);
                if (this.f6333i) {
                    mo7495j(t9);
                }
                return t9;
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
                throw new JSONException("create instance error, " + this.f6326b, e10);
            }
        }
        try {
            T t10 = (T) m7698z(j9);
            if (!this.f6333i) {
                return t10;
            }
            mo7495j(t10);
            return t10;
        } catch (InstantiationException e11) {
            this.f6923t = true;
            Constructor constructor2 = this.f6922s;
            if (constructor2 == null) {
                throw new JSONException("create instance error, " + this.f6326b, e11);
            }
            try {
                T t11 = (T) constructor2.newInstance(null);
                if (this.f6333i) {
                    mo7495j(t11);
                }
                return t11;
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e12) {
                throw new JSONException("create instance error, " + this.f6326b, e12);
            }
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: Q */
    public final String mo6467Q() {
        return this.f6915l;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: S */
    public T mo6468S(JSONReader jSONReader, Type type, Object obj, long j9) {
        AbstractC3504k[] abstractC3504kArr;
        if (!this.f6334j) {
            jSONReader.m6852o0(this.f6326b);
        }
        InterfaceC3618u3 interfaceC3618u3M7494h = m7494h(jSONReader, this.f6326b, this.f6329e | j9);
        if (interfaceC3618u3M7494h != null && interfaceC3618u3M7494h != this && interfaceC3618u3M7494h.mo6471f() != this.f6326b) {
            return (T) interfaceC3618u3M7494h.mo6468S(jSONReader, type, obj, j9);
        }
        int iMo6859p3 = jSONReader.mo6859p3();
        T tMo6462I = mo6462I(0L);
        int i9 = 0;
        while (true) {
            abstractC3504kArr = this.f6917n;
            if (i9 >= abstractC3504kArr.length) {
                break;
            }
            if (i9 < iMo6859p3) {
                abstractC3504kArr[i9].mo7406I(jSONReader, tMo6462I);
            }
            i9++;
        }
        for (int length = abstractC3504kArr.length; length < iMo6859p3; length++) {
            jSONReader.mo6855o3();
        }
        Function function = this.f6328d;
        return function != null ? (T) function.apply(tMo6462I) : tMo6462I;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: b */
    public final long mo6469b() {
        return this.f6329e;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: i */
    public final Function mo6473i() {
        return this.f6328d;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5
    /* renamed from: j */
    public void mo7495j(T t9) {
        for (AbstractC3504k abstractC3504k : this.f6917n) {
            Object obj = abstractC3504k.f6550i;
            if (obj != null) {
                abstractC3504k.mo7409i(t9, obj);
            }
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: k */
    public AbstractC3504k mo6474k(long j9) {
        int iBinarySearch = Arrays.binarySearch(this.f6918o, j9);
        if (iBinarySearch < 0) {
            return null;
        }
        return this.f6917n[this.f6919p[iBinarySearch]];
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: n */
    public AbstractC3504k mo6475n(long j9) {
        int iBinarySearch = Arrays.binarySearch(this.f6920q, j9);
        if (iBinarySearch < 0) {
            return null;
        }
        return this.f6917n[this.f6921r[iBinarySearch]];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: z */
    public Object m7698z(long j9) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Constructor constructor;
        if ((j9 & JSONReader.Feature.UseDefaultConstructorAsPossible.mask) == 0 || (constructor = this.f6922s) == null || constructor.getParameterCount() != 0) {
            Supplier<T> supplier = this.f6327c;
            if (supplier != null) {
                return supplier.get();
            }
            throw new JSONException("create instance error, " + this.f6326b);
        }
        try {
            Object objNewInstance = this.f6922s.newInstance(null);
            if (this.f6333i) {
                mo7495j(objNewInstance);
            }
            return objNewInstance;
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
            throw new JSONException("create instance error, " + this.f6326b, e10);
        }
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3429d5, com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public T mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6857p1()) {
            return null;
        }
        InterfaceC3618u3 interfaceC3618u3Mo6840l0 = jSONReader.mo6840l0(this.f6326b, this.f6331g, this.f6329e | j9);
        if (interfaceC3618u3Mo6840l0 != null && interfaceC3618u3Mo6840l0.mo6471f() != this.f6326b) {
            return (T) interfaceC3618u3Mo6840l0.mo6463K(jSONReader, type, obj, j9);
        }
        if (!this.f6334j) {
            jSONReader.m6852o0(this.f6326b);
        }
        if (jSONReader.mo6767L0()) {
            if (jSONReader.m6808b1()) {
                return mo6468S(jSONReader, type, obj, j9);
            }
            throw new JSONException(jSONReader.mo6765K0("expect object, but " + C3347i.m7273M(jSONReader.mo6755F0())));
        }
        jSONReader.mo6864r1();
        int i9 = 0;
        T tMo6462I = null;
        while (!jSONReader.mo6861q1()) {
            long jMo6854o2 = jSONReader.mo6854o2();
            if (jMo6854o2 == this.f6916m && i9 == 0) {
                long jMo6833i3 = jSONReader.mo6833i3();
                JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
                InterfaceC3618u3 interfaceC3618u3Mo6482w = mo6482w(c3311bM6871t0, jMo6833i3);
                if (interfaceC3618u3Mo6482w == null) {
                    String strMo6751D0 = jSONReader.mo6751D0();
                    InterfaceC3618u3 interfaceC3618u3M6906n = c3311bM6871t0.m6906n(strMo6751D0, null);
                    if (interfaceC3618u3M6906n != null) {
                        interfaceC3618u3Mo6482w = interfaceC3618u3M6906n;
                    } else {
                        throw new JSONException(jSONReader.mo6765K0("auotype not support : " + strMo6751D0));
                    }
                }
                if (interfaceC3618u3Mo6482w != this) {
                    jSONReader.m6843l3(true);
                    return (T) interfaceC3618u3Mo6482w.mo6463K(jSONReader, type, obj, j9);
                }
            } else if (jMo6854o2 != 0) {
                AbstractC3504k abstractC3504kMo6474k = mo6474k(jMo6854o2);
                if (abstractC3504kMo6474k == null && jSONReader.m6817e1(this.f6329e | j9)) {
                    long jMo6889z0 = jSONReader.mo6889z0();
                    if (jMo6889z0 != jMo6854o2) {
                        abstractC3504kMo6474k = mo6475n(jMo6889z0);
                    }
                }
                if (abstractC3504kMo6474k == null) {
                    m7496l(jSONReader, tMo6462I);
                } else {
                    if (tMo6462I == null) {
                        tMo6462I = mo6462I(jSONReader.m6871t0().m6902j() | j9);
                    }
                    abstractC3504kMo6474k.mo7406I(jSONReader, tMo6462I);
                }
            }
            i9++;
        }
        if (tMo6462I == null) {
            tMo6462I = mo6462I(jSONReader.m6871t0().m6902j() | j9);
        }
        JSONSchema jSONSchema = this.f6335k;
        if (jSONSchema != null) {
            jSONSchema.m7736j(tMo6462I);
        }
        return tMo6462I;
    }

    /* renamed from: t */
    public Object m7696t(JSONReader jSONReader, Class cls, long j9) {
        long jMo6826g3 = jSONReader.mo6826g3();
        JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
        InterfaceC3618u3 interfaceC3618u3M6905m = c3311bM6871t0.m6905m(jMo6826g3);
        if (interfaceC3618u3M6905m == null) {
            String strMo6751D0 = jSONReader.mo6751D0();
            InterfaceC3618u3 interfaceC3618u3M6907o = c3311bM6871t0.m6907o(strMo6751D0, cls, this.f6329e | j9 | c3311bM6871t0.m6902j());
            if (interfaceC3618u3M6907o != null) {
                interfaceC3618u3M6905m = interfaceC3618u3M6907o;
            } else {
                throw new JSONException(jSONReader.mo6765K0("auotype not support : " + strMo6751D0));
            }
        }
        return interfaceC3618u3M6905m.mo6470e(jSONReader, null, null, j9);
    }

    /* renamed from: y */
    public T m7697y(JSONReader jSONReader) {
        InterfaceC3618u3 interfaceC3618u3;
        long jMo6826g3 = jSONReader.mo6826g3();
        JSONReader.C3311b c3311bM6871t0 = jSONReader.m6871t0();
        InterfaceC3618u3 interfaceC3618u3Mo6482w = mo6482w(c3311bM6871t0, jMo6826g3);
        if (interfaceC3618u3Mo6482w == null) {
            String strMo6751D0 = jSONReader.mo6751D0();
            InterfaceC3618u3 interfaceC3618u3M6906n = c3311bM6871t0.m6906n(strMo6751D0, null);
            if (interfaceC3618u3M6906n != null) {
                interfaceC3618u3 = interfaceC3618u3M6906n;
            } else {
                throw new JSONException(jSONReader.mo6765K0("auotype not support : " + strMo6751D0));
            }
        } else {
            interfaceC3618u3 = interfaceC3618u3Mo6482w;
        }
        return (T) interfaceC3618u3.mo6463K(jSONReader, null, null, this.f6329e);
    }
}
