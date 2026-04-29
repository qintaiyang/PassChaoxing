package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC3504k;
import com.alibaba.fastjson2.reader.C3475h3;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import p379w1.AbstractC7494e;
import p379w1.C7470b2;
import p379w1.InterfaceC7577o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC3714d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.d$b */
    public static class b implements InterfaceC7577o2 {

        /* renamed from: j */
        public static byte[] f7109j = C3347i.m7268H("left");

        /* renamed from: k */
        public static byte[] f7110k = C3347i.m7268H("right");

        /* renamed from: b */
        public final Class f7111b;

        /* renamed from: c */
        public final String f7112c;

        /* renamed from: d */
        public final long f7113d;

        /* renamed from: e */
        public Method f7114e;

        /* renamed from: f */
        public Method f7115f;

        /* renamed from: g */
        public byte[] f7116g;

        /* renamed from: h */
        public char[] f7117h;

        /* renamed from: i */
        public byte[] f7118i;

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            if (obj == null) {
                jSONWriter.mo6995g2();
                return;
            }
            Object objM7850a = m7850a(obj);
            Object objM7851d = m7851d(obj);
            jSONWriter.mo6994g1();
            if ((jSONWriter.m7000i0(j9) & JSONWriter.Feature.WritePairAsJavaBean.mask) != 0) {
                jSONWriter.mo6976Z1("left");
                jSONWriter.mo7042v1();
                jSONWriter.mo7009l1(objM7850a);
                jSONWriter.mo6976Z1("right");
                jSONWriter.mo7042v1();
                jSONWriter.mo7009l1(objM7851d);
            } else {
                jSONWriter.mo6979a2(objM7850a);
                jSONWriter.mo7042v1();
                jSONWriter.mo7009l1(objM7851d);
            }
            jSONWriter.mo6999i();
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: m */
        public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            if (obj == null) {
                jSONWriter.mo6995g2();
                return;
            }
            if ((jSONWriter.m7000i0(j9) & JSONWriter.Feature.WriteClassName.mask) != 0) {
                if (this.f7118i == null) {
                    this.f7118i = C3347i.m7268H(this.f7112c);
                }
                jSONWriter.mo7046w2(this.f7118i, this.f7113d);
            }
            jSONWriter.mo6994g1();
            Object objM7850a = m7850a(obj);
            Object objM7851d = m7851d(obj);
            jSONWriter.mo6987d2(f7109j, a.f7100f);
            jSONWriter.mo7009l1(objM7850a);
            jSONWriter.mo6987d2(f7110k, a.f7101g);
            jSONWriter.mo7009l1(objM7851d);
            jSONWriter.mo6999i();
        }

        public b(Class cls) {
            this.f7111b = cls;
            String name = cls.getName();
            this.f7112c = name;
            this.f7113d = C3753x.m7964a(name);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: C */
        public /* synthetic */ void mo6489C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24959r(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: E */
        public /* synthetic */ AbstractC7494e mo6490E(String str) {
            return C7470b2.m24944c(this, str);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: F */
        public /* synthetic */ boolean mo6491F(JSONWriter jSONWriter) {
            return C7470b2.m24946e(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: G */
        public /* synthetic */ boolean mo6492G(JSONWriter jSONWriter) {
            return C7470b2.m24957p(this, jSONWriter);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: H */
        public /* synthetic */ void mo6493H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24953l(this, jSONWriter, obj, obj2, type, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: J */
        public /* synthetic */ List mo6494J() {
            return C7470b2.m24945d(this);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: M */
        public /* synthetic */ void mo6495M(a1.v vVar) {
            C7470b2.m24948g(this, vVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: N */
        public /* synthetic */ AbstractC7494e mo6496N(long j9) {
            return C7470b2.m24943b(this, j9);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: R */
        public /* synthetic */ void mo6497R(a1.o oVar) {
            C7470b2.m24947f(this, oVar);
        }

        /* renamed from: a */
        public Object m7850a(Object obj) {
            Class<?> cls = obj.getClass();
            if (this.f7114e == null) {
                try {
                    this.f7114e = cls.getMethod("getLeft", null);
                } catch (NoSuchMethodException e10) {
                    throw new JSONException("getLeft method not found", e10);
                }
            }
            try {
                return this.f7114e.invoke(obj, null);
            } catch (Exception e11) {
                throw new JSONException("invoke getLeft method error", e11);
            }
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: b */
        public /* synthetic */ long mo6498b() {
            return C7470b2.m24942a(this);
        }

        /* renamed from: d */
        public Object m7851d(Object obj) {
            Class<?> cls = obj.getClass();
            if (this.f7115f == null) {
                try {
                    this.f7115f = cls.getMethod("getRight", null);
                } catch (NoSuchMethodException e10) {
                    throw new JSONException("getRight method not found", e10);
                }
            }
            try {
                return this.f7115f.invoke(obj, null);
            } catch (Exception e11) {
                throw new JSONException("invoke getRight method error", e11);
            }
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: h */
        public /* synthetic */ void mo6500h(a1.g0 g0Var) {
            C7470b2.m24951j(this, g0Var);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: j */
        public /* synthetic */ void mo6501j(a1.y yVar) {
            C7470b2.m24950i(this, yVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: l */
        public /* synthetic */ void mo6502l(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24958q(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: o */
        public /* synthetic */ void mo6504o(a1.x xVar) {
            C7470b2.m24949h(this, xVar);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: t */
        public /* synthetic */ void mo6505t(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24954m(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: y */
        public /* synthetic */ void mo6506y(JSONWriter jSONWriter, Object obj) {
            C7470b2.m24952k(this, jSONWriter, obj);
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: z */
        public /* synthetic */ void mo6507z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24955n(this, jSONWriter, obj, obj2, type, j9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.d$c */
    public interface c<L, M, R> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.d$a */
    public static class a implements InterfaceC3618u3 {

        /* renamed from: f */
        public static final long f7100f = C3753x.m7964a("left");

        /* renamed from: g */
        public static final long f7101g = C3753x.m7964a("right");

        /* renamed from: h */
        public static final long f7102h = C3753x.m7964a("org.apache.commons.lang3.tuple.Pair");

        /* renamed from: i */
        public static final long f7103i = C3753x.m7964a("org.apache.commons.lang3.tuple.MutablePair");

        /* renamed from: j */
        public static final long f7104j = C3753x.m7964a("org.apache.commons.lang3.tuple.ImmutablePair");

        /* renamed from: b */
        public final Class f7105b;

        /* renamed from: c */
        public final Type f7106c;

        /* renamed from: d */
        public final Type f7107d;

        /* renamed from: e */
        public final Method f7108e;

        public a(Class cls, Type type, Type type2) {
            this.f7105b = cls;
            this.f7106c = type;
            this.f7107d = type2;
            try {
                this.f7108e = cls.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, Object.class, Object.class);
            } catch (NoSuchMethodException e10) {
                throw new JSONException("Pair.of method not found", e10);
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
            Object objMo6786U1;
            Object objMo6786U12;
            if (jSONReader.mo6857p1()) {
                return null;
            }
            if (jSONReader.mo6834j1(InterfaceC3351j.a.f6096c)) {
                long jMo6826g3 = jSONReader.mo6826g3();
                if (jMo6826g3 != f7102h && jMo6826g3 != f7104j && jMo6826g3 != f7103i) {
                    throw new JSONException("not support inputType : " + jSONReader.mo6751D0());
                }
            }
            if (jSONReader.mo6864r1()) {
                objMo6786U1 = null;
                objMo6786U12 = null;
                for (int i9 = 0; i9 < 100 && !jSONReader.mo6861q1(); i9++) {
                    if (jSONReader.mo6800Z0()) {
                        long jMo6854o2 = jSONReader.mo6854o2();
                        if (jMo6854o2 == f7100f) {
                            objMo6786U1 = jSONReader.mo6786U1(this.f7106c);
                        } else if (jMo6854o2 == f7101g) {
                            objMo6786U12 = jSONReader.mo6786U1(this.f7107d);
                        } else if (i9 == 0) {
                            objMo6786U1 = jSONReader.mo6874u0();
                            objMo6786U12 = jSONReader.mo6786U1(this.f7107d);
                        } else {
                            jSONReader.mo6855o3();
                        }
                    } else if (i9 == 0) {
                        objMo6786U1 = jSONReader.mo6786U1(this.f7106c);
                        objMo6786U12 = jSONReader.mo6786U1(this.f7107d);
                    } else {
                        throw new JSONException(jSONReader.mo6765K0("not support input"));
                    }
                }
            } else if (jSONReader.mo6767L0()) {
                if (jSONReader.mo6859p3() == 2) {
                    objMo6786U1 = jSONReader.mo6786U1(this.f7106c);
                    objMo6786U12 = jSONReader.mo6786U1(this.f7107d);
                } else {
                    throw new JSONException(jSONReader.mo6765K0("not support input"));
                }
            } else {
                throw new JSONException(jSONReader.mo6765K0("not support input"));
            }
            try {
                return this.f7108e.invoke(null, objMo6786U1, objMo6786U12);
            } catch (Exception e10) {
                throw new JSONException("create pair error", e10);
            }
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
            Object objMo6786U1;
            Object objMo6786U12;
            if (jSONReader.mo6857p1()) {
                return null;
            }
            if (jSONReader.mo6864r1()) {
                objMo6786U1 = null;
                objMo6786U12 = null;
                for (int i9 = 0; i9 < 100 && !jSONReader.mo6861q1(); i9++) {
                    if (jSONReader.mo6800Z0()) {
                        long jMo6854o2 = jSONReader.mo6854o2();
                        if (jMo6854o2 == f7100f) {
                            objMo6786U1 = jSONReader.mo6786U1(this.f7106c);
                        } else if (jMo6854o2 == f7101g) {
                            objMo6786U12 = jSONReader.mo6786U1(this.f7107d);
                        } else if (i9 == 0) {
                            objMo6786U1 = jSONReader.mo6874u0();
                            jSONReader.mo6837k1(':');
                            objMo6786U12 = jSONReader.mo6786U1(this.f7107d);
                        } else {
                            jSONReader.mo6855o3();
                        }
                    } else if (i9 == 0) {
                        objMo6786U1 = jSONReader.mo6786U1(this.f7106c);
                        jSONReader.mo6837k1(':');
                        objMo6786U12 = jSONReader.mo6786U1(this.f7107d);
                    } else {
                        throw new JSONException(jSONReader.mo6765K0("not support input"));
                    }
                }
            } else if (jSONReader.mo6837k1('[')) {
                objMo6786U1 = jSONReader.mo6786U1(this.f7106c);
                objMo6786U12 = jSONReader.mo6786U1(this.f7107d);
                if (!jSONReader.mo6837k1(']')) {
                    throw new JSONException(jSONReader.mo6765K0("not support input"));
                }
            } else {
                throw new JSONException(jSONReader.mo6765K0("not support input"));
            }
            try {
                return this.f7108e.invoke(null, objMo6786U1, objMo6786U12);
            } catch (Exception e10) {
                throw new JSONException("create pair error", e10);
            }
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: f */
        public /* synthetic */ Class mo6471f() {
            return C3475h3.m7563n(this);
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
}
