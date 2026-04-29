package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.AbstractC4030k;
import com.alibaba.fastjson2.reader.C4001h3;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.google.gson.internal.bind.TypeAdapters;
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
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0040o;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1035w1.AbstractC40927e;
import p1035w1.C40903b2;
import p1035w1.InterfaceC41010o2;
import p1136yw.C41784a;
import p1141z0.AbstractC41820b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4249h0 {

    /* renamed from: a */
    public static final long f8865a = C4279x.m11246a("year");

    /* renamed from: b */
    public static final long f8866b = C4279x.m11246a(TypeAdapters.C2690526.f101421b);

    /* renamed from: c */
    public static final long f8867c = C4279x.m11246a("day");

    /* renamed from: d */
    public static final long f8868d = C4279x.m11246a("hour");

    /* renamed from: e */
    public static final long f8869e = C4279x.m11246a(TypeAdapters.C2690526.f101424e);

    /* renamed from: f */
    public static final long f8870f = C4279x.m11246a(TypeAdapters.C2690526.f101425f);

    /* renamed from: g */
    public static final long f8871g = C4279x.m11246a("millis");

    /* renamed from: h */
    public static final long f8872h = C4279x.m11246a("chronology");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.h0$a */
    public static class a implements InterfaceC4144u3 {

        /* renamed from: h */
        public static final long f8873h = C4279x.m11246a("minimumDaysInFirstWeek");

        /* renamed from: i */
        public static final long f8874i = C4279x.m11246a("zoneId");

        /* renamed from: b */
        public final Class f8875b;

        /* renamed from: c */
        public final Class f8876c;

        /* renamed from: d */
        public final Class f8877d;

        /* renamed from: e */
        public final Method f8878e;

        /* renamed from: f */
        public final Method f8879f;

        /* renamed from: g */
        public final Object f8880g;

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: e */
        public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) {
            throw new JSONException(jSONReader.mo10047K0("not support"));
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: f */
        public Class mo9759f() {
            return this.f8875b;
        }

        public a(Class cls) throws ClassNotFoundException {
            this.f8875b = cls;
            ClassLoader classLoader = cls.getClassLoader();
            try {
                Class<?> clsLoadClass = classLoader.loadClass("org.joda.time.chrono.GregorianChronology");
                this.f8876c = clsLoadClass;
                Class<?> clsLoadClass2 = classLoader.loadClass("org.joda.time.DateTimeZone");
                this.f8877d = clsLoadClass2;
                this.f8880g = clsLoadClass.getMethod("getInstanceUTC", null).invoke(null, null);
                this.f8878e = clsLoadClass2.getMethod("forID", String.class);
                this.f8879f = clsLoadClass.getMethod("getInstance", clsLoadClass2);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e11) {
                throw new JSONException("create ChronologyReader error", e11);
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
        public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            jSONReader.mo10146r1();
            Integer numValueOf = null;
            String strMo10101e3 = null;
            while (!jSONReader.mo10143q1()) {
                long jMo10136o2 = jSONReader.mo10136o2();
                if (jMo10136o2 == f8873h) {
                    numValueOf = Integer.valueOf(jSONReader.mo10167x2());
                } else if (jMo10136o2 == f8874i) {
                    strMo10101e3 = jSONReader.mo10101e3();
                } else {
                    throw new JSONException(jSONReader.mo10047K0("not support fieldName " + jSONReader.mo10156u0()));
                }
            }
            if (numValueOf == null) {
                if (C41784a.f151568a.equals(strMo10101e3)) {
                    return this.f8880g;
                }
                try {
                    return this.f8879f.invoke(null, this.f8878e.invoke(null, strMo10101e3));
                } catch (IllegalAccessException | InvocationTargetException e11) {
                    e11.printStackTrace();
                }
            }
            throw new JSONException(jSONReader.mo10047K0("not support"));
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.h0$b */
    public static class b implements InterfaceC41010o2 {

        /* renamed from: b */
        public final Class f8881b;

        /* renamed from: c */
        public final Method f8882c;

        /* renamed from: d */
        public final Method f8883d;

        /* renamed from: e */
        public final Method f8884e;

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: c */
        public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                String str = (String) this.f8884e.invoke(this.f8883d.invoke(obj, null), null);
                int iIntValue = ((Integer) this.f8882c.invoke(obj, null)).intValue();
                jSONWriter.mo10276g1();
                jSONWriter.mo10258Z1("minimumDaysInFirstWeek");
                jSONWriter.mo10244O1(iIntValue);
                jSONWriter.mo10258Z1("zoneId");
                jSONWriter.mo10305p2(str);
                jSONWriter.mo10281i();
            } catch (IllegalAccessException | InvocationTargetException e11) {
                throw new JSONException("write joda GregorianChronology error", e11);
            }
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: m */
        public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                String str = (String) this.f8884e.invoke(this.f8883d.invoke(obj, null), null);
                int iIntValue = ((Integer) this.f8882c.invoke(obj, null)).intValue();
                if (iIntValue == 4) {
                    jSONWriter.mo10276g1();
                    jSONWriter.mo10258Z1("zoneId");
                    jSONWriter.mo10305p2(str);
                    jSONWriter.mo10281i();
                    return;
                }
                jSONWriter.mo10276g1();
                jSONWriter.mo10258Z1("minimumDaysInFirstWeek");
                jSONWriter.mo10244O1(iIntValue);
                jSONWriter.mo10258Z1("zoneId");
                jSONWriter.mo10305p2(str);
                jSONWriter.mo10281i();
            } catch (IllegalAccessException e11) {
                e = e11;
                throw new JSONException("write joda GregorianChronology error", e);
            } catch (InvocationTargetException e12) {
                e = e12;
                throw new JSONException("write joda GregorianChronology error", e);
            }
        }

        public b(Class cls) throws NoSuchMethodException, SecurityException {
            this.f8881b = cls;
            try {
                this.f8882c = cls.getMethod("getMinimumDaysInFirstWeek", null);
                Method method = cls.getMethod("getZone", null);
                this.f8883d = method;
                this.f8884e = method.getReturnType().getMethod("getID", null);
            } catch (NoSuchMethodException e11) {
                throw new JSONException("getMethod error", e11);
            }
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

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: b */
        public /* synthetic */ long mo9786b() {
            return C40903b2.m165998a(this);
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
    /* renamed from: com.alibaba.fastjson2.util.h0$c */
    public static class c implements InterfaceC41010o2 {

        /* renamed from: b */
        public final Class f8885b;

        /* renamed from: c */
        public final Method f8886c;

        /* renamed from: d */
        public final Method f8887d;

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: c */
        public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                String str = (String) this.f8887d.invoke(this.f8886c.invoke(obj, null), null);
                jSONWriter.mo10276g1();
                jSONWriter.mo10258Z1("zoneId");
                jSONWriter.mo10305p2(str);
                jSONWriter.mo10281i();
            } catch (IllegalAccessException | InvocationTargetException e11) {
                throw new JSONException("write joda GregorianChronology error", e11);
            }
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: m */
        public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                String str = (String) this.f8887d.invoke(this.f8886c.invoke(obj, null), null);
                jSONWriter.mo10276g1();
                jSONWriter.mo10258Z1("zoneId");
                jSONWriter.mo10305p2(str);
                jSONWriter.mo10281i();
            } catch (IllegalAccessException | InvocationTargetException e11) {
                throw new JSONException("write joda GregorianChronology error", e11);
            }
        }

        public c(Class cls) throws NoSuchMethodException, SecurityException {
            this.f8885b = cls;
            try {
                Method method = cls.getMethod("getZone", null);
                this.f8886c = method;
                this.f8887d = method.getReturnType().getMethod("getID", null);
            } catch (NoSuchMethodException e11) {
                throw new JSONException("getMethod error", e11);
            }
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

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: b */
        public /* synthetic */ long mo9786b() {
            return C40903b2.m165998a(this);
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
    /* renamed from: com.alibaba.fastjson2.util.h0$d */
    public static class d implements InterfaceC4144u3 {

        /* renamed from: b */
        public final Class f8888b;

        /* renamed from: c */
        public final Constructor f8889c;

        /* renamed from: c */
        public Object m11157c(long j11) {
            try {
                return this.f8889c.newInstance(Long.valueOf(j11));
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
                throw new JSONException("create joda instant error", e11);
            }
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: f */
        public Class mo9759f() {
            return this.f8888b;
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: s */
        public Object mo9767s(Map map, long j11) {
            Long l11 = (Long) map.get("millis");
            if (l11 != null) {
                return m11157c(l11.longValue());
            }
            Number number = (Number) map.get("epochSecond");
            if (number != null) {
                return m11157c(number.longValue() * 1000);
            }
            throw new JSONException("create joda instant error");
        }

        public d(Class cls) {
            this.f8888b = cls;
            try {
                this.f8889c = cls.getConstructor(Long.TYPE);
            } catch (NoSuchMethodException e11) {
                throw new JSONException("create joda instant reader error", e11);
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
            return mo9758e(jSONReader, type, obj, j11);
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
        public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) throws NumberFormatException {
            if (jSONReader.mo10139p1()) {
                return null;
            }
            if (jSONReader.mo10060R0()) {
                return m11157c(jSONReader.mo10172z2());
            }
            if (jSONReader.mo10082Z0()) {
                Instant instantMo10161v2 = jSONReader.mo10161v2();
                if (instantMo10161v2 == null) {
                    return null;
                }
                return m11157c(instantMo10161v2.toEpochMilli());
            }
            if (jSONReader.mo10076X0()) {
                return mo9767s(jSONReader.mo10084Z2(), j11);
            }
            throw new JSONException(jSONReader.mo10047K0("not support"));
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.h0$e */
    public static class e implements InterfaceC4144u3 {

        /* renamed from: b */
        public final Class f8890b;

        /* renamed from: c */
        public final Constructor f8891c;

        /* renamed from: d */
        public final Constructor f8892d;

        /* renamed from: e */
        public final Class f8893e;

        /* renamed from: f */
        public final Class f8894f;

        /* renamed from: g */
        public final Object f8895g;

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: f */
        public Class mo9759f() {
            return this.f8890b;
        }

        public e(Class cls) throws ClassNotFoundException {
            this.f8890b = cls;
            try {
                ClassLoader classLoader = cls.getClassLoader();
                Class<?> clsLoadClass = classLoader.loadClass("org.joda.time.Chronology");
                this.f8894f = clsLoadClass;
                Class<?> cls2 = Integer.TYPE;
                this.f8891c = cls.getConstructor(cls2, cls2, cls2);
                this.f8892d = cls.getConstructor(cls2, cls2, cls2, clsLoadClass);
                Class<?> clsLoadClass2 = classLoader.loadClass("org.joda.time.chrono.ISOChronology");
                this.f8893e = clsLoadClass2;
                this.f8895g = clsLoadClass2.getMethod("getInstance", null).invoke(null, null);
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e11) {
                throw new JSONException("create LocalDateWriter error", e11);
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
            byte bMo10037F0 = jSONReader.mo10037F0();
            if (bMo10037F0 == -87) {
                LocalDate localDateMo10027A2 = jSONReader.mo10027A2();
                try {
                    return this.f8891c.newInstance(Integer.valueOf(localDateMo10027A2.getYear()), Integer.valueOf(localDateMo10027A2.getMonthValue()), Integer.valueOf(localDateMo10027A2.getDayOfMonth()));
                } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
                    throw new JSONException(jSONReader.mo10047K0("read org.joda.time.LocalDate error"), e11);
                }
            }
            if (jSONReader.mo10076X0()) {
                jSONReader.mo10146r1();
                Integer numValueOf = null;
                Integer numValueOf2 = null;
                Integer numValueOf3 = null;
                Object objMo10065T1 = null;
                while (!jSONReader.mo10143q1()) {
                    long jMo10136o2 = jSONReader.mo10136o2();
                    if (jMo10136o2 == C4249h0.f8865a) {
                        numValueOf = Integer.valueOf(jSONReader.mo10167x2());
                    } else if (jMo10136o2 == C4249h0.f8866b) {
                        numValueOf2 = Integer.valueOf(jSONReader.mo10167x2());
                    } else if (jMo10136o2 == C4249h0.f8867c) {
                        numValueOf3 = Integer.valueOf(jSONReader.mo10167x2());
                    } else if (jMo10136o2 == C4249h0.f8872h) {
                        objMo10065T1 = jSONReader.mo10065T1(this.f8894f);
                    } else {
                        throw new JSONException(jSONReader.mo10047K0("not support fieldName " + jSONReader.mo10156u0()));
                    }
                }
                try {
                    return this.f8892d.newInstance(numValueOf, numValueOf2, numValueOf3, objMo10065T1);
                } catch (IllegalAccessException | InstantiationException | InvocationTargetException e12) {
                    throw new JSONException(jSONReader.mo10047K0("read org.joda.time.LocalDate error"), e12);
                }
            }
            throw new JSONException(jSONReader.mo10047K0("not support " + C3873i.m10555M(bMo10037F0)));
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
            LocalDate localDateMo10027A2;
            if (jSONReader.mo10139p1() || (localDateMo10027A2 = jSONReader.mo10027A2()) == null) {
                return null;
            }
            try {
                return this.f8892d.newInstance(Integer.valueOf(localDateMo10027A2.getYear()), Integer.valueOf(localDateMo10027A2.getMonthValue()), Integer.valueOf(localDateMo10027A2.getDayOfMonth()), null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
                throw new JSONException(jSONReader.mo10047K0("read org.joda.time.LocalDate error"), e11);
            }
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.h0$f */
    public static class f implements InterfaceC4144u3 {

        /* renamed from: b */
        public final Class f8896b;

        /* renamed from: c */
        public final Constructor f8897c;

        /* renamed from: d */
        public final Constructor f8898d;

        /* renamed from: e */
        public final Class f8899e;

        /* renamed from: f */
        public final Class f8900f;

        /* renamed from: g */
        public final Object f8901g;

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: K */
        public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) throws NumberFormatException {
            byte bMo10037F0 = jSONReader.mo10037F0();
            if (bMo10037F0 == -87) {
                LocalDate localDateMo10027A2 = jSONReader.mo10027A2();
                try {
                    return this.f8897c.newInstance(Integer.valueOf(localDateMo10027A2.getYear()), Integer.valueOf(localDateMo10027A2.getMonthValue()), Integer.valueOf(localDateMo10027A2.getDayOfMonth()), 0, 0, 0, 0);
                } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
                    throw new JSONException(jSONReader.mo10047K0("read org.joda.time.LocalDate error"), e11);
                }
            }
            if (bMo10037F0 == -88) {
                LocalDateTime localDateTimeMo10038F2 = jSONReader.mo10038F2();
                try {
                    return this.f8897c.newInstance(Integer.valueOf(localDateTimeMo10038F2.getYear()), Integer.valueOf(localDateTimeMo10038F2.getMonthValue()), Integer.valueOf(localDateTimeMo10038F2.getDayOfMonth()), Integer.valueOf(localDateTimeMo10038F2.getHour()), Integer.valueOf(localDateTimeMo10038F2.getMinute()), Integer.valueOf(localDateTimeMo10038F2.getSecond()), Integer.valueOf(localDateTimeMo10038F2.getNano() / 1000000));
                } catch (IllegalAccessException | InstantiationException | InvocationTargetException e12) {
                    throw new JSONException(jSONReader.mo10047K0("read org.joda.time.LocalDate error"), e12);
                }
            }
            if (!jSONReader.mo10076X0()) {
                throw new JSONException(jSONReader.mo10047K0("not support " + C3873i.m10555M(bMo10037F0)));
            }
            jSONReader.mo10146r1();
            Integer numValueOf = null;
            Integer numValueOf2 = null;
            Integer numValueOf3 = null;
            Integer numValueOf4 = null;
            Integer numValueOf5 = null;
            Integer numValueOf6 = null;
            Integer numValueOf7 = null;
            Object objMo10065T1 = null;
            while (!jSONReader.mo10143q1()) {
                long jMo10136o2 = jSONReader.mo10136o2();
                if (jMo10136o2 == C4249h0.f8865a) {
                    numValueOf = Integer.valueOf(jSONReader.mo10167x2());
                } else if (jMo10136o2 == C4249h0.f8866b) {
                    numValueOf2 = Integer.valueOf(jSONReader.mo10167x2());
                } else if (jMo10136o2 == C4249h0.f8867c) {
                    numValueOf3 = Integer.valueOf(jSONReader.mo10167x2());
                } else if (jMo10136o2 == C4249h0.f8868d) {
                    numValueOf4 = Integer.valueOf(jSONReader.mo10167x2());
                } else if (jMo10136o2 == C4249h0.f8869e) {
                    numValueOf5 = Integer.valueOf(jSONReader.mo10167x2());
                } else if (jMo10136o2 == C4249h0.f8870f) {
                    numValueOf6 = Integer.valueOf(jSONReader.mo10167x2());
                } else if (jMo10136o2 == C4249h0.f8871g) {
                    numValueOf7 = Integer.valueOf(jSONReader.mo10167x2());
                } else {
                    if (jMo10136o2 != C4249h0.f8872h) {
                        throw new JSONException(jSONReader.mo10047K0("not support fieldName " + jSONReader.mo10156u0()));
                    }
                    objMo10065T1 = jSONReader.mo10065T1(this.f8900f);
                }
            }
            try {
                return this.f8898d.newInstance(numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7, objMo10065T1);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e13) {
                throw new JSONException(jSONReader.mo10047K0("read org.joda.time.LocalDate error"), e13);
            }
        }

        @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: f */
        public Class mo9759f() {
            return this.f8896b;
        }

        public f(Class cls) throws ClassNotFoundException {
            this.f8896b = cls;
            try {
                ClassLoader classLoader = cls.getClassLoader();
                Class<?> clsLoadClass = classLoader.loadClass("org.joda.time.Chronology");
                this.f8900f = clsLoadClass;
                Class<?> cls2 = Integer.TYPE;
                this.f8897c = cls.getConstructor(cls2, cls2, cls2, cls2, cls2, cls2, cls2);
                this.f8898d = cls.getConstructor(cls2, cls2, cls2, cls2, cls2, cls2, cls2, clsLoadClass);
                Class<?> clsLoadClass2 = classLoader.loadClass("org.joda.time.chrono.ISOChronology");
                this.f8899e = clsLoadClass2;
                this.f8901g = clsLoadClass2.getMethod("getInstance", null).invoke(null, null);
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e11) {
                throw new JSONException("create LocalDateWriter error", e11);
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
        public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) throws NumberFormatException {
            if (!jSONReader.mo10082Z0() && !jSONReader.mo10060R0()) {
                throw new JSONException(jSONReader.mo10047K0("not support"));
            }
            LocalDateTime localDateTimeMo10038F2 = jSONReader.mo10038F2();
            if (localDateTimeMo10038F2 == null) {
                return null;
            }
            try {
                return this.f8897c.newInstance(Integer.valueOf(localDateTimeMo10038F2.getYear()), Integer.valueOf(localDateTimeMo10038F2.getMonthValue()), Integer.valueOf(localDateTimeMo10038F2.getDayOfMonth()), Integer.valueOf(localDateTimeMo10038F2.getHour()), Integer.valueOf(localDateTimeMo10038F2.getMinute()), Integer.valueOf(localDateTimeMo10038F2.getSecond()), Integer.valueOf(localDateTimeMo10038F2.getNano() / 1000000));
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
                throw new JSONException(jSONReader.mo10047K0("read org.joda.time.LocalDate error"), e11);
            }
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.h0$g */
    public static class g extends AbstractC41820b implements InterfaceC41010o2 {

        /* renamed from: o */
        public final Class f8902o;

        /* renamed from: p */
        public final Method f8903p;

        /* renamed from: q */
        public final Method f8904q;

        /* renamed from: r */
        public final Method f8905r;

        /* renamed from: s */
        public final Method f8906s;

        /* renamed from: t */
        public final Method f8907t;

        /* renamed from: u */
        public final Method f8908u;

        /* renamed from: v */
        public final Method f8909v;

        /* renamed from: w */
        public final Method f8910w;

        /* renamed from: x */
        public final Class f8911x;

        /* renamed from: y */
        public final Object f8912y;

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: c */
        public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int iIntValue = ((Integer) this.f8903p.invoke(obj, null)).intValue();
                int iIntValue2 = ((Integer) this.f8904q.invoke(obj, null)).intValue();
                int iIntValue3 = ((Integer) this.f8905r.invoke(obj, null)).intValue();
                int iIntValue4 = ((Integer) this.f8906s.invoke(obj, null)).intValue();
                int iIntValue5 = ((Integer) this.f8907t.invoke(obj, null)).intValue();
                int iIntValue6 = ((Integer) this.f8908u.invoke(obj, null)).intValue();
                int iIntValue7 = ((Integer) this.f8909v.invoke(obj, null)).intValue();
                Object objInvoke = this.f8910w.invoke(obj, null);
                if (jSONWriter.m10236I0(obj, type, j11)) {
                    jSONWriter.mo10325v2(C4271s0.m11196l(obj.getClass()));
                }
                if (objInvoke != this.f8912y && objInvoke != null) {
                    jSONWriter.mo10276g1();
                    jSONWriter.mo10258Z1("year");
                    jSONWriter.mo10244O1(iIntValue);
                    jSONWriter.mo10258Z1(TypeAdapters.C2690526.f101421b);
                    jSONWriter.mo10244O1(iIntValue2);
                    jSONWriter.mo10258Z1("day");
                    jSONWriter.mo10244O1(iIntValue3);
                    jSONWriter.mo10258Z1("hour");
                    jSONWriter.mo10244O1(iIntValue4);
                    jSONWriter.mo10258Z1(TypeAdapters.C2690526.f101424e);
                    jSONWriter.mo10244O1(iIntValue5);
                    jSONWriter.mo10258Z1(TypeAdapters.C2690526.f101425f);
                    jSONWriter.mo10244O1(iIntValue6);
                    jSONWriter.mo10258Z1("millis");
                    jSONWriter.mo10244O1(iIntValue7);
                    jSONWriter.mo10258Z1("chronology");
                    jSONWriter.mo10291l1(objInvoke);
                    jSONWriter.mo10281i();
                    return;
                }
                LocalDateTime localDateTimeOf = LocalDateTime.of(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, iIntValue7 * 1000000);
                DateTimeFormatter dateTimeFormatterM169105T = m169105T();
                if (dateTimeFormatterM169105T == null) {
                    dateTimeFormatterM169105T = jSONWriter.m10265c0().m10357i();
                }
                if (dateTimeFormatterM169105T == null) {
                    jSONWriter.mo10250U1(localDateTimeOf);
                } else {
                    jSONWriter.mo10305p2(dateTimeFormatterM169105T.format(localDateTimeOf));
                }
            } catch (IllegalAccessException e11) {
                e = e11;
                throw new JSONException("write LocalDateWriter error", e);
            } catch (InvocationTargetException e12) {
                e = e12;
                throw new JSONException("write LocalDateWriter error", e);
            }
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: m */
        public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int iIntValue = ((Integer) this.f8903p.invoke(obj, null)).intValue();
                int iIntValue2 = ((Integer) this.f8904q.invoke(obj, null)).intValue();
                int iIntValue3 = ((Integer) this.f8905r.invoke(obj, null)).intValue();
                int iIntValue4 = ((Integer) this.f8906s.invoke(obj, null)).intValue();
                int iIntValue5 = ((Integer) this.f8907t.invoke(obj, null)).intValue();
                int iIntValue6 = ((Integer) this.f8908u.invoke(obj, null)).intValue();
                int iIntValue7 = ((Integer) this.f8909v.invoke(obj, null)).intValue();
                Object objInvoke = this.f8910w.invoke(obj, null);
                if (jSONWriter.m10236I0(obj, type, j11)) {
                    jSONWriter.mo10325v2(C4271s0.m11196l(obj.getClass()));
                }
                if (objInvoke != this.f8912y && objInvoke != null) {
                    jSONWriter.mo10276g1();
                    jSONWriter.mo10258Z1("year");
                    jSONWriter.mo10244O1(iIntValue);
                    jSONWriter.mo10258Z1(TypeAdapters.C2690526.f101421b);
                    jSONWriter.mo10244O1(iIntValue2);
                    jSONWriter.mo10258Z1("day");
                    jSONWriter.mo10244O1(iIntValue3);
                    jSONWriter.mo10258Z1("hour");
                    jSONWriter.mo10244O1(iIntValue4);
                    jSONWriter.mo10258Z1(TypeAdapters.C2690526.f101424e);
                    jSONWriter.mo10244O1(iIntValue5);
                    jSONWriter.mo10258Z1(TypeAdapters.C2690526.f101425f);
                    jSONWriter.mo10244O1(iIntValue6);
                    jSONWriter.mo10258Z1("millis");
                    jSONWriter.mo10244O1(iIntValue7);
                    jSONWriter.mo10258Z1("chronology");
                    jSONWriter.mo10291l1(objInvoke);
                    jSONWriter.mo10281i();
                    return;
                }
                jSONWriter.mo10250U1(LocalDateTime.of(iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, iIntValue7 * 1000000));
            } catch (IllegalAccessException e11) {
                e = e11;
                throw new JSONException("write LocalDateWriter error", e);
            } catch (InvocationTargetException e12) {
                e = e12;
                throw new JSONException("write LocalDateWriter error", e);
            }
        }

        public g(Class cls, String str) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
            super(str);
            this.f8902o = cls;
            try {
                Class<?> clsLoadClass = cls.getClassLoader().loadClass("org.joda.time.chrono.ISOChronology");
                this.f8911x = clsLoadClass;
                this.f8912y = clsLoadClass.getMethod("withUTC", null).invoke(clsLoadClass.getMethod("getInstance", null).invoke(null, null), null);
                this.f8903p = cls.getMethod("getYear", null);
                this.f8904q = cls.getMethod("getMonthOfYear", null);
                this.f8905r = cls.getMethod("getDayOfMonth", null);
                this.f8906s = cls.getMethod("getHourOfDay", null);
                this.f8907t = cls.getMethod("getMinuteOfHour", null);
                this.f8908u = cls.getMethod("getSecondOfMinute", null);
                this.f8909v = cls.getMethod("getMillisOfSecond", null);
                this.f8910w = cls.getMethod("getChronology", null);
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e11) {
                throw new JSONException("create LocalDateWriter error", e11);
            }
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

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: b */
        public /* synthetic */ long mo9786b() {
            return C40903b2.m165998a(this);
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
    /* renamed from: com.alibaba.fastjson2.util.h0$h */
    public static class h extends AbstractC41820b implements InterfaceC41010o2 {

        /* renamed from: o */
        public final Class f8913o;

        /* renamed from: p */
        public final Method f8914p;

        /* renamed from: q */
        public final Method f8915q;

        /* renamed from: r */
        public final Method f8916r;

        /* renamed from: s */
        public final Method f8917s;

        /* renamed from: t */
        public final Class f8918t;

        /* renamed from: u */
        public final Object f8919u;

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: c */
        public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int iIntValue = ((Integer) this.f8914p.invoke(obj, null)).intValue();
                int iIntValue2 = ((Integer) this.f8915q.invoke(obj, null)).intValue();
                int iIntValue3 = ((Integer) this.f8916r.invoke(obj, null)).intValue();
                Object objInvoke = this.f8917s.invoke(obj, null);
                if (objInvoke != this.f8919u && objInvoke != null) {
                    jSONWriter.mo10276g1();
                    jSONWriter.mo10258Z1("year");
                    jSONWriter.mo10244O1(iIntValue);
                    jSONWriter.mo10258Z1(TypeAdapters.C2690526.f101421b);
                    jSONWriter.mo10244O1(iIntValue2);
                    jSONWriter.mo10258Z1("day");
                    jSONWriter.mo10244O1(iIntValue3);
                    jSONWriter.mo10258Z1("chronology");
                    jSONWriter.mo10291l1(objInvoke);
                    jSONWriter.mo10281i();
                    return;
                }
                LocalDate localDateOf = LocalDate.of(iIntValue, iIntValue2, iIntValue3);
                DateTimeFormatter dateTimeFormatterM169105T = m169105T();
                if (dateTimeFormatterM169105T == null) {
                    dateTimeFormatterM169105T = jSONWriter.m10265c0().m10357i();
                }
                if (dateTimeFormatterM169105T == null) {
                    jSONWriter.mo10249T1(localDateOf);
                } else {
                    jSONWriter.mo10305p2(dateTimeFormatterM169105T.format(localDateOf));
                }
            } catch (IllegalAccessException e11) {
                e = e11;
                throw new JSONException("write LocalDateWriter error", e);
            } catch (InvocationTargetException e12) {
                e = e12;
                throw new JSONException("write LocalDateWriter error", e);
            }
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: m */
        public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int iIntValue = ((Integer) this.f8914p.invoke(obj, null)).intValue();
                int iIntValue2 = ((Integer) this.f8915q.invoke(obj, null)).intValue();
                int iIntValue3 = ((Integer) this.f8916r.invoke(obj, null)).intValue();
                Object objInvoke = this.f8917s.invoke(obj, null);
                if (jSONWriter.m10236I0(obj, type, j11)) {
                    jSONWriter.mo10325v2(C4271s0.m11196l(obj.getClass()));
                }
                if (objInvoke != this.f8919u && objInvoke != null) {
                    jSONWriter.mo10276g1();
                    jSONWriter.mo10258Z1("year");
                    jSONWriter.mo10244O1(iIntValue);
                    jSONWriter.mo10258Z1(TypeAdapters.C2690526.f101421b);
                    jSONWriter.mo10244O1(iIntValue2);
                    jSONWriter.mo10258Z1("day");
                    jSONWriter.mo10244O1(iIntValue3);
                    jSONWriter.mo10258Z1("chronology");
                    jSONWriter.mo10291l1(objInvoke);
                    jSONWriter.mo10281i();
                    return;
                }
                jSONWriter.mo10249T1(LocalDate.of(iIntValue, iIntValue2, iIntValue3));
            } catch (IllegalAccessException e11) {
                e = e11;
                throw new JSONException("write LocalDateWriter error", e);
            } catch (InvocationTargetException e12) {
                e = e12;
                throw new JSONException("write LocalDateWriter error", e);
            }
        }

        public h(Class cls, String str) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
            super(str);
            this.f8913o = cls;
            try {
                Class<?> clsLoadClass = cls.getClassLoader().loadClass("org.joda.time.chrono.ISOChronology");
                this.f8918t = clsLoadClass;
                this.f8919u = clsLoadClass.getMethod("withUTC", null).invoke(clsLoadClass.getMethod("getInstance", null).invoke(null, null), null);
                this.f8914p = cls.getMethod("getYear", null);
                this.f8915q = cls.getMethod("getMonthOfYear", null);
                this.f8916r = cls.getMethod("getDayOfMonth", null);
                this.f8917s = cls.getMethod("getChronology", null);
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException e11) {
                throw new JSONException("create LocalDateWriter error", e11);
            }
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

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: b */
        public /* synthetic */ long mo9786b() {
            return C40903b2.m165998a(this);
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

    /* renamed from: a */
    public static InterfaceC4144u3 m11149a(Class cls) {
        return new a(cls);
    }

    /* renamed from: b */
    public static InterfaceC41010o2 m11150b(Class cls) {
        return new b(cls);
    }

    /* renamed from: c */
    public static InterfaceC41010o2 m11151c(Class cls) {
        return new c(cls);
    }

    /* renamed from: d */
    public static InterfaceC4144u3 m11152d(Class cls) {
        return new d(cls);
    }

    /* renamed from: e */
    public static InterfaceC4144u3 m11153e(Class cls) {
        return new e(cls);
    }

    /* renamed from: f */
    public static InterfaceC4144u3 m11154f(Class cls) {
        return new f(cls);
    }

    /* renamed from: g */
    public static InterfaceC41010o2 m11155g(Class cls, String str) {
        return new g(cls, str);
    }

    /* renamed from: h */
    public static InterfaceC41010o2 m11156h(Class cls, String str) {
        return new h(cls, str);
    }
}
