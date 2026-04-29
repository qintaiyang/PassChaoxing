package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC3504k;
import com.alibaba.fastjson2.reader.C3475h3;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import p379w1.AbstractC7494e;
import p379w1.C7470b2;
import p379w1.InterfaceC7577o2;
import p408z0.AbstractC7864b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3723h0 {

    /* renamed from: a */
    public static final long f7138a = C3753x.m7964a("year");

    /* renamed from: b */
    public static final long f7139b = C3753x.m7964a("month");

    /* renamed from: c */
    public static final long f7140c = C3753x.m7964a("day");

    /* renamed from: d */
    public static final long f7141d = C3753x.m7964a("hour");

    /* renamed from: e */
    public static final long f7142e = C3753x.m7964a("minute");

    /* renamed from: f */
    public static final long f7143f = C3753x.m7964a("second");

    /* renamed from: g */
    public static final long f7144g = C3753x.m7964a("millis");

    /* renamed from: h */
    public static final long f7145h = C3753x.m7964a("chronology");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.h0$a */
    public static class a implements InterfaceC3618u3 {

        /* renamed from: h */
        public static final long f7146h = C3753x.m7964a("minimumDaysInFirstWeek");

        /* renamed from: i */
        public static final long f7147i = C3753x.m7964a("zoneId");

        /* renamed from: b */
        public final Class f7148b;

        /* renamed from: c */
        public final Class f7149c;

        /* renamed from: d */
        public final Class f7150d;

        /* renamed from: e */
        public final Method f7151e;

        /* renamed from: f */
        public final Method f7152f;

        /* renamed from: g */
        public final Object f7153g;

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: e */
        public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) {
            throw new JSONException(jSONReader.mo6765K0("not support"));
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: f */
        public Class mo6471f() {
            return this.f7148b;
        }

        public a(Class cls) throws ClassNotFoundException {
            this.f7148b = cls;
            ClassLoader classLoader = cls.getClassLoader();
            try {
                Class<?> clsLoadClass = classLoader.loadClass("org.joda.time.chrono.GregorianChronology");
                this.f7149c = clsLoadClass;
                Class<?> clsLoadClass2 = classLoader.loadClass("org.joda.time.DateTimeZone");
                this.f7150d = clsLoadClass2;
                this.f7153g = clsLoadClass.getMethod("getInstanceUTC", null).invoke(null, null);
                this.f7151e = clsLoadClass2.getMethod("forID", String.class);
                this.f7152f = clsLoadClass.getMethod("getInstance", clsLoadClass2);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
                throw new JSONException("create ChronologyReader error", e10);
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
        public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            jSONReader.mo6864r1();
            Integer numValueOf = null;
            String strMo6819e3 = null;
            while (!jSONReader.mo6861q1()) {
                long jMo6854o2 = jSONReader.mo6854o2();
                if (jMo6854o2 == f7146h) {
                    numValueOf = Integer.valueOf(jSONReader.mo6885x2());
                } else if (jMo6854o2 == f7147i) {
                    strMo6819e3 = jSONReader.mo6819e3();
                } else {
                    throw new JSONException(jSONReader.mo6765K0("not support fieldName " + jSONReader.mo6874u0()));
                }
            }
            if (numValueOf == null) {
                if ("UTC".equals(strMo6819e3)) {
                    return this.f7153g;
                }
                try {
                    return this.f7152f.invoke(null, this.f7151e.invoke(null, strMo6819e3));
                } catch (IllegalAccessException | InvocationTargetException e10) {
                    e10.printStackTrace();
                }
            }
            throw new JSONException(jSONReader.mo6765K0("not support"));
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.h0$b */
    public static class b implements InterfaceC7577o2 {

        /* renamed from: b */
        public final Class f7154b;

        /* renamed from: c */
        public final Method f7155c;

        /* renamed from: d */
        public final Method f7156d;

        /* renamed from: e */
        public final Method f7157e;

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                String str = (String) this.f7157e.invoke(this.f7156d.invoke(obj, null), null);
                int iIntValue = ((Integer) this.f7155c.invoke(obj, null)).intValue();
                jSONWriter.mo6994g1();
                jSONWriter.mo6976Z1("minimumDaysInFirstWeek");
                jSONWriter.mo6962O1(iIntValue);
                jSONWriter.mo6976Z1("zoneId");
                jSONWriter.mo7023p2(str);
                jSONWriter.mo6999i();
            } catch (IllegalAccessException | InvocationTargetException e10) {
                throw new JSONException("write joda GregorianChronology error", e10);
            }
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: m */
        public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                String str = (String) this.f7157e.invoke(this.f7156d.invoke(obj, null), null);
                int iIntValue = ((Integer) this.f7155c.invoke(obj, null)).intValue();
                if (iIntValue == 4) {
                    jSONWriter.mo6994g1();
                    jSONWriter.mo6976Z1("zoneId");
                    jSONWriter.mo7023p2(str);
                    jSONWriter.mo6999i();
                    return;
                }
                jSONWriter.mo6994g1();
                jSONWriter.mo6976Z1("minimumDaysInFirstWeek");
                jSONWriter.mo6962O1(iIntValue);
                jSONWriter.mo6976Z1("zoneId");
                jSONWriter.mo7023p2(str);
                jSONWriter.mo6999i();
            } catch (IllegalAccessException e10) {
                e = e10;
                throw new JSONException("write joda GregorianChronology error", e);
            } catch (InvocationTargetException e11) {
                e = e11;
                throw new JSONException("write joda GregorianChronology error", e);
            }
        }

        public b(Class cls) throws NoSuchMethodException, SecurityException {
            this.f7154b = cls;
            try {
                this.f7155c = cls.getMethod("getMinimumDaysInFirstWeek", null);
                Method method = cls.getMethod("getZone", null);
                this.f7156d = method;
                this.f7157e = method.getReturnType().getMethod("getID", null);
            } catch (NoSuchMethodException e10) {
                throw new JSONException("getMethod error", e10);
            }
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

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: b */
        public /* synthetic */ long mo6498b() {
            return C7470b2.m24942a(this);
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
    /* renamed from: com.alibaba.fastjson2.util.h0$c */
    public static class c implements InterfaceC7577o2 {

        /* renamed from: b */
        public final Class f7158b;

        /* renamed from: c */
        public final Method f7159c;

        /* renamed from: d */
        public final Method f7160d;

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                String str = (String) this.f7160d.invoke(this.f7159c.invoke(obj, null), null);
                jSONWriter.mo6994g1();
                jSONWriter.mo6976Z1("zoneId");
                jSONWriter.mo7023p2(str);
                jSONWriter.mo6999i();
            } catch (IllegalAccessException | InvocationTargetException e10) {
                throw new JSONException("write joda GregorianChronology error", e10);
            }
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: m */
        public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                String str = (String) this.f7160d.invoke(this.f7159c.invoke(obj, null), null);
                jSONWriter.mo6994g1();
                jSONWriter.mo6976Z1("zoneId");
                jSONWriter.mo7023p2(str);
                jSONWriter.mo6999i();
            } catch (IllegalAccessException | InvocationTargetException e10) {
                throw new JSONException("write joda GregorianChronology error", e10);
            }
        }

        public c(Class cls) throws NoSuchMethodException, SecurityException {
            this.f7158b = cls;
            try {
                Method method = cls.getMethod("getZone", null);
                this.f7159c = method;
                this.f7160d = method.getReturnType().getMethod("getID", null);
            } catch (NoSuchMethodException e10) {
                throw new JSONException("getMethod error", e10);
            }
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

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: b */
        public /* synthetic */ long mo6498b() {
            return C7470b2.m24942a(this);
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
    /* renamed from: com.alibaba.fastjson2.util.h0$d */
    public static class d implements InterfaceC3618u3 {

        /* renamed from: b */
        public final Class f7161b;

        /* renamed from: c */
        public final Constructor f7162c;

        /* renamed from: c */
        public Object m7875c(long j9) {
            try {
                return this.f7162c.newInstance(Long.valueOf(j9));
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
                throw new JSONException("create joda instant error", e10);
            }
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: f */
        public Class mo6471f() {
            return this.f7161b;
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: s */
        public Object mo6479s(Map map, long j9) {
            Long l9 = (Long) map.get("millis");
            if (l9 != null) {
                return m7875c(l9.longValue());
            }
            Number number = (Number) map.get("epochSecond");
            if (number != null) {
                return m7875c(number.longValue() * 1000);
            }
            throw new JSONException("create joda instant error");
        }

        public d(Class cls) {
            this.f7161b = cls;
            try {
                this.f7162c = cls.getConstructor(Long.TYPE);
            } catch (NoSuchMethodException e10) {
                throw new JSONException("create joda instant reader error", e10);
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
            return mo6470e(jSONReader, type, obj, j9);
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
        public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) throws NumberFormatException {
            if (jSONReader.mo6857p1()) {
                return null;
            }
            if (jSONReader.mo6778R0()) {
                return m7875c(jSONReader.mo6890z2());
            }
            if (jSONReader.mo6800Z0()) {
                Instant instantMo6879v2 = jSONReader.mo6879v2();
                if (instantMo6879v2 == null) {
                    return null;
                }
                return m7875c(instantMo6879v2.toEpochMilli());
            }
            if (jSONReader.mo6794X0()) {
                return mo6479s(jSONReader.mo6802Z2(), j9);
            }
            throw new JSONException(jSONReader.mo6765K0("not support"));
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.h0$e */
    public static class e implements InterfaceC3618u3 {

        /* renamed from: b */
        public final Class f7163b;

        /* renamed from: c */
        public final Constructor f7164c;

        /* renamed from: d */
        public final Constructor f7165d;

        /* renamed from: e */
        public final Class f7166e;

        /* renamed from: f */
        public final Class f7167f;

        /* renamed from: g */
        public final Object f7168g;

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: f */
        public Class mo6471f() {
            return this.f7163b;
        }

        public e(Class cls) throws ClassNotFoundException {
            this.f7163b = cls;
            try {
                ClassLoader classLoader = cls.getClassLoader();
                Class<?> clsLoadClass = classLoader.loadClass("org.joda.time.Chronology");
                this.f7167f = clsLoadClass;
                Class<?> cls2 = Integer.TYPE;
                this.f7164c = cls.getConstructor(cls2, cls2, cls2);
                this.f7165d = cls.getConstructor(cls2, cls2, cls2, clsLoadClass);
                Class<?> clsLoadClass2 = classLoader.loadClass("org.joda.time.chrono.ISOChronology");
                this.f7166e = clsLoadClass2;
                this.f7168g = clsLoadClass2.getMethod("getInstance", null).invoke(null, null);
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e10) {
                throw new JSONException("create LocalDateWriter error", e10);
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
            byte bMo6755F0 = jSONReader.mo6755F0();
            if (bMo6755F0 == -87) {
                LocalDate localDateMo6745A2 = jSONReader.mo6745A2();
                try {
                    return this.f7164c.newInstance(Integer.valueOf(localDateMo6745A2.getYear()), Integer.valueOf(localDateMo6745A2.getMonthValue()), Integer.valueOf(localDateMo6745A2.getDayOfMonth()));
                } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
                    throw new JSONException(jSONReader.mo6765K0("read org.joda.time.LocalDate error"), e10);
                }
            }
            if (jSONReader.mo6794X0()) {
                jSONReader.mo6864r1();
                Integer numValueOf = null;
                Integer numValueOf2 = null;
                Integer numValueOf3 = null;
                Object objMo6783T1 = null;
                while (!jSONReader.mo6861q1()) {
                    long jMo6854o2 = jSONReader.mo6854o2();
                    if (jMo6854o2 == C3723h0.f7138a) {
                        numValueOf = Integer.valueOf(jSONReader.mo6885x2());
                    } else if (jMo6854o2 == C3723h0.f7139b) {
                        numValueOf2 = Integer.valueOf(jSONReader.mo6885x2());
                    } else if (jMo6854o2 == C3723h0.f7140c) {
                        numValueOf3 = Integer.valueOf(jSONReader.mo6885x2());
                    } else if (jMo6854o2 == C3723h0.f7145h) {
                        objMo6783T1 = jSONReader.mo6783T1(this.f7167f);
                    } else {
                        throw new JSONException(jSONReader.mo6765K0("not support fieldName " + jSONReader.mo6874u0()));
                    }
                }
                try {
                    return this.f7165d.newInstance(numValueOf, numValueOf2, numValueOf3, objMo6783T1);
                } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
                    throw new JSONException(jSONReader.mo6765K0("read org.joda.time.LocalDate error"), e11);
                }
            }
            throw new JSONException(jSONReader.mo6765K0("not support " + C3347i.m7273M(bMo6755F0)));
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
            LocalDate localDateMo6745A2;
            if (jSONReader.mo6857p1() || (localDateMo6745A2 = jSONReader.mo6745A2()) == null) {
                return null;
            }
            try {
                return this.f7165d.newInstance(Integer.valueOf(localDateMo6745A2.getYear()), Integer.valueOf(localDateMo6745A2.getMonthValue()), Integer.valueOf(localDateMo6745A2.getDayOfMonth()), null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
                throw new JSONException(jSONReader.mo6765K0("read org.joda.time.LocalDate error"), e10);
            }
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.h0$f */
    public static class f implements InterfaceC3618u3 {

        /* renamed from: b */
        public final Class f7169b;

        /* renamed from: c */
        public final Constructor f7170c;

        /* renamed from: d */
        public final Constructor f7171d;

        /* renamed from: e */
        public final Class f7172e;

        /* renamed from: f */
        public final Class f7173f;

        /* renamed from: g */
        public final Object f7174g;

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: K */
        public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) throws NumberFormatException {
            byte bMo6755F0 = jSONReader.mo6755F0();
            if (bMo6755F0 == -87) {
                LocalDate localDateMo6745A2 = jSONReader.mo6745A2();
                try {
                    return this.f7170c.newInstance(Integer.valueOf(localDateMo6745A2.getYear()), Integer.valueOf(localDateMo6745A2.getMonthValue()), Integer.valueOf(localDateMo6745A2.getDayOfMonth()), 0, 0, 0, 0);
                } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
                    throw new JSONException(jSONReader.mo6765K0("read org.joda.time.LocalDate error"), e10);
                }
            }
            if (bMo6755F0 == -88) {
                LocalDateTime localDateTimeMo6756F2 = jSONReader.mo6756F2();
                try {
                    return this.f7170c.newInstance(Integer.valueOf(localDateTimeMo6756F2.getYear()), Integer.valueOf(localDateTimeMo6756F2.getMonthValue()), Integer.valueOf(localDateTimeMo6756F2.getDayOfMonth()), Integer.valueOf(localDateTimeMo6756F2.getHour()), Integer.valueOf(localDateTimeMo6756F2.getMinute()), Integer.valueOf(localDateTimeMo6756F2.getSecond()), Integer.valueOf(localDateTimeMo6756F2.getNano() / 1000000));
                } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
                    throw new JSONException(jSONReader.mo6765K0("read org.joda.time.LocalDate error"), e11);
                }
            }
            if (!jSONReader.mo6794X0()) {
                throw new JSONException(jSONReader.mo6765K0("not support " + C3347i.m7273M(bMo6755F0)));
            }
            jSONReader.mo6864r1();
            Integer numValueOf = null;
            Integer numValueOf2 = null;
            Integer numValueOf3 = null;
            Integer numValueOf4 = null;
            Integer numValueOf5 = null;
            Integer numValueOf6 = null;
            Integer numValueOf7 = null;
            Object objMo6783T1 = null;
            while (!jSONReader.mo6861q1()) {
                long jMo6854o2 = jSONReader.mo6854o2();
                if (jMo6854o2 == C3723h0.f7138a) {
                    numValueOf = Integer.valueOf(jSONReader.mo6885x2());
                } else if (jMo6854o2 == C3723h0.f7139b) {
                    numValueOf2 = Integer.valueOf(jSONReader.mo6885x2());
                } else if (jMo6854o2 == C3723h0.f7140c) {
                    numValueOf3 = Integer.valueOf(jSONReader.mo6885x2());
                } else if (jMo6854o2 == C3723h0.f7141d) {
                    numValueOf4 = Integer.valueOf(jSONReader.mo6885x2());
                } else if (jMo6854o2 == C3723h0.f7142e) {
                    numValueOf5 = Integer.valueOf(jSONReader.mo6885x2());
                } else if (jMo6854o2 == C3723h0.f7143f) {
                    numValueOf6 = Integer.valueOf(jSONReader.mo6885x2());
                } else if (jMo6854o2 == C3723h0.f7144g) {
                    numValueOf7 = Integer.valueOf(jSONReader.mo6885x2());
                } else {
                    if (jMo6854o2 != C3723h0.f7145h) {
                        throw new JSONException(jSONReader.mo6765K0("not support fieldName " + jSONReader.mo6874u0()));
                    }
                    objMo6783T1 = jSONReader.mo6783T1(this.f7173f);
                }
            }
            try {
                return this.f7171d.newInstance(numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7, objMo6783T1);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e12) {
                throw new JSONException(jSONReader.mo6765K0("read org.joda.time.LocalDate error"), e12);
            }
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: f */
        public Class mo6471f() {
            return this.f7169b;
        }

        public f(Class cls) throws ClassNotFoundException {
            this.f7169b = cls;
            try {
                ClassLoader classLoader = cls.getClassLoader();
                Class<?> clsLoadClass = classLoader.loadClass("org.joda.time.Chronology");
                this.f7173f = clsLoadClass;
                Class<?> cls2 = Integer.TYPE;
                this.f7170c = cls.getConstructor(cls2, cls2, cls2, cls2, cls2, cls2, cls2);
                this.f7171d = cls.getConstructor(cls2, cls2, cls2, cls2, cls2, cls2, cls2, clsLoadClass);
                Class<?> clsLoadClass2 = classLoader.loadClass("org.joda.time.chrono.ISOChronology");
                this.f7172e = clsLoadClass2;
                this.f7174g = clsLoadClass2.getMethod("getInstance", null).invoke(null, null);
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e10) {
                throw new JSONException("create LocalDateWriter error", e10);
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
        public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) throws NumberFormatException {
            if (!jSONReader.mo6800Z0() && !jSONReader.mo6778R0()) {
                throw new JSONException(jSONReader.mo6765K0("not support"));
            }
            LocalDateTime localDateTimeMo6756F2 = jSONReader.mo6756F2();
            if (localDateTimeMo6756F2 == null) {
                return null;
            }
            try {
                return this.f7170c.newInstance(Integer.valueOf(localDateTimeMo6756F2.getYear()), Integer.valueOf(localDateTimeMo6756F2.getMonthValue()), Integer.valueOf(localDateTimeMo6756F2.getDayOfMonth()), Integer.valueOf(localDateTimeMo6756F2.getHour()), Integer.valueOf(localDateTimeMo6756F2.getMinute()), Integer.valueOf(localDateTimeMo6756F2.getSecond()), Integer.valueOf(localDateTimeMo6756F2.getNano() / 1000000));
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
                throw new JSONException(jSONReader.mo6765K0("read org.joda.time.LocalDate error"), e10);
            }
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.h0$g */
    public static class g extends AbstractC7864b implements InterfaceC7577o2 {

        /* renamed from: o */
        public final Class f7175o;

        /* renamed from: p */
        public final Method f7176p;

        /* renamed from: q */
        public final Method f7177q;

        /* renamed from: r */
        public final Method f7178r;

        /* renamed from: s */
        public final Method f7179s;

        /* renamed from: t */
        public final Method f7180t;

        /* renamed from: u */
        public final Method f7181u;

        /* renamed from: v */
        public final Method f7182v;

        /* renamed from: w */
        public final Method f7183w;

        /* renamed from: x */
        public final Class f7184x;

        /* renamed from: y */
        public final Object f7185y;

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int iIntValue = ((Integer) this.f7176p.invoke(obj, null)).intValue();
                int iIntValue2 = ((Integer) this.f7177q.invoke(obj, null)).intValue();
                int iIntValue3 = ((Integer) this.f7178r.invoke(obj, null)).intValue();
                int iIntValue4 = ((Integer) this.f7179s.invoke(obj, null)).intValue();
                int iIntValue5 = ((Integer) this.f7180t.invoke(obj, null)).intValue();
                int iIntValue6 = ((Integer) this.f7181u.invoke(obj, null)).intValue();
                int iIntValue7 = ((Integer) this.f7182v.invoke(obj, null)).intValue();
                Object objInvoke = this.f7183w.invoke(obj, null);
                if (jSONWriter.m6954I0(obj, type, j9)) {
                    jSONWriter.mo7043v2(C3745s0.m7914l(obj.getClass()));
                }
                if (objInvoke != this.f7185y && objInvoke != null) {
                    jSONWriter.mo6994g1();
                    jSONWriter.mo6976Z1("year");
                    jSONWriter.mo6962O1(iIntValue);
                    jSONWriter.mo6976Z1("month");
                    jSONWriter.mo6962O1(iIntValue2);
                    jSONWriter.mo6976Z1("day");
                    jSONWriter.mo6962O1(iIntValue3);
                    jSONWriter.mo6976Z1("hour");
                    jSONWriter.mo6962O1(iIntValue4);
                    jSONWriter.mo6976Z1("minute");
                    jSONWriter.mo6962O1(iIntValue5);
                    jSONWriter.mo6976Z1("second");
                    jSONWriter.mo6962O1(iIntValue6);
                    jSONWriter.mo6976Z1("millis");
                    jSONWriter.mo6962O1(iIntValue7);
                    jSONWriter.mo6976Z1("chronology");
                    jSONWriter.mo7009l1(objInvoke);
                    jSONWriter.mo6999i();
                    return;
                }
                LocalDateTime localDateTimeOf = LocalDateTime.of(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, iIntValue7 * 1000000);
                DateTimeFormatter dateTimeFormatterM25934T = m25934T();
                if (dateTimeFormatterM25934T == null) {
                    dateTimeFormatterM25934T = jSONWriter.m6983c0().m7075i();
                }
                if (dateTimeFormatterM25934T == null) {
                    jSONWriter.mo6968U1(localDateTimeOf);
                } else {
                    jSONWriter.mo7023p2(dateTimeFormatterM25934T.format(localDateTimeOf));
                }
            } catch (IllegalAccessException e10) {
                e = e10;
                throw new JSONException("write LocalDateWriter error", e);
            } catch (InvocationTargetException e11) {
                e = e11;
                throw new JSONException("write LocalDateWriter error", e);
            }
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: m */
        public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int iIntValue = ((Integer) this.f7176p.invoke(obj, null)).intValue();
                int iIntValue2 = ((Integer) this.f7177q.invoke(obj, null)).intValue();
                int iIntValue3 = ((Integer) this.f7178r.invoke(obj, null)).intValue();
                int iIntValue4 = ((Integer) this.f7179s.invoke(obj, null)).intValue();
                int iIntValue5 = ((Integer) this.f7180t.invoke(obj, null)).intValue();
                int iIntValue6 = ((Integer) this.f7181u.invoke(obj, null)).intValue();
                int iIntValue7 = ((Integer) this.f7182v.invoke(obj, null)).intValue();
                Object objInvoke = this.f7183w.invoke(obj, null);
                if (jSONWriter.m6954I0(obj, type, j9)) {
                    jSONWriter.mo7043v2(C3745s0.m7914l(obj.getClass()));
                }
                if (objInvoke != this.f7185y && objInvoke != null) {
                    jSONWriter.mo6994g1();
                    jSONWriter.mo6976Z1("year");
                    jSONWriter.mo6962O1(iIntValue);
                    jSONWriter.mo6976Z1("month");
                    jSONWriter.mo6962O1(iIntValue2);
                    jSONWriter.mo6976Z1("day");
                    jSONWriter.mo6962O1(iIntValue3);
                    jSONWriter.mo6976Z1("hour");
                    jSONWriter.mo6962O1(iIntValue4);
                    jSONWriter.mo6976Z1("minute");
                    jSONWriter.mo6962O1(iIntValue5);
                    jSONWriter.mo6976Z1("second");
                    jSONWriter.mo6962O1(iIntValue6);
                    jSONWriter.mo6976Z1("millis");
                    jSONWriter.mo6962O1(iIntValue7);
                    jSONWriter.mo6976Z1("chronology");
                    jSONWriter.mo7009l1(objInvoke);
                    jSONWriter.mo6999i();
                    return;
                }
                jSONWriter.mo6968U1(LocalDateTime.of(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, iIntValue7 * 1000000));
            } catch (IllegalAccessException e10) {
                e = e10;
                throw new JSONException("write LocalDateWriter error", e);
            } catch (InvocationTargetException e11) {
                e = e11;
                throw new JSONException("write LocalDateWriter error", e);
            }
        }

        public g(Class cls, String str) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
            super(str);
            this.f7175o = cls;
            try {
                Class<?> clsLoadClass = cls.getClassLoader().loadClass("org.joda.time.chrono.ISOChronology");
                this.f7184x = clsLoadClass;
                this.f7185y = clsLoadClass.getMethod("withUTC", null).invoke(clsLoadClass.getMethod("getInstance", null).invoke(null, null), null);
                this.f7176p = cls.getMethod("getYear", null);
                this.f7177q = cls.getMethod("getMonthOfYear", null);
                this.f7178r = cls.getMethod("getDayOfMonth", null);
                this.f7179s = cls.getMethod("getHourOfDay", null);
                this.f7180t = cls.getMethod("getMinuteOfHour", null);
                this.f7181u = cls.getMethod("getSecondOfMinute", null);
                this.f7182v = cls.getMethod("getMillisOfSecond", null);
                this.f7183w = cls.getMethod("getChronology", null);
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e10) {
                throw new JSONException("create LocalDateWriter error", e10);
            }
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

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: b */
        public /* synthetic */ long mo6498b() {
            return C7470b2.m24942a(this);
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
    /* renamed from: com.alibaba.fastjson2.util.h0$h */
    public static class h extends AbstractC7864b implements InterfaceC7577o2 {

        /* renamed from: o */
        public final Class f7186o;

        /* renamed from: p */
        public final Method f7187p;

        /* renamed from: q */
        public final Method f7188q;

        /* renamed from: r */
        public final Method f7189r;

        /* renamed from: s */
        public final Method f7190s;

        /* renamed from: t */
        public final Class f7191t;

        /* renamed from: u */
        public final Object f7192u;

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int iIntValue = ((Integer) this.f7187p.invoke(obj, null)).intValue();
                int iIntValue2 = ((Integer) this.f7188q.invoke(obj, null)).intValue();
                int iIntValue3 = ((Integer) this.f7189r.invoke(obj, null)).intValue();
                Object objInvoke = this.f7190s.invoke(obj, null);
                if (objInvoke != this.f7192u && objInvoke != null) {
                    jSONWriter.mo6994g1();
                    jSONWriter.mo6976Z1("year");
                    jSONWriter.mo6962O1(iIntValue);
                    jSONWriter.mo6976Z1("month");
                    jSONWriter.mo6962O1(iIntValue2);
                    jSONWriter.mo6976Z1("day");
                    jSONWriter.mo6962O1(iIntValue3);
                    jSONWriter.mo6976Z1("chronology");
                    jSONWriter.mo7009l1(objInvoke);
                    jSONWriter.mo6999i();
                    return;
                }
                LocalDate localDateOf = LocalDate.of(iIntValue, iIntValue2, iIntValue3);
                DateTimeFormatter dateTimeFormatterM25934T = m25934T();
                if (dateTimeFormatterM25934T == null) {
                    dateTimeFormatterM25934T = jSONWriter.m6983c0().m7075i();
                }
                if (dateTimeFormatterM25934T == null) {
                    jSONWriter.mo6967T1(localDateOf);
                } else {
                    jSONWriter.mo7023p2(dateTimeFormatterM25934T.format(localDateOf));
                }
            } catch (IllegalAccessException e10) {
                e = e10;
                throw new JSONException("write LocalDateWriter error", e);
            } catch (InvocationTargetException e11) {
                e = e11;
                throw new JSONException("write LocalDateWriter error", e);
            }
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: m */
        public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int iIntValue = ((Integer) this.f7187p.invoke(obj, null)).intValue();
                int iIntValue2 = ((Integer) this.f7188q.invoke(obj, null)).intValue();
                int iIntValue3 = ((Integer) this.f7189r.invoke(obj, null)).intValue();
                Object objInvoke = this.f7190s.invoke(obj, null);
                if (jSONWriter.m6954I0(obj, type, j9)) {
                    jSONWriter.mo7043v2(C3745s0.m7914l(obj.getClass()));
                }
                if (objInvoke != this.f7192u && objInvoke != null) {
                    jSONWriter.mo6994g1();
                    jSONWriter.mo6976Z1("year");
                    jSONWriter.mo6962O1(iIntValue);
                    jSONWriter.mo6976Z1("month");
                    jSONWriter.mo6962O1(iIntValue2);
                    jSONWriter.mo6976Z1("day");
                    jSONWriter.mo6962O1(iIntValue3);
                    jSONWriter.mo6976Z1("chronology");
                    jSONWriter.mo7009l1(objInvoke);
                    jSONWriter.mo6999i();
                    return;
                }
                jSONWriter.mo6967T1(LocalDate.of(iIntValue, iIntValue2, iIntValue3));
            } catch (IllegalAccessException e10) {
                e = e10;
                throw new JSONException("write LocalDateWriter error", e);
            } catch (InvocationTargetException e11) {
                e = e11;
                throw new JSONException("write LocalDateWriter error", e);
            }
        }

        public h(Class cls, String str) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
            super(str);
            this.f7186o = cls;
            try {
                Class<?> clsLoadClass = cls.getClassLoader().loadClass("org.joda.time.chrono.ISOChronology");
                this.f7191t = clsLoadClass;
                this.f7192u = clsLoadClass.getMethod("withUTC", null).invoke(clsLoadClass.getMethod("getInstance", null).invoke(null, null), null);
                this.f7187p = cls.getMethod("getYear", null);
                this.f7188q = cls.getMethod("getMonthOfYear", null);
                this.f7189r = cls.getMethod("getDayOfMonth", null);
                this.f7190s = cls.getMethod("getChronology", null);
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e10) {
                throw new JSONException("create LocalDateWriter error", e10);
            }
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

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: b */
        public /* synthetic */ long mo6498b() {
            return C7470b2.m24942a(this);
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

    /* renamed from: a */
    public static InterfaceC3618u3 m7867a(Class cls) {
        return new a(cls);
    }

    /* renamed from: b */
    public static InterfaceC7577o2 m7868b(Class cls) {
        return new b(cls);
    }

    /* renamed from: c */
    public static InterfaceC7577o2 m7869c(Class cls) {
        return new c(cls);
    }

    /* renamed from: d */
    public static InterfaceC3618u3 m7870d(Class cls) {
        return new d(cls);
    }

    /* renamed from: e */
    public static InterfaceC3618u3 m7871e(Class cls) {
        return new e(cls);
    }

    /* renamed from: f */
    public static InterfaceC3618u3 m7872f(Class cls) {
        return new f(cls);
    }

    /* renamed from: g */
    public static InterfaceC7577o2 m7873g(Class cls, String str) {
        return new g(cls, str);
    }

    /* renamed from: h */
    public static InterfaceC7577o2 m7874h(Class cls, String str) {
        return new h(cls, str);
    }
}
