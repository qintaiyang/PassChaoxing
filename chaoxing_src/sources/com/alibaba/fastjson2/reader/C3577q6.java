package com.alibaba.fastjson2.reader;

import com.alibaba.android.arouter.utils.C3209b;
import com.alibaba.fastjson2.C3363m;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.q6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3577q6 implements InterfaceC3618u3 {

    /* renamed from: b */
    public final Method f6764b;

    /* renamed from: c */
    public final Type f6765c;

    /* renamed from: d */
    public final Member f6766d;

    /* renamed from: e */
    public final Class f6767e;

    /* renamed from: f */
    public final long f6768f;

    /* renamed from: g */
    public final Enum[] f6769g;

    /* renamed from: h */
    public final Enum[] f6770h;

    /* renamed from: i */
    public long[] f6771i;

    /* renamed from: c */
    public Enum m7682c(long j9) {
        int iBinarySearch;
        if (this.f6769g != null && (iBinarySearch = Arrays.binarySearch(this.f6771i, j9)) >= 0) {
            return this.f6769g[iBinarySearch];
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        Type type2 = this.f6765c;
        int i9 = 0;
        if (type2 != null) {
            Object objMo6786U1 = jSONReader.mo6786U1(type2);
            try {
                return this.f6764b.invoke(null, objMo6786U1);
            } catch (IllegalAccessException | InvocationTargetException e10) {
                throw new JSONException(jSONReader.mo6765K0("create enum error, enumClass " + this.f6767e.getName() + ", paramValue " + objMo6786U1), e10);
            }
        }
        if (!jSONReader.mo6778R0()) {
            long jMo6833i3 = jSONReader.mo6833i3();
            Enum enumM7682c = m7682c(jMo6833i3);
            if (jMo6833i3 == -3750763034362895579L) {
                return null;
            }
            if (enumM7682c == null) {
                enumM7682c = m7682c(jSONReader.mo6889z0());
            }
            if (enumM7682c != null || !jSONReader.m6871t0().m6912t(JSONReader.Feature.ErrorOnEnumNotMatch)) {
                return enumM7682c;
            }
            throw new JSONException(jSONReader.mo6765K0("parse enum error, class " + this.f6767e.getName() + ", value " + jSONReader.mo6751D0()));
        }
        int iMo6885x2 = jSONReader.mo6885x2();
        Member member = this.f6766d;
        if (member == null) {
            return m7683h(iMo6885x2);
        }
        try {
            if (member instanceof Field) {
                Enum[] enumArr = this.f6769g;
                int length = enumArr.length;
                while (i9 < length) {
                    Enum r32 = enumArr[i9];
                    if (((Field) this.f6766d).getInt(r32) == iMo6885x2) {
                        return r32;
                    }
                    i9++;
                }
            } else {
                Method method = (Method) member;
                Enum[] enumArr2 = this.f6769g;
                int length2 = enumArr2.length;
                while (i9 < length2) {
                    Enum r42 = enumArr2[i9];
                    if (((Number) method.invoke(r42, null)).intValue() == iMo6885x2) {
                        return r42;
                    }
                    i9++;
                }
            }
            return null;
        } catch (Exception e11) {
            throw new JSONException(jSONReader.mo6765K0("parse enum error, class " + this.f6767e.getName() + ", value " + iMo6885x2), e11);
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public Class mo6471f() {
        return this.f6767e;
    }

    /* renamed from: h */
    public Enum m7683h(int i9) {
        if (i9 >= 0) {
            Enum[] enumArr = this.f6770h;
            if (i9 < enumArr.length) {
                return enumArr[i9];
            }
        }
        throw new JSONException("No enum ordinal " + this.f6767e.getCanonicalName() + C3209b.f5673h + i9);
    }

    public C3577q6(Class cls, Method method, Member member, Enum[] enumArr, Enum[] enumArr2, long[] jArr) {
        Class<?> cls2;
        this.f6767e = cls;
        this.f6764b = method;
        this.f6766d = member;
        if (method != null && C3363m.m7350a(method) == 1) {
            cls2 = method.getParameterTypes()[0];
        } else {
            cls2 = null;
        }
        this.f6765c = cls2;
        this.f6768f = C3753x.m7964a(C3745s0.m7914l(cls));
        this.f6769g = enumArr;
        this.f6770h = enumArr2;
        this.f6771i = jArr;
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
    /* renamed from: I */
    public /* synthetic */ Object mo6462I(long j9) {
        return C3475h3.m7553d(this, j9);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: K */
    public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
        int iMo6755F0 = jSONReader.mo6755F0();
        if (iMo6755F0 == -110) {
            InterfaceC3618u3 interfaceC3618u3Mo6840l0 = jSONReader.mo6840l0(this.f6767e, 0L, j9);
            if (interfaceC3618u3Mo6840l0 != null) {
                if (interfaceC3618u3Mo6840l0 != this) {
                    return interfaceC3618u3Mo6840l0.mo6463K(jSONReader, type, obj, j9);
                }
            } else {
                throw new JSONException(jSONReader.mo6765K0("not support enumType : " + jSONReader.mo6751D0()));
            }
        }
        if (iMo6755F0 >= -16 && iMo6755F0 <= 72) {
            if (iMo6755F0 <= 47) {
                jSONReader.mo6824g1();
            } else {
                iMo6755F0 = jSONReader.mo6885x2();
            }
            return m7683h(iMo6755F0);
        }
        Enum enumM7682c = m7682c(jSONReader.mo6833i3());
        if (enumM7682c == null) {
            return m7682c(jSONReader.mo6889z0());
        }
        return enumM7682c;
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
    /* renamed from: k */
    public /* synthetic */ AbstractC3504k mo6474k(long j9) {
        return C3475h3.m7560k(this, j9);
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
