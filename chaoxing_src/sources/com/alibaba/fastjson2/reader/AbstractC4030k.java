package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3842a0;
import com.alibaba.fastjson2.C3889m;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C4241d0;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p002a1.C0027e;
import p002a1.C0029f;
import p002a1.C0031g;
import p1141z0.C41821c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4030k<T> implements Comparable<AbstractC4030k> {

    /* renamed from: a */
    public final int f8269a;

    /* renamed from: b */
    public final String f8270b;

    /* renamed from: c */
    public final Class f8271c;

    /* renamed from: d */
    public final Type f8272d;

    /* renamed from: e */
    public final long f8273e;

    /* renamed from: f */
    public final String f8274f;

    /* renamed from: g */
    public final Method f8275g;

    /* renamed from: h */
    public final Field f8276h;

    /* renamed from: i */
    public final Object f8277i;

    /* renamed from: j */
    public final Locale f8278j;

    /* renamed from: k */
    public final JSONSchema f8279k;

    /* renamed from: l */
    public final boolean f8280l;

    /* renamed from: m */
    public final long f8281m;

    /* renamed from: n */
    public final long f8282n;

    /* renamed from: o */
    public volatile InterfaceC4144u3 f8283o;

    /* renamed from: p */
    public volatile JSONPath f8284p;

    /* renamed from: q */
    public final boolean f8285q;

    /* renamed from: r */
    public Type f8286r;

    /* renamed from: s */
    public Class f8287s;

    /* renamed from: t */
    public volatile InterfaceC4144u3 f8288t;

    public AbstractC4030k(String str, Type type) {
        this(str, type, C4271s0.m11190f(type), 0, 0L, null, null, null, null, null, null);
    }

    /* renamed from: C */
    public boolean mo10883C() {
        return false;
    }

    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) {
        return null;
    }

    /* renamed from: I */
    public abstract void mo10688I(JSONReader jSONReader, T t11);

    /* renamed from: i */
    public abstract void mo10691i(T t11, Object obj);

    /* renamed from: u */
    public InterfaceC4144u3 mo10892u() {
        return null;
    }

    public AbstractC4030k(String str, Type type, Class cls, int i11, long j11, String str2, Object obj) {
        this.f8270b = str;
        this.f8272d = type;
        this.f8271c = cls;
        this.f8280l = cls != null && (Serializable.class.isAssignableFrom(cls) || !Modifier.isInterface(cls.getModifiers()));
        this.f8273e = j11;
        this.f8281m = C4279x.m11246a(str);
        this.f8282n = C4279x.m11248c(str);
        this.f8269a = i11;
        this.f8274f = str2;
        this.f8278j = null;
        this.f8277i = obj;
        this.f8279k = null;
        this.f8275g = null;
        this.f8276h = null;
        this.f8285q = BeanUtils.m11056O(null, cls);
    }

    /* renamed from: t */
    public static InterfaceC4144u3 m10882t(Type type, Class cls, String str, Locale locale) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        String typeName = type.getTypeName();
        typeName.getClass();
        switch (typeName) {
            case "byte[]":
            case "[B":
                return new C4038k7(str);
            case "java.sql.Date":
                return C4241d0.m11135b((Class) type, str, locale);
            case "java.sql.Time":
                return C4241d0.m11136c((Class) type, str, locale);
            case "java.sql.Timestamp":
                return C4241d0.m11138e((Class) type, str, locale);
            default:
                if (Calendar.class.isAssignableFrom(cls)) {
                    return C3944c6.m10771V(str, locale);
                }
                if (cls == C4008i.m10858a()) {
                    return C4161v9.m10982V(str, locale);
                }
                if (cls == C0031g.m117a()) {
                    return new C4105q8(str, locale);
                }
                if (cls == C0029f.m108a()) {
                    return new C4094p8(str, locale);
                }
                if (cls == C0027e.m107a()) {
                    return new C4116r8(str, locale);
                }
                if (cls == C3842a0.m10395a()) {
                    return C3945c7.m10772V(str, locale);
                }
                if (cls == C4019j.m10860a()) {
                    return C4040k9.m10898c(type, str, locale);
                }
                if (cls == Date.class) {
                    return C4048l6.m10899V(str, locale);
                }
                return null;
        }
    }

    /* renamed from: A */
    public InterfaceC4144u3 mo10707A(JSONReader.C3837b c3837b) {
        if (this.f8283o != null) {
            return this.f8283o;
        }
        String str = this.f8274f;
        if (str != null && !str.isEmpty()) {
            String typeName = this.f8272d.getTypeName();
            typeName.getClass();
            switch (typeName) {
                case "java.sql.Date":
                    return C4241d0.m11135b((Class) this.f8272d, this.f8274f, this.f8278j);
                case "java.sql.Time":
                    InterfaceC4144u3 interfaceC4144u3M11136c = C4241d0.m11136c((Class) this.f8272d, this.f8274f, this.f8278j);
                    this.f8283o = interfaceC4144u3M11136c;
                    return interfaceC4144u3M11136c;
                case "java.sql.Timestamp":
                    InterfaceC4144u3 interfaceC4144u3M11138e = C4241d0.m11138e((Class) this.f8272d, this.f8274f, this.f8278j);
                    this.f8283o = interfaceC4144u3M11138e;
                    return interfaceC4144u3M11138e;
            }
        }
        InterfaceC4144u3 interfaceC4144u3M10186l = c3837b.m10186l(this.f8272d);
        this.f8283o = interfaceC4144u3M10186l;
        return interfaceC4144u3M10186l;
    }

    /* renamed from: B */
    public InterfaceC4144u3 mo10708B(JSONReader jSONReader) {
        if (this.f8283o != null) {
            return this.f8283o;
        }
        String str = this.f8274f;
        if (str != null && !str.isEmpty()) {
            String typeName = this.f8272d.getTypeName();
            typeName.getClass();
            switch (typeName) {
                case "java.sql.Date":
                    return C4241d0.m11135b((Class) this.f8272d, this.f8274f, this.f8278j);
                case "java.sql.Time":
                    InterfaceC4144u3 interfaceC4144u3M11136c = C4241d0.m11136c((Class) this.f8272d, this.f8274f, this.f8278j);
                    this.f8283o = interfaceC4144u3M11136c;
                    return interfaceC4144u3M11136c;
                case "java.sql.Timestamp":
                    InterfaceC4144u3 interfaceC4144u3M11138e = C4241d0.m11138e((Class) this.f8272d, this.f8274f, this.f8278j);
                    this.f8283o = interfaceC4144u3M11138e;
                    return interfaceC4144u3M11138e;
            }
        }
        InterfaceC4144u3 interfaceC4144u3M10028B0 = jSONReader.m10028B0(this.f8272d);
        this.f8283o = interfaceC4144u3M10028B0;
        return interfaceC4144u3M10028B0;
    }

    /* renamed from: F */
    public boolean m10884F() {
        return (this.f8273e & C41821c.f151789p) != 0;
    }

    /* renamed from: m */
    public void m10886m(T t11) {
        Object obj = this.f8277i;
        if (obj != null) {
            mo10691i(t11, obj);
        }
    }

    /* renamed from: o */
    public void m10888o(JSONReader jSONReader, Object obj, String str) {
        JSONPath jSONPathM9923B;
        if (this.f8284p == null || !this.f8284p.toString().equals(str)) {
            jSONPathM9923B = JSONPath.m9923B(str);
            this.f8284p = jSONPathM9923B;
        } else {
            jSONPathM9923B = this.f8284p;
        }
        jSONReader.m10085a(this, obj, jSONPathM9923B);
    }

    /* renamed from: p */
    public void m10889p(JSONReader jSONReader, Collection collection, int i11, String str) {
        JSONPath jSONPathM9923B;
        if (this.f8284p == null || !this.f8284p.toString().equals(str)) {
            jSONPathM9923B = JSONPath.m9923B(str);
            this.f8284p = jSONPathM9923B;
        } else {
            jSONPathM9923B = this.f8284p;
        }
        jSONReader.m10089b(collection, i11, jSONPathM9923B);
    }

    /* renamed from: r */
    public InterfaceC4144u3 mo10864r(JSONReader jSONReader) {
        if (!jSONReader.mo10116j1(InterfaceC3877j.a.f7823c)) {
            return null;
        }
        long jMo10108g3 = jSONReader.mo10108g3();
        if (!jSONReader.m10086a1(this.f8273e)) {
            throw new JSONException(jSONReader.mo10047K0("autoType not support input " + jSONReader.mo10033D0()));
        }
        InterfaceC4144u3 interfaceC4144u3M10187m = jSONReader.m10153t0().m10187m(jMo10108g3);
        if (interfaceC4144u3M10187m == null) {
            interfaceC4144u3M10187m = jSONReader.m10153t0().m10189o(jSONReader.mo10033D0(), this.f8271c, this.f8273e);
        }
        if (interfaceC4144u3M10187m != null) {
            return interfaceC4144u3M10187m;
        }
        throw new JSONException("auotype not support : " + jSONReader.mo10033D0());
    }

    @Override // java.lang.Comparable
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractC4030k abstractC4030k) {
        Class<?> declaringClass;
        Class<?> declaringClass2;
        int iCompareTo = this.f8270b.compareTo(abstractC4030k.f8270b);
        if (iCompareTo != 0) {
            int i11 = this.f8269a;
            int i12 = abstractC4030k.f8269a;
            if (i11 < i12) {
                return -1;
            }
            if (i11 > i12) {
                return 1;
            }
            return iCompareTo;
        }
        int i13 = mo10883C() == abstractC4030k.mo10883C() ? 0 : mo10883C() ? 1 : -1;
        if (i13 == 0) {
            Member member = this.f8276h;
            if (member == null) {
                member = this.f8275g;
            }
            Member member2 = abstractC4030k.f8276h;
            if (member2 == null) {
                member2 = abstractC4030k.f8275g;
            }
            if (member != null && member2 != null && member.getClass() != member2.getClass() && (declaringClass2 = member.getDeclaringClass()) != (declaringClass = member2.getDeclaringClass()) && declaringClass2 != null && declaringClass != null) {
                if (declaringClass2.isAssignableFrom(declaringClass)) {
                    return 1;
                }
                if (declaringClass.isAssignableFrom(declaringClass2)) {
                    return -1;
                }
            }
            Field field = this.f8276h;
            if (field != null && abstractC4030k.f8276h != null) {
                Class<?> declaringClass3 = field.getDeclaringClass();
                Class<?> declaringClass4 = abstractC4030k.f8276h.getDeclaringClass();
                for (Class<? super Object> superclass = declaringClass3.getSuperclass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                    if (superclass == declaringClass4) {
                        return 1;
                    }
                }
                do {
                    declaringClass4 = declaringClass4.getSuperclass();
                    if (declaringClass4 == null || declaringClass4 == Object.class) {
                    }
                } while (declaringClass4 != declaringClass3);
                return -1;
            }
            Method method = this.f8275g;
            if (method != null && abstractC4030k.f8275g != null) {
                Class<?> declaringClass5 = method.getDeclaringClass();
                Class<?> declaringClass6 = abstractC4030k.f8275g.getDeclaringClass();
                for (Class<? super Object> superclass2 = declaringClass5.getSuperclass(); superclass2 != null && superclass2 != Object.class; superclass2 = superclass2.getSuperclass()) {
                    if (superclass2 == declaringClass6) {
                        return -1;
                    }
                }
                do {
                    declaringClass6 = declaringClass6.getSuperclass();
                    if (declaringClass6 == null || declaringClass6 == Object.class) {
                        if (C3889m.m10632a(this.f8275g) == 1 && C3889m.m10632a(abstractC4030k.f8275g) == 1) {
                            Class<?> cls = this.f8275g.getParameterTypes()[0];
                            Class<?> cls2 = abstractC4030k.f8275g.getParameterTypes()[0];
                            if (cls.isAssignableFrom(cls2)) {
                                return 1;
                            }
                            if (cls2.isAssignableFrom(cls)) {
                                return -1;
                            }
                            boolean zIsEnum = cls.isEnum();
                            Class<?> cls3 = Integer.TYPE;
                            if (zIsEnum && (cls2 == Integer.class || cls2 == cls3)) {
                                return 1;
                            }
                            if (cls2.isEnum() && (cls == Integer.class || cls == cls3)) {
                                return -1;
                            }
                        }
                    }
                } while (declaringClass6 != declaringClass5);
                return 1;
            }
            InterfaceC4144u3 interfaceC4144u3Mo10892u = mo10892u();
            InterfaceC4144u3 interfaceC4144u3Mo10892u2 = abstractC4030k.mo10892u();
            if (interfaceC4144u3Mo10892u != null && interfaceC4144u3Mo10892u2 == null) {
                return -1;
            }
            if (interfaceC4144u3Mo10892u == null && interfaceC4144u3Mo10892u2 != null) {
                return 1;
            }
        }
        return i13;
    }

    public String toString() {
        Member member = this.f8275g;
        if (member == null) {
            member = this.f8276h;
        }
        return member != null ? member.getName() : this.f8270b;
    }

    /* renamed from: v */
    public Class m10893v() {
        Type type = this.f8286r;
        if (type == null) {
            return null;
        }
        if (this.f8287s == null) {
            this.f8287s = C4271s0.m11190f(type);
        }
        return this.f8287s;
    }

    /* renamed from: x */
    public InterfaceC4144u3 m10894x(JSONReader.C3837b c3837b) {
        if (this.f8288t != null) {
            return this.f8288t;
        }
        InterfaceC4144u3 interfaceC4144u3M10186l = c3837b.m10186l(this.f8286r);
        this.f8288t = interfaceC4144u3M10186l;
        return interfaceC4144u3M10186l;
    }

    /* renamed from: z */
    public Type m10896z() {
        return this.f8286r;
    }

    /* renamed from: G */
    public void mo10885G(JSONReader jSONReader, Object obj) {
        jSONReader.mo10137o3();
    }

    /* renamed from: L */
    public void mo10714L(JSONReader jSONReader, T t11) {
        mo10688I(jSONReader, t11);
    }

    /* renamed from: a */
    public void mo10831a(T t11, byte b11) {
        mo10691i(t11, Byte.valueOf(b11));
    }

    /* renamed from: b */
    public void mo10862b(T t11, char c11) {
        mo10691i(t11, Character.valueOf(c11));
    }

    /* renamed from: c */
    public void mo10711c(T t11, double d11) {
        mo10691i(t11, Double.valueOf(d11));
    }

    /* renamed from: d */
    public void mo10712d(T t11, float f11) {
        mo10691i(t11, Float.valueOf(f11));
    }

    /* renamed from: e */
    public void mo10689e(T t11, int i11) {
        mo10691i(t11, Integer.valueOf(i11));
    }

    /* renamed from: h */
    public void mo10690h(T t11, long j11) {
        mo10691i(t11, Long.valueOf(j11));
    }

    /* renamed from: j */
    public void mo10713j(T t11, short s11) {
        mo10691i(t11, Short.valueOf(s11));
    }

    /* renamed from: k */
    public void mo10706k(T t11, boolean z11) {
        mo10691i(t11, Boolean.valueOf(z11));
    }

    /* renamed from: q */
    public void m10890q(JSONReader jSONReader, List list, int i11, String str) {
        jSONReader.m10089b(list, i11, JSONPath.m9923B(str));
    }

    /* renamed from: w */
    public long mo10865w() {
        Class clsM10893v = m10893v();
        if (clsM10893v == null) {
            return 0L;
        }
        return C4279x.m11246a(clsM10893v.getName());
    }

    /* renamed from: y */
    public InterfaceC4144u3 mo10895y(JSONReader jSONReader) {
        return m10894x(jSONReader.m10153t0());
    }

    public AbstractC4030k(String str, Type type, Class cls, int i11, long j11, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, Field field) {
        Class<?> declaringClass;
        this.f8270b = str;
        this.f8272d = type;
        this.f8271c = cls;
        this.f8280l = cls != null && (Serializable.class.isAssignableFrom(cls) || Modifier.isInterface(cls.getModifiers()));
        this.f8273e = j11;
        this.f8281m = C4279x.m11246a(str);
        this.f8282n = C4279x.m11248c(str);
        this.f8269a = i11;
        this.f8274f = str2;
        this.f8278j = locale;
        this.f8277i = obj;
        this.f8279k = jSONSchema;
        this.f8275g = method;
        this.f8276h = field;
        if (method != null) {
            declaringClass = method.getDeclaringClass();
        } else {
            declaringClass = field != null ? field.getDeclaringClass() : null;
        }
        this.f8285q = BeanUtils.m11056O(declaringClass, cls);
    }

    /* renamed from: n */
    public void mo10887n(Object obj, String str, Object obj2) {
    }
}
