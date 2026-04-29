package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;
import java.util.function.Function;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.p6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3566p6 implements InterfaceC3618u3 {

    /* renamed from: b */
    public final Class f6715b;

    /* renamed from: c */
    public final long f6716c;

    /* renamed from: d */
    public final Enum f6717d;

    /* renamed from: e */
    public final Enum f6718e;

    /* renamed from: f */
    public long f6719f;

    /* renamed from: g */
    public long f6720g;

    /* renamed from: h */
    public long f6721h;

    /* renamed from: i */
    public long f6722i;

    /* renamed from: c */
    public Enum m7675c(long j9) {
        if (j9 == this.f6719f) {
            return this.f6717d;
        }
        if (j9 == this.f6720g) {
            return this.f6718e;
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public Class mo6471f() {
        return this.f6715b;
    }

    public C3566p6(Class cls, Enum[] enumArr, Enum[] enumArr2, long[] jArr) {
        this.f6715b = cls;
        this.f6716c = C3753x.m7964a(C3745s0.m7914l(cls));
        this.f6717d = enumArr2[0];
        this.f6718e = enumArr2[1];
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < jArr.length; i11++) {
            long j9 = jArr[i11];
            Enum r32 = enumArr[i11];
            if (r32 == this.f6717d) {
                int i12 = i9 + 1;
                if (i9 == 0) {
                    this.f6719f = j9;
                } else {
                    this.f6720g = j9;
                }
                i9 = i12;
            } else if (r32 == this.f6718e) {
                int i13 = i10 + 1;
                if (i10 == 0) {
                    this.f6721h = j9;
                } else {
                    this.f6722i = j9;
                }
                i10 = i13;
            }
        }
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
            jSONReader.mo6824g1();
            if (jSONReader.mo6826g3() != this.f6716c) {
                throw new JSONException(jSONReader.mo6765K0("not support enumType : " + jSONReader.mo6751D0()));
            }
        }
        if (iMo6755F0 >= -16 && iMo6755F0 <= 72) {
            if (iMo6755F0 <= 47) {
                jSONReader.mo6824g1();
            } else {
                iMo6755F0 = jSONReader.mo6885x2();
            }
            if (iMo6755F0 == 0) {
                return this.f6717d;
            }
            if (iMo6755F0 != 1) {
                return null;
            }
            return this.f6718e;
        }
        long jMo6833i3 = jSONReader.mo6833i3();
        if (this.f6719f != jMo6833i3 && this.f6720g != jMo6833i3) {
            if (this.f6721h != jMo6833i3 && this.f6722i != jMo6833i3) {
                long jMo6889z0 = jSONReader.mo6889z0();
                if (this.f6719f != jMo6889z0 && this.f6720g != jMo6889z0) {
                    if (this.f6721h != jMo6889z0 && this.f6722i != jMo6889z0) {
                        return null;
                    }
                    return this.f6718e;
                }
                return this.f6717d;
            }
            return this.f6718e;
        }
        return this.f6717d;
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
    /* renamed from: e */
    public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
        if (jSONReader.mo6778R0()) {
            int iMo6885x2 = jSONReader.mo6885x2();
            if (iMo6885x2 == 0) {
                return this.f6717d;
            }
            if (iMo6885x2 != 1) {
                return null;
            }
            return this.f6718e;
        }
        long jMo6833i3 = jSONReader.mo6833i3();
        if (this.f6719f != jMo6833i3 && this.f6720g != jMo6833i3) {
            if (this.f6721h != jMo6833i3 && this.f6722i != jMo6833i3) {
                long jMo6889z0 = jSONReader.mo6889z0();
                if (this.f6719f != jMo6889z0 && this.f6720g != jMo6889z0) {
                    if (this.f6721h != jMo6889z0 && this.f6722i != jMo6889z0) {
                        return null;
                    }
                    return this.f6718e;
                }
                return this.f6717d;
            }
            return this.f6718e;
        }
        return this.f6717d;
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
