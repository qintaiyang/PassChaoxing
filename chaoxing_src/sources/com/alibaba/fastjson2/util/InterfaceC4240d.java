package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC4030k;
import com.alibaba.fastjson2.reader.C4001h3;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.fanya.common.model.StudyStatistics;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0040o;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1035w1.AbstractC40927e;
import p1035w1.C40903b2;
import p1035w1.InterfaceC41010o2;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC4240d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.d$b */
    public static class b implements InterfaceC41010o2 {

        /* renamed from: j */
        public static byte[] f8836j = C3873i.m10550H(StudyStatistics.LEFT);

        /* renamed from: k */
        public static byte[] f8837k = C3873i.m10550H(StudyStatistics.RIGHT);

        /* renamed from: b */
        public final Class f8838b;

        /* renamed from: c */
        public final String f8839c;

        /* renamed from: d */
        public final long f8840d;

        /* renamed from: e */
        public Method f8841e;

        /* renamed from: f */
        public Method f8842f;

        /* renamed from: g */
        public byte[] f8843g;

        /* renamed from: h */
        public char[] f8844h;

        /* renamed from: i */
        public byte[] f8845i;

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: c */
        public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            if (obj == null) {
                jSONWriter.mo10277g2();
                return;
            }
            Object objM11132a = m11132a(obj);
            Object objM11133d = m11133d(obj);
            jSONWriter.mo10276g1();
            if ((jSONWriter.m10282i0(j11) & JSONWriter.Feature.WritePairAsJavaBean.mask) != 0) {
                jSONWriter.mo10258Z1(StudyStatistics.LEFT);
                jSONWriter.mo10324v1();
                jSONWriter.mo10291l1(objM11132a);
                jSONWriter.mo10258Z1(StudyStatistics.RIGHT);
                jSONWriter.mo10324v1();
                jSONWriter.mo10291l1(objM11133d);
            } else {
                jSONWriter.mo10261a2(objM11132a);
                jSONWriter.mo10324v1();
                jSONWriter.mo10291l1(objM11133d);
            }
            jSONWriter.mo10281i();
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: m */
        public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            if (obj == null) {
                jSONWriter.mo10277g2();
                return;
            }
            if ((jSONWriter.m10282i0(j11) & JSONWriter.Feature.WriteClassName.mask) != 0) {
                if (this.f8845i == null) {
                    this.f8845i = C3873i.m10550H(this.f8839c);
                }
                jSONWriter.mo10328w2(this.f8845i, this.f8840d);
            }
            jSONWriter.mo10276g1();
            Object objM11132a = m11132a(obj);
            Object objM11133d = m11133d(obj);
            jSONWriter.mo10269d2(f8836j, a.f8827f);
            jSONWriter.mo10291l1(objM11132a);
            jSONWriter.mo10269d2(f8837k, a.f8828g);
            jSONWriter.mo10291l1(objM11133d);
            jSONWriter.mo10281i();
        }

        public b(Class cls) {
            this.f8838b = cls;
            String name = cls.getName();
            this.f8839c = name;
            this.f8840d = C4279x.m11246a(name);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: C */
        public /* synthetic */ void mo9777C(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166015r(this, jSONWriter, obj, obj2, type, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: E */
        public /* synthetic */ AbstractC40927e mo9778E(String str) {
            return C40903b2.m166000c(this, str);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: F */
        public /* synthetic */ boolean mo9779F(JSONWriter jSONWriter) {
            return C40903b2.m166002e(this, jSONWriter);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: G */
        public /* synthetic */ boolean mo9780G(JSONWriter jSONWriter) {
            return C40903b2.m166013p(this, jSONWriter);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: H */
        public /* synthetic */ void mo9781H(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166009l(this, jSONWriter, obj, obj2, type, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: J */
        public /* synthetic */ List mo9782J() {
            return C40903b2.m166001d(this);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: M */
        public /* synthetic */ void mo9783M(InterfaceC0047v interfaceC0047v) {
            C40903b2.m166004g(this, interfaceC0047v);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: N */
        public /* synthetic */ AbstractC40927e mo9784N(long j11) {
            return C40903b2.m165999b(this, j11);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: R */
        public /* synthetic */ void mo9785R(InterfaceC0040o interfaceC0040o) {
            C40903b2.m166003f(this, interfaceC0040o);
        }

        /* renamed from: a */
        public Object m11132a(Object obj) {
            Class<?> cls = obj.getClass();
            if (this.f8841e == null) {
                try {
                    this.f8841e = cls.getMethod("getLeft", null);
                } catch (NoSuchMethodException e11) {
                    throw new JSONException("getLeft method not found", e11);
                }
            }
            try {
                return this.f8841e.invoke(obj, null);
            } catch (Exception e12) {
                throw new JSONException("invoke getLeft method error", e12);
            }
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: b */
        public /* synthetic */ long mo9786b() {
            return C40903b2.m165998a(this);
        }

        /* renamed from: d */
        public Object m11133d(Object obj) {
            Class<?> cls = obj.getClass();
            if (this.f8842f == null) {
                try {
                    this.f8842f = cls.getMethod("getRight", null);
                } catch (NoSuchMethodException e11) {
                    throw new JSONException("getRight method not found", e11);
                }
            }
            try {
                return this.f8842f.invoke(obj, null);
            } catch (Exception e12) {
                throw new JSONException("invoke getRight method error", e12);
            }
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: h */
        public /* synthetic */ void mo9788h(InterfaceC0032g0 interfaceC0032g0) {
            C40903b2.m166007j(this, interfaceC0032g0);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: j */
        public /* synthetic */ void mo9789j(InterfaceC0050y interfaceC0050y) {
            C40903b2.m166006i(this, interfaceC0050y);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: l */
        public /* synthetic */ void mo9790l(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166014q(this, jSONWriter, obj);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: o */
        public /* synthetic */ void mo9792o(InterfaceC0049x interfaceC0049x) {
            C40903b2.m166005h(this, interfaceC0049x);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: t */
        public /* synthetic */ void mo9793t(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166010m(this, jSONWriter, obj);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: y */
        public /* synthetic */ void mo9794y(JSONWriter jSONWriter, Object obj) {
            C40903b2.m166008k(this, jSONWriter, obj);
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: z */
        public /* synthetic */ void mo9795z(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166011n(this, jSONWriter, obj, obj2, type, j11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.d$c */
    public interface c<L, M, R> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.d$a */
    public static class a implements InterfaceC4144u3 {

        /* renamed from: f */
        public static final long f8827f = C4279x.m11246a(StudyStatistics.LEFT);

        /* renamed from: g */
        public static final long f8828g = C4279x.m11246a(StudyStatistics.RIGHT);

        /* renamed from: h */
        public static final long f8829h = C4279x.m11246a("org.apache.commons.lang3.tuple.Pair");

        /* renamed from: i */
        public static final long f8830i = C4279x.m11246a("org.apache.commons.lang3.tuple.MutablePair");

        /* renamed from: j */
        public static final long f8831j = C4279x.m11246a("org.apache.commons.lang3.tuple.ImmutablePair");

        /* renamed from: b */
        public final Class f8832b;

        /* renamed from: c */
        public final Type f8833c;

        /* renamed from: d */
        public final Type f8834d;

        /* renamed from: e */
        public final Method f8835e;

        public a(Class cls, Type type, Type type2) {
            this.f8832b = cls;
            this.f8833c = type;
            this.f8834d = type2;
            try {
                this.f8835e = cls.getMethod(MapBundleKey.MapObjKey.OBJ_OFFSET, Object.class, Object.class);
            } catch (NoSuchMethodException e11) {
                throw new JSONException("Pair.of method not found", e11);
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
            Object objMo10068U1;
            Object objMo10068U12;
            if (jSONReader.mo10139p1()) {
                return null;
            }
            if (jSONReader.mo10116j1(InterfaceC3877j.a.f7823c)) {
                long jMo10108g3 = jSONReader.mo10108g3();
                if (jMo10108g3 != f8829h && jMo10108g3 != f8831j && jMo10108g3 != f8830i) {
                    throw new JSONException("not support inputType : " + jSONReader.mo10033D0());
                }
            }
            if (jSONReader.mo10146r1()) {
                objMo10068U1 = null;
                objMo10068U12 = null;
                for (int i11 = 0; i11 < 100 && !jSONReader.mo10143q1(); i11++) {
                    if (jSONReader.mo10082Z0()) {
                        long jMo10136o2 = jSONReader.mo10136o2();
                        if (jMo10136o2 == f8827f) {
                            objMo10068U1 = jSONReader.mo10068U1(this.f8833c);
                        } else if (jMo10136o2 == f8828g) {
                            objMo10068U12 = jSONReader.mo10068U1(this.f8834d);
                        } else if (i11 == 0) {
                            objMo10068U1 = jSONReader.mo10156u0();
                            objMo10068U12 = jSONReader.mo10068U1(this.f8834d);
                        } else {
                            jSONReader.mo10137o3();
                        }
                    } else if (i11 == 0) {
                        objMo10068U1 = jSONReader.mo10068U1(this.f8833c);
                        objMo10068U12 = jSONReader.mo10068U1(this.f8834d);
                    } else {
                        throw new JSONException(jSONReader.mo10047K0("not support input"));
                    }
                }
            } else if (jSONReader.mo10049L0()) {
                if (jSONReader.mo10141p3() == 2) {
                    objMo10068U1 = jSONReader.mo10068U1(this.f8833c);
                    objMo10068U12 = jSONReader.mo10068U1(this.f8834d);
                } else {
                    throw new JSONException(jSONReader.mo10047K0("not support input"));
                }
            } else {
                throw new JSONException(jSONReader.mo10047K0("not support input"));
            }
            try {
                return this.f8835e.invoke(null, objMo10068U1, objMo10068U12);
            } catch (Exception e11) {
                throw new JSONException("create pair error", e11);
            }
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
            Object objMo10068U1;
            Object objMo10068U12;
            if (jSONReader.mo10139p1()) {
                return null;
            }
            if (jSONReader.mo10146r1()) {
                objMo10068U1 = null;
                objMo10068U12 = null;
                for (int i11 = 0; i11 < 100 && !jSONReader.mo10143q1(); i11++) {
                    if (jSONReader.mo10082Z0()) {
                        long jMo10136o2 = jSONReader.mo10136o2();
                        if (jMo10136o2 == f8827f) {
                            objMo10068U1 = jSONReader.mo10068U1(this.f8833c);
                        } else if (jMo10136o2 == f8828g) {
                            objMo10068U12 = jSONReader.mo10068U1(this.f8834d);
                        } else if (i11 == 0) {
                            objMo10068U1 = jSONReader.mo10156u0();
                            jSONReader.mo10119k1(':');
                            objMo10068U12 = jSONReader.mo10068U1(this.f8834d);
                        } else {
                            jSONReader.mo10137o3();
                        }
                    } else if (i11 == 0) {
                        objMo10068U1 = jSONReader.mo10068U1(this.f8833c);
                        jSONReader.mo10119k1(':');
                        objMo10068U12 = jSONReader.mo10068U1(this.f8834d);
                    } else {
                        throw new JSONException(jSONReader.mo10047K0("not support input"));
                    }
                }
            } else if (jSONReader.mo10119k1('[')) {
                objMo10068U1 = jSONReader.mo10068U1(this.f8833c);
                objMo10068U12 = jSONReader.mo10068U1(this.f8834d);
                if (!jSONReader.mo10119k1(']')) {
                    throw new JSONException(jSONReader.mo10047K0("not support input"));
                }
            } else {
                throw new JSONException(jSONReader.mo10047K0("not support input"));
            }
            try {
                return this.f8835e.invoke(null, objMo10068U1, objMo10068U12);
            } catch (Exception e11) {
                throw new JSONException("create pair error", e11);
            }
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: f */
        public /* synthetic */ Class mo9759f() {
            return C4001h3.m10845n(this);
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
}
