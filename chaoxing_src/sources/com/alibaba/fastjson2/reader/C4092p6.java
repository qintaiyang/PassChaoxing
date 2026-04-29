package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.p6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4092p6 implements InterfaceC4144u3 {

    /* renamed from: b */
    public final Class f8442b;

    /* renamed from: c */
    public final long f8443c;

    /* renamed from: d */
    public final Enum f8444d;

    /* renamed from: e */
    public final Enum f8445e;

    /* renamed from: f */
    public long f8446f;

    /* renamed from: g */
    public long f8447g;

    /* renamed from: h */
    public long f8448h;

    /* renamed from: i */
    public long f8449i;

    /* renamed from: c */
    public Enum m10957c(long j11) {
        if (j11 == this.f8446f) {
            return this.f8444d;
        }
        if (j11 == this.f8447g) {
            return this.f8445e;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public Class mo9759f() {
        return this.f8442b;
    }

    public C4092p6(Class cls, Enum[] enumArr, Enum[] enumArr2, long[] jArr) {
        this.f8442b = cls;
        this.f8443c = C4279x.m11246a(C4271s0.m11196l(cls));
        this.f8444d = enumArr2[0];
        this.f8445e = enumArr2[1];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < jArr.length; i13++) {
            long j11 = jArr[i13];
            Enum r32 = enumArr[i13];
            if (r32 == this.f8444d) {
                int i14 = i11 + 1;
                if (i11 == 0) {
                    this.f8446f = j11;
                } else {
                    this.f8447g = j11;
                }
                i11 = i14;
            } else if (r32 == this.f8445e) {
                int i15 = i12 + 1;
                if (i12 == 0) {
                    this.f8448h = j11;
                } else {
                    this.f8449i = j11;
                }
                i12 = i15;
            }
        }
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
            jSONReader.mo10106g1();
            if (jSONReader.mo10108g3() != this.f8443c) {
                throw new JSONException(jSONReader.mo10047K0("not support enumType : " + jSONReader.mo10033D0()));
            }
        }
        if (iMo10037F0 >= -16 && iMo10037F0 <= 72) {
            if (iMo10037F0 <= 47) {
                jSONReader.mo10106g1();
            } else {
                iMo10037F0 = jSONReader.mo10167x2();
            }
            if (iMo10037F0 == 0) {
                return this.f8444d;
            }
            if (iMo10037F0 != 1) {
                return null;
            }
            return this.f8445e;
        }
        long jMo10115i3 = jSONReader.mo10115i3();
        if (this.f8446f != jMo10115i3 && this.f8447g != jMo10115i3) {
            if (this.f8448h != jMo10115i3 && this.f8449i != jMo10115i3) {
                long jMo10171z0 = jSONReader.mo10171z0();
                if (this.f8446f != jMo10171z0 && this.f8447g != jMo10171z0) {
                    if (this.f8448h != jMo10171z0 && this.f8449i != jMo10171z0) {
                        return null;
                    }
                    return this.f8445e;
                }
                return this.f8444d;
            }
            return this.f8445e;
        }
        return this.f8444d;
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
    /* renamed from: e */
    public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
        if (jSONReader.mo10060R0()) {
            int iMo10167x2 = jSONReader.mo10167x2();
            if (iMo10167x2 == 0) {
                return this.f8444d;
            }
            if (iMo10167x2 != 1) {
                return null;
            }
            return this.f8445e;
        }
        long jMo10115i3 = jSONReader.mo10115i3();
        if (this.f8446f != jMo10115i3 && this.f8447g != jMo10115i3) {
            if (this.f8448h != jMo10115i3 && this.f8449i != jMo10115i3) {
                long jMo10171z0 = jSONReader.mo10171z0();
                if (this.f8446f != jMo10171z0 && this.f8447g != jMo10171z0) {
                    if (this.f8448h != jMo10171z0 && this.f8449i != jMo10171z0) {
                        return null;
                    }
                    return this.f8445e;
                }
                return this.f8444d;
            }
            return this.f8445e;
        }
        return this.f8444d;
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
