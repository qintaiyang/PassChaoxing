package com.alibaba.fastjson2.reader;

import com.alibaba.android.arouter.utils.C3734b;
import com.alibaba.fastjson2.C3889m;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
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
public final class C4103q6 implements InterfaceC4144u3 {

    /* renamed from: b */
    public final Method f8491b;

    /* renamed from: c */
    public final Type f8492c;

    /* renamed from: d */
    public final Member f8493d;

    /* renamed from: e */
    public final Class f8494e;

    /* renamed from: f */
    public final long f8495f;

    /* renamed from: g */
    public final Enum[] f8496g;

    /* renamed from: h */
    public final Enum[] f8497h;

    /* renamed from: i */
    public long[] f8498i;

    /* renamed from: c */
    public Enum m10964c(long j11) {
        int iBinarySearch;
        if (this.f8496g != null && (iBinarySearch = Arrays.binarySearch(this.f8498i, j11)) >= 0) {
            return this.f8496g[iBinarySearch];
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        Type type2 = this.f8492c;
        int i11 = 0;
        if (type2 != null) {
            Object objMo10068U1 = jSONReader.mo10068U1(type2);
            try {
                return this.f8491b.invoke(null, objMo10068U1);
            } catch (IllegalAccessException | InvocationTargetException e11) {
                throw new JSONException(jSONReader.mo10047K0("create enum error, enumClass " + this.f8494e.getName() + ", paramValue " + objMo10068U1), e11);
            }
        }
        if (!jSONReader.mo10060R0()) {
            long jMo10115i3 = jSONReader.mo10115i3();
            Enum enumM10964c = m10964c(jMo10115i3);
            if (jMo10115i3 == -3750763034362895579L) {
                return null;
            }
            if (enumM10964c == null) {
                enumM10964c = m10964c(jSONReader.mo10171z0());
            }
            if (enumM10964c != null || !jSONReader.m10153t0().m10194t(JSONReader.Feature.ErrorOnEnumNotMatch)) {
                return enumM10964c;
            }
            throw new JSONException(jSONReader.mo10047K0("parse enum error, class " + this.f8494e.getName() + ", value " + jSONReader.mo10033D0()));
        }
        int iMo10167x2 = jSONReader.mo10167x2();
        Member member = this.f8493d;
        if (member == null) {
            return m10965h(iMo10167x2);
        }
        try {
            if (member instanceof Field) {
                Enum[] enumArr = this.f8496g;
                int length = enumArr.length;
                while (i11 < length) {
                    Enum r32 = enumArr[i11];
                    if (((Field) this.f8493d).getInt(r32) == iMo10167x2) {
                        return r32;
                    }
                    i11++;
                }
            } else {
                Method method = (Method) member;
                Enum[] enumArr2 = this.f8496g;
                int length2 = enumArr2.length;
                while (i11 < length2) {
                    Enum r42 = enumArr2[i11];
                    if (((Number) method.invoke(r42, null)).intValue() == iMo10167x2) {
                        return r42;
                    }
                    i11++;
                }
            }
            return null;
        } catch (Exception e12) {
            throw new JSONException(jSONReader.mo10047K0("parse enum error, class " + this.f8494e.getName() + ", value " + iMo10167x2), e12);
        }
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public Class mo9759f() {
        return this.f8494e;
    }

    /* renamed from: h */
    public Enum m10965h(int i11) {
        if (i11 >= 0) {
            Enum[] enumArr = this.f8497h;
            if (i11 < enumArr.length) {
                return enumArr[i11];
            }
        }
        throw new JSONException("No enum ordinal " + this.f8494e.getCanonicalName() + C3734b.f7400h + i11);
    }

    public C4103q6(Class cls, Method method, Member member, Enum[] enumArr, Enum[] enumArr2, long[] jArr) {
        Class<?> cls2;
        this.f8494e = cls;
        this.f8491b = method;
        this.f8493d = member;
        if (method != null && C3889m.m10632a(method) == 1) {
            cls2 = method.getParameterTypes()[0];
        } else {
            cls2 = null;
        }
        this.f8492c = cls2;
        this.f8495f = C4279x.m11246a(C4271s0.m11196l(cls));
        this.f8496g = enumArr;
        this.f8497h = enumArr2;
        this.f8498i = jArr;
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
    /* renamed from: I */
    public /* synthetic */ Object mo9750I(long j11) {
        return C4001h3.m10835d(this, j11);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: K */
    public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
        int iMo10037F0 = jSONReader.mo10037F0();
        if (iMo10037F0 == -110) {
            InterfaceC4144u3 interfaceC4144u3Mo10122l0 = jSONReader.mo10122l0(this.f8494e, 0L, j11);
            if (interfaceC4144u3Mo10122l0 != null) {
                if (interfaceC4144u3Mo10122l0 != this) {
                    return interfaceC4144u3Mo10122l0.mo9751K(jSONReader, type, obj, j11);
                }
            } else {
                throw new JSONException(jSONReader.mo10047K0("not support enumType : " + jSONReader.mo10033D0()));
            }
        }
        if (iMo10037F0 >= -16 && iMo10037F0 <= 72) {
            if (iMo10037F0 <= 47) {
                jSONReader.mo10106g1();
            } else {
                iMo10037F0 = jSONReader.mo10167x2();
            }
            return m10965h(iMo10037F0);
        }
        Enum enumM10964c = m10964c(jSONReader.mo10115i3());
        if (enumM10964c == null) {
            return m10964c(jSONReader.mo10171z0());
        }
        return enumM10964c;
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
    /* renamed from: k */
    public /* synthetic */ AbstractC4030k mo9762k(long j11) {
        return C4001h3.m10842k(this, j11);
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
