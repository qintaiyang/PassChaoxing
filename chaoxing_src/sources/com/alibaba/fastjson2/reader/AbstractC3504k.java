package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3316a0;
import com.alibaba.fastjson2.C3363m;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.C3715d0;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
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
import p408z0.C7865c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3504k<T> implements Comparable<AbstractC3504k> {

    /* renamed from: a */
    public final int f6542a;

    /* renamed from: b */
    public final String f6543b;

    /* renamed from: c */
    public final Class f6544c;

    /* renamed from: d */
    public final Type f6545d;

    /* renamed from: e */
    public final long f6546e;

    /* renamed from: f */
    public final String f6547f;

    /* renamed from: g */
    public final Method f6548g;

    /* renamed from: h */
    public final Field f6549h;

    /* renamed from: i */
    public final Object f6550i;

    /* renamed from: j */
    public final Locale f6551j;

    /* renamed from: k */
    public final JSONSchema f6552k;

    /* renamed from: l */
    public final boolean f6553l;

    /* renamed from: m */
    public final long f6554m;

    /* renamed from: n */
    public final long f6555n;

    /* renamed from: o */
    public volatile InterfaceC3618u3 f6556o;

    /* renamed from: p */
    public volatile JSONPath f6557p;

    /* renamed from: q */
    public final boolean f6558q;

    /* renamed from: r */
    public Type f6559r;

    /* renamed from: s */
    public Class f6560s;

    /* renamed from: t */
    public volatile InterfaceC3618u3 f6561t;

    public AbstractC3504k(String str, Type type) {
        this(str, type, C3745s0.m7908f(type), 0, 0L, null, null, null, null, null, null);
    }

    /* renamed from: C */
    public boolean mo7601C() {
        return false;
    }

    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) {
        return null;
    }

    /* renamed from: I */
    public abstract void mo7406I(JSONReader jSONReader, T t9);

    /* renamed from: i */
    public abstract void mo7409i(T t9, Object obj);

    /* renamed from: u */
    public InterfaceC3618u3 mo7610u() {
        return null;
    }

    public AbstractC3504k(String str, Type type, Class cls, int i9, long j9, String str2, Object obj) {
        this.f6543b = str;
        this.f6545d = type;
        this.f6544c = cls;
        this.f6553l = cls != null && (Serializable.class.isAssignableFrom(cls) || !Modifier.isInterface(cls.getModifiers()));
        this.f6546e = j9;
        this.f6554m = C3753x.m7964a(str);
        this.f6555n = C3753x.m7966c(str);
        this.f6542a = i9;
        this.f6547f = str2;
        this.f6551j = null;
        this.f6550i = obj;
        this.f6552k = null;
        this.f6548g = null;
        this.f6549h = null;
        this.f6558q = BeanUtils.m7774O(null, cls);
    }

    /* renamed from: t */
    public static InterfaceC3618u3 m7600t(Type type, Class cls, String str, Locale locale) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        String typeName = type.getTypeName();
        typeName.getClass();
        switch (typeName) {
            case "byte[]":
            case "[B":
                return new C3512k7(str);
            case "java.sql.Date":
                return C3715d0.m7853b((Class) type, str, locale);
            case "java.sql.Time":
                return C3715d0.m7854c((Class) type, str, locale);
            case "java.sql.Timestamp":
                return C3715d0.m7856e((Class) type, str, locale);
            default:
                if (Calendar.class.isAssignableFrom(cls)) {
                    return C3418c6.m7489V(str, locale);
                }
                if (cls == C3482i.m7576a()) {
                    return C3635v9.m7700V(str, locale);
                }
                if (cls == a1.g.a()) {
                    return new C3579q8(str, locale);
                }
                if (cls == a1.f.a()) {
                    return new C3568p8(str, locale);
                }
                if (cls == a1.e.a()) {
                    return new C3590r8(str, locale);
                }
                if (cls == C3316a0.m7113a()) {
                    return C3419c7.m7490V(str, locale);
                }
                if (cls == C3493j.m7578a()) {
                    return C3514k9.m7616c(type, str, locale);
                }
                if (cls == Date.class) {
                    return C3522l6.m7617V(str, locale);
                }
                return null;
        }
    }

    /* renamed from: A */
    public InterfaceC3618u3 mo7425A(JSONReader.C3311b c3311b) {
        if (this.f6556o != null) {
            return this.f6556o;
        }
        String str = this.f6547f;
        if (str != null && !str.isEmpty()) {
            String typeName = this.f6545d.getTypeName();
            typeName.getClass();
            switch (typeName) {
                case "java.sql.Date":
                    return C3715d0.m7853b((Class) this.f6545d, this.f6547f, this.f6551j);
                case "java.sql.Time":
                    InterfaceC3618u3 interfaceC3618u3M7854c = C3715d0.m7854c((Class) this.f6545d, this.f6547f, this.f6551j);
                    this.f6556o = interfaceC3618u3M7854c;
                    return interfaceC3618u3M7854c;
                case "java.sql.Timestamp":
                    InterfaceC3618u3 interfaceC3618u3M7856e = C3715d0.m7856e((Class) this.f6545d, this.f6547f, this.f6551j);
                    this.f6556o = interfaceC3618u3M7856e;
                    return interfaceC3618u3M7856e;
            }
        }
        InterfaceC3618u3 interfaceC3618u3M6904l = c3311b.m6904l(this.f6545d);
        this.f6556o = interfaceC3618u3M6904l;
        return interfaceC3618u3M6904l;
    }

    /* renamed from: B */
    public InterfaceC3618u3 mo7426B(JSONReader jSONReader) {
        if (this.f6556o != null) {
            return this.f6556o;
        }
        String str = this.f6547f;
        if (str != null && !str.isEmpty()) {
            String typeName = this.f6545d.getTypeName();
            typeName.getClass();
            switch (typeName) {
                case "java.sql.Date":
                    return C3715d0.m7853b((Class) this.f6545d, this.f6547f, this.f6551j);
                case "java.sql.Time":
                    InterfaceC3618u3 interfaceC3618u3M7854c = C3715d0.m7854c((Class) this.f6545d, this.f6547f, this.f6551j);
                    this.f6556o = interfaceC3618u3M7854c;
                    return interfaceC3618u3M7854c;
                case "java.sql.Timestamp":
                    InterfaceC3618u3 interfaceC3618u3M7856e = C3715d0.m7856e((Class) this.f6545d, this.f6547f, this.f6551j);
                    this.f6556o = interfaceC3618u3M7856e;
                    return interfaceC3618u3M7856e;
            }
        }
        InterfaceC3618u3 interfaceC3618u3M6746B0 = jSONReader.m6746B0(this.f6545d);
        this.f6556o = interfaceC3618u3M6746B0;
        return interfaceC3618u3M6746B0;
    }

    /* renamed from: F */
    public boolean m7602F() {
        return (this.f6546e & C7865c.f24529p) != 0;
    }

    /* renamed from: m */
    public void m7604m(T t9) {
        Object obj = this.f6550i;
        if (obj != null) {
            mo7409i(t9, obj);
        }
    }

    /* renamed from: o */
    public void m7606o(JSONReader jSONReader, Object obj, String str) {
        JSONPath jSONPathM6641B;
        if (this.f6557p == null || !this.f6557p.toString().equals(str)) {
            jSONPathM6641B = JSONPath.m6641B(str);
            this.f6557p = jSONPathM6641B;
        } else {
            jSONPathM6641B = this.f6557p;
        }
        jSONReader.m6803a(this, obj, jSONPathM6641B);
    }

    /* renamed from: p */
    public void m7607p(JSONReader jSONReader, Collection collection, int i9, String str) {
        JSONPath jSONPathM6641B;
        if (this.f6557p == null || !this.f6557p.toString().equals(str)) {
            jSONPathM6641B = JSONPath.m6641B(str);
            this.f6557p = jSONPathM6641B;
        } else {
            jSONPathM6641B = this.f6557p;
        }
        jSONReader.m6807b(collection, i9, jSONPathM6641B);
    }

    /* renamed from: r */
    public InterfaceC3618u3 mo7582r(JSONReader jSONReader) {
        if (!jSONReader.mo6834j1(InterfaceC3351j.a.f6096c)) {
            return null;
        }
        long jMo6826g3 = jSONReader.mo6826g3();
        if (!jSONReader.m6804a1(this.f6546e)) {
            throw new JSONException(jSONReader.mo6765K0("autoType not support input " + jSONReader.mo6751D0()));
        }
        InterfaceC3618u3 interfaceC3618u3M6905m = jSONReader.m6871t0().m6905m(jMo6826g3);
        if (interfaceC3618u3M6905m == null) {
            interfaceC3618u3M6905m = jSONReader.m6871t0().m6907o(jSONReader.mo6751D0(), this.f6544c, this.f6546e);
        }
        if (interfaceC3618u3M6905m != null) {
            return interfaceC3618u3M6905m;
        }
        throw new JSONException("auotype not support : " + jSONReader.mo6751D0());
    }

    @Override // java.lang.Comparable
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public int compareTo(AbstractC3504k abstractC3504k) {
        Class<?> declaringClass;
        Class<?> declaringClass2;
        int iCompareTo = this.f6543b.compareTo(abstractC3504k.f6543b);
        if (iCompareTo != 0) {
            int i9 = this.f6542a;
            int i10 = abstractC3504k.f6542a;
            if (i9 < i10) {
                return -1;
            }
            if (i9 > i10) {
                return 1;
            }
            return iCompareTo;
        }
        int i11 = mo7601C() == abstractC3504k.mo7601C() ? 0 : mo7601C() ? 1 : -1;
        if (i11 == 0) {
            Member member = this.f6549h;
            if (member == null) {
                member = this.f6548g;
            }
            Member member2 = abstractC3504k.f6549h;
            if (member2 == null) {
                member2 = abstractC3504k.f6548g;
            }
            if (member != null && member2 != null && member.getClass() != member2.getClass() && (declaringClass2 = member.getDeclaringClass()) != (declaringClass = member2.getDeclaringClass()) && declaringClass2 != null && declaringClass != null) {
                if (declaringClass2.isAssignableFrom(declaringClass)) {
                    return 1;
                }
                if (declaringClass.isAssignableFrom(declaringClass2)) {
                    return -1;
                }
            }
            Field field = this.f6549h;
            if (field != null && abstractC3504k.f6549h != null) {
                Class<?> declaringClass3 = field.getDeclaringClass();
                Class<?> declaringClass4 = abstractC3504k.f6549h.getDeclaringClass();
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
            Method method = this.f6548g;
            if (method != null && abstractC3504k.f6548g != null) {
                Class<?> declaringClass5 = method.getDeclaringClass();
                Class<?> declaringClass6 = abstractC3504k.f6548g.getDeclaringClass();
                for (Class<? super Object> superclass2 = declaringClass5.getSuperclass(); superclass2 != null && superclass2 != Object.class; superclass2 = superclass2.getSuperclass()) {
                    if (superclass2 == declaringClass6) {
                        return -1;
                    }
                }
                do {
                    declaringClass6 = declaringClass6.getSuperclass();
                    if (declaringClass6 == null || declaringClass6 == Object.class) {
                        if (C3363m.m7350a(this.f6548g) == 1 && C3363m.m7350a(abstractC3504k.f6548g) == 1) {
                            Class<?> cls = this.f6548g.getParameterTypes()[0];
                            Class<?> cls2 = abstractC3504k.f6548g.getParameterTypes()[0];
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
            InterfaceC3618u3 interfaceC3618u3Mo7610u = mo7610u();
            InterfaceC3618u3 interfaceC3618u3Mo7610u2 = abstractC3504k.mo7610u();
            if (interfaceC3618u3Mo7610u != null && interfaceC3618u3Mo7610u2 == null) {
                return -1;
            }
            if (interfaceC3618u3Mo7610u == null && interfaceC3618u3Mo7610u2 != null) {
                return 1;
            }
        }
        return i11;
    }

    public String toString() {
        Member member = this.f6548g;
        if (member == null) {
            member = this.f6549h;
        }
        return member != null ? member.getName() : this.f6543b;
    }

    /* renamed from: v */
    public Class m7611v() {
        Type type = this.f6559r;
        if (type == null) {
            return null;
        }
        if (this.f6560s == null) {
            this.f6560s = C3745s0.m7908f(type);
        }
        return this.f6560s;
    }

    /* renamed from: x */
    public InterfaceC3618u3 m7612x(JSONReader.C3311b c3311b) {
        if (this.f6561t != null) {
            return this.f6561t;
        }
        InterfaceC3618u3 interfaceC3618u3M6904l = c3311b.m6904l(this.f6559r);
        this.f6561t = interfaceC3618u3M6904l;
        return interfaceC3618u3M6904l;
    }

    /* renamed from: z */
    public Type m7614z() {
        return this.f6559r;
    }

    /* renamed from: G */
    public void mo7603G(JSONReader jSONReader, Object obj) {
        jSONReader.mo6855o3();
    }

    /* renamed from: L */
    public void mo7432L(JSONReader jSONReader, T t9) {
        mo7406I(jSONReader, t9);
    }

    /* renamed from: a */
    public void mo7549a(T t9, byte b2) {
        mo7409i(t9, Byte.valueOf(b2));
    }

    /* renamed from: b */
    public void mo7580b(T t9, char c10) {
        mo7409i(t9, Character.valueOf(c10));
    }

    /* renamed from: c */
    public void mo7429c(T t9, double d10) {
        mo7409i(t9, Double.valueOf(d10));
    }

    /* renamed from: d */
    public void mo7430d(T t9, float f10) {
        mo7409i(t9, Float.valueOf(f10));
    }

    /* renamed from: e */
    public void mo7407e(T t9, int i9) {
        mo7409i(t9, Integer.valueOf(i9));
    }

    /* renamed from: h */
    public void mo7408h(T t9, long j9) {
        mo7409i(t9, Long.valueOf(j9));
    }

    /* renamed from: j */
    public void mo7431j(T t9, short s9) {
        mo7409i(t9, Short.valueOf(s9));
    }

    /* renamed from: k */
    public void mo7424k(T t9, boolean z9) {
        mo7409i(t9, Boolean.valueOf(z9));
    }

    /* renamed from: q */
    public void m7608q(JSONReader jSONReader, List list, int i9, String str) {
        jSONReader.m6807b(list, i9, JSONPath.m6641B(str));
    }

    /* renamed from: w */
    public long mo7583w() {
        Class clsM7611v = m7611v();
        if (clsM7611v == null) {
            return 0L;
        }
        return C3753x.m7964a(clsM7611v.getName());
    }

    /* renamed from: y */
    public InterfaceC3618u3 mo7613y(JSONReader jSONReader) {
        return m7612x(jSONReader.m6871t0());
    }

    public AbstractC3504k(String str, Type type, Class cls, int i9, long j9, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, Field field) {
        Class<?> declaringClass;
        this.f6543b = str;
        this.f6545d = type;
        this.f6544c = cls;
        this.f6553l = cls != null && (Serializable.class.isAssignableFrom(cls) || Modifier.isInterface(cls.getModifiers()));
        this.f6546e = j9;
        this.f6554m = C3753x.m7964a(str);
        this.f6555n = C3753x.m7966c(str);
        this.f6542a = i9;
        this.f6547f = str2;
        this.f6551j = locale;
        this.f6550i = obj;
        this.f6552k = jSONSchema;
        this.f6548g = method;
        this.f6549h = field;
        if (method != null) {
            declaringClass = method.getDeclaringClass();
        } else {
            declaringClass = field != null ? field.getDeclaringClass() : null;
        }
        this.f6558q = BeanUtils.m7774O(declaringClass, cls);
    }

    /* renamed from: n */
    public void mo7605n(Object obj, String str, Object obj2) {
    }
}
