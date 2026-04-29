package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.C4048l6;
import com.alibaba.fastjson2.reader.InterfaceC4144u3;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.sql.Clob;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p002a1.C0029f;
import p002a1.C0031g;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0040o;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1035w1.AbstractC40927e;
import p1035w1.C40903b2;
import p1035w1.InterfaceC41010o2;
import p1141z0.AbstractC41820b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4241d0 {

    /* renamed from: a */
    public static Class f8846a;

    /* renamed from: b */
    public static volatile boolean f8847b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.d0$a */
    public static class a implements InterfaceC41010o2 {

        /* renamed from: b */
        public final Class f8848b;

        /* renamed from: c */
        public final Method f8849c;

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: c */
        public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) throws IOException {
            try {
                jSONWriter.m10301o2((Reader) this.f8849c.invoke(obj, null));
            } catch (Throwable th2) {
                throw new JSONException("invoke method getCharacterStream error", th2);
            }
        }

        public a(Class cls) {
            if (C4241d0.f8846a == null && !C4241d0.f8847b) {
                try {
                    C4241d0.f8846a = Clob.class;
                } catch (Throwable unused) {
                    C4241d0.f8847b = true;
                }
            }
            Class cls2 = C4241d0.f8846a;
            if (cls2 != null) {
                this.f8848b = cls;
                try {
                    this.f8849c = cls2.getMethod("getCharacterStream", null);
                    return;
                } catch (Throwable th2) {
                    throw new JSONException("getMethod getCharacterStream error", th2);
                }
            }
            throw new JSONException("class java.sql.Clob not found");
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
        /* renamed from: m */
        public /* synthetic */ void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166012o(this, jSONWriter, obj, obj2, type, j11);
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
    /* renamed from: com.alibaba.fastjson2.util.d0$b */
    public static class b extends C4048l6 {

        /* renamed from: p */
        public final Constructor f8850p;

        /* renamed from: q */
        public final Method f8851q;

        /* renamed from: X */
        public Object m11141X(long j11) {
            try {
                return this.f8850p.newInstance(Long.valueOf(j11));
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
                throw new JSONException("create java.sql.Date error", e11);
            }
        }

        public b(Class cls, String str, Locale locale) {
            super(str, locale);
            try {
                this.f8850p = cls.getConstructor(Long.TYPE);
                this.f8851q = cls.getMethod("valueOf", C0029f.m108a());
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("illegal stat", e11);
            }
        }

        @Override // com.alibaba.fastjson2.reader.C4048l6, com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: K */
        public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
            return mo9758e(jSONReader, type, obj, j11);
        }

        @Override // com.alibaba.fastjson2.reader.C4048l6, com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: e */
        public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) throws NumberFormatException {
            Instant instant;
            if (jSONReader.mo10060R0()) {
                long jMo10172z2 = jSONReader.mo10172z2();
                if (this.f151776c) {
                    jMo10172z2 *= 1000;
                }
                return m11141X(jMo10172z2);
            }
            if (jSONReader.mo10157u2()) {
                return null;
            }
            if (this.f151776c && jSONReader.mo10082Z0()) {
                return m11141X(Long.parseLong(jSONReader.mo10101e3()) * 1000);
            }
            if (this.f151775b != null && !this.f151778e && !this.f151777d) {
                String strMo10101e3 = jSONReader.mo10101e3();
                if (strMo10101e3.isEmpty()) {
                    return null;
                }
                DateTimeFormatter dateTimeFormatterM169105T = m169105T();
                if (this.f151775b != null && !this.f151780g) {
                    instant = LocalDateTime.of(LocalDate.parse(strMo10101e3, dateTimeFormatterM169105T), LocalTime.MIN).atZone(jSONReader.m10153t0().m10193s()).toInstant();
                } else {
                    instant = LocalDateTime.parse(strMo10101e3, dateTimeFormatterM169105T).atZone(jSONReader.m10153t0().m10193s()).toInstant();
                }
                return m11141X(instant.toEpochMilli());
            }
            LocalDateTime localDateTimeMo10038F2 = jSONReader.mo10038F2();
            if (localDateTimeMo10038F2 != null) {
                try {
                    return this.f8851q.invoke(null, localDateTimeMo10038F2.toLocalDate());
                } catch (IllegalAccessException | InvocationTargetException e11) {
                    throw new JSONException(jSONReader.mo10047K0("invoke method java.sql.Date.valueOf error"), e11);
                }
            }
            if (jSONReader.wasNull()) {
                return null;
            }
            return m11141X(jSONReader.m10066T2());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.d0$c */
    public static class c extends C4048l6 {

        /* renamed from: p */
        public final Constructor f8852p;

        /* renamed from: q */
        public final Method f8853q;

        /* renamed from: X */
        public Object m11142X(long j11) {
            try {
                return this.f8852p.newInstance(Long.valueOf(j11));
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
                throw new JSONException("create java.sql.Timestamp error", e11);
            }
        }

        public c(Class cls, String str, Locale locale) {
            super(str, locale);
            try {
                this.f8852p = cls.getConstructor(Long.TYPE);
                this.f8853q = cls.getMethod("valueOf", String.class);
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("illegal stat", e11);
            }
        }

        @Override // com.alibaba.fastjson2.reader.C4048l6, com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: K */
        public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
            return mo9758e(jSONReader, type, obj, j11);
        }

        @Override // com.alibaba.fastjson2.reader.C4048l6, com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: e */
        public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) throws NumberFormatException {
            ZonedDateTime zonedDateTimeMo10118j3;
            LocalDateTime localDateTimeOf;
            if (jSONReader.mo10060R0()) {
                long jMo10172z2 = jSONReader.mo10172z2();
                if (this.f151776c) {
                    jMo10172z2 *= 1000;
                }
                return m11142X(jMo10172z2);
            }
            if (jSONReader.mo10157u2()) {
                return null;
            }
            if (!this.f151778e && !this.f151777d) {
                if (this.f151776c) {
                    return m11142X(jSONReader.mo10170y2().longValue() * 1000);
                }
                if (this.f151775b != null) {
                    DateTimeFormatter dateTimeFormatterM169106U = m169106U(jSONReader.m10169y0());
                    if (dateTimeFormatterM169106U != null) {
                        String strMo10101e3 = jSONReader.mo10101e3();
                        if (strMo10101e3.isEmpty()) {
                            return null;
                        }
                        if (!this.f151780g) {
                            localDateTimeOf = LocalDateTime.of(LocalDate.parse(strMo10101e3, dateTimeFormatterM169106U), LocalTime.MIN);
                        } else {
                            localDateTimeOf = !this.f151779f ? LocalDateTime.of(LocalDate.of(1970, 1, 1), LocalTime.parse(strMo10101e3, dateTimeFormatterM169106U)) : LocalDateTime.parse(strMo10101e3, dateTimeFormatterM169106U);
                        }
                        zonedDateTimeMo10118j3 = localDateTimeOf.atZone(jSONReader.m10153t0().m10193s());
                    } else {
                        zonedDateTimeMo10118j3 = jSONReader.mo10118j3();
                    }
                    return m11142X(zonedDateTimeMo10118j3.toInstant().toEpochMilli());
                }
                String strMo10101e32 = jSONReader.mo10101e3();
                if (!"0000-00-00".equals(strMo10101e32) && !"0000-00-00 00:00:00".equals(strMo10101e32)) {
                    if (strMo10101e32.isEmpty() || "null".equals(strMo10101e32)) {
                        return null;
                    }
                    try {
                        return this.f8853q.invoke(null, strMo10101e32);
                    } catch (IllegalAccessException | InvocationTargetException e11) {
                        throw new JSONException(jSONReader.mo10047K0("invoke java.sql.Time.valueOf error"), e11);
                    }
                }
                return m11142X(0L);
            }
            return m11142X(jSONReader.m10066T2());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.d0$d */
    public static class d extends AbstractC41820b implements InterfaceC41010o2 {

        /* renamed from: o */
        public static d f8854o = new d(null);

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: c */
        public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            String strM10356h;
            if (obj == null) {
                jSONWriter.mo10277g2();
                return;
            }
            JSONWriter.C3839a c3839aM10265c0 = jSONWriter.m10265c0();
            if (this.f151776c || c3839aM10265c0.m10372x()) {
                jSONWriter.mo10246Q1(((Date) obj).getTime() / 1000);
                return;
            }
            if (this.f151777d || c3839aM10265c0.m10371w()) {
                jSONWriter.mo10246Q1(((Date) obj).getTime());
                return;
            }
            if (this.f151778e || c3839aM10265c0.m10370v()) {
                ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(((Date) obj).getTime()), c3839aM10265c0.m10367s());
                jSONWriter.mo10336z1(zonedDateTimeOfInstant.getYear(), zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), 0, zonedDateTimeOfInstant.getOffset().getTotalSeconds(), true);
                return;
            }
            String str = this.f151775b;
            DateTimeFormatter dateTimeFormatterM169105T = (str == null || str.contains("dd")) ? null : m169105T();
            if (dateTimeFormatterM169105T == null && (strM10356h = c3839aM10265c0.m10356h()) != null && !strM10356h.contains("dd")) {
                dateTimeFormatterM169105T = c3839aM10265c0.m10357i();
            }
            if (dateTimeFormatterM169105T == null) {
                jSONWriter.mo10305p2(obj.toString());
            } else {
                jSONWriter.mo10305p2(dateTimeFormatterM169105T.format(ZonedDateTime.ofInstant(Instant.ofEpochMilli(((Date) obj).getTime()), c3839aM10265c0.m10367s())));
            }
        }

        public d(String str) {
            super(str);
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
        /* renamed from: m */
        public /* synthetic */ void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            C40903b2.m166012o(this, jSONWriter, obj, obj2, type, j11);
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
    /* renamed from: com.alibaba.fastjson2.util.d0$e */
    public static class e extends C4048l6 {

        /* renamed from: p */
        public final Constructor f8855p;

        /* renamed from: q */
        public final Method f8856q;

        /* renamed from: r */
        public final Method f8857r;

        /* renamed from: X */
        public Object m11143X(long j11, int i11) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            try {
                Object objNewInstance = this.f8855p.newInstance(Long.valueOf(j11));
                if (i11 == 0) {
                    return objNewInstance;
                }
                this.f8856q.invoke(objNewInstance, Integer.valueOf(i11));
                return objNewInstance;
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
                throw new JSONException("create java.sql.Timestamp error", e11);
            }
        }

        public e(Class cls, String str, Locale locale) {
            super(str, locale);
            try {
                this.f8855p = cls.getConstructor(Long.TYPE);
                this.f8856q = cls.getMethod("setNanos", Integer.TYPE);
                this.f8857r = cls.getMethod("valueOf", C0031g.m117a());
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("illegal stat", e11);
            }
        }

        @Override // com.alibaba.fastjson2.reader.C4048l6, com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: K */
        public Object mo9751K(JSONReader jSONReader, Type type, Object obj, long j11) {
            if (jSONReader.mo10060R0()) {
                long jMo10172z2 = jSONReader.mo10172z2();
                if (this.f151776c) {
                    jMo10172z2 *= 1000;
                }
                return m11143X(jMo10172z2, 0);
            }
            if (jSONReader.mo10157u2()) {
                return null;
            }
            return mo9758e(jSONReader, type, obj, j11);
        }

        @Override // com.alibaba.fastjson2.reader.C4048l6, com.alibaba.fastjson2.reader.InterfaceC4144u3
        /* renamed from: e */
        public Object mo9758e(JSONReader jSONReader, Type type, Object obj, long j11) throws NumberFormatException {
            Instant instant;
            if (jSONReader.mo10060R0()) {
                long jMo10172z2 = jSONReader.mo10172z2();
                if (this.f151776c) {
                    jMo10172z2 *= 1000;
                }
                return m11143X(jMo10172z2, 0);
            }
            if (jSONReader.mo10157u2()) {
                return null;
            }
            if (this.f151775b != null && !this.f151778e && !this.f151777d) {
                String strMo10101e3 = jSONReader.mo10101e3();
                if (strMo10101e3.isEmpty()) {
                    return null;
                }
                DateTimeFormatter dateTimeFormatterM169105T = m169105T();
                if (!this.f151780g) {
                    instant = LocalDateTime.of(LocalDate.parse(strMo10101e3, dateTimeFormatterM169105T), LocalTime.MIN).atZone(jSONReader.m10153t0().m10193s()).toInstant();
                } else {
                    instant = LocalDateTime.parse(strMo10101e3, dateTimeFormatterM169105T).atZone(jSONReader.m10153t0().m10193s()).toInstant();
                }
                return m11143X(instant.toEpochMilli(), instant.getNano());
            }
            LocalDateTime localDateTimeMo10038F2 = jSONReader.mo10038F2();
            if (localDateTimeMo10038F2 != null) {
                try {
                    return this.f8857r.invoke(null, localDateTimeMo10038F2);
                } catch (IllegalAccessException | InvocationTargetException e11) {
                    throw new JSONException("invoke java.sql.Timestamp.valueOf error", e11);
                }
            }
            if (jSONReader.wasNull()) {
                return null;
            }
            return m11143X(jSONReader.m10066T2(), 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.d0$f */
    public static class f extends AbstractC41820b implements InterfaceC41010o2 {

        /* renamed from: o */
        public final Method f8858o;

        /* renamed from: p */
        public final Method f8859p;

        /* renamed from: V */
        public final int m11144V(Object obj) {
            try {
                return ((Integer) this.f8858o.invoke(obj, null)).intValue();
            } catch (IllegalAccessException | InvocationTargetException e11) {
                throw new JSONException("getNanos error", e11);
            }
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: c */
        public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            if (obj == null) {
                jSONWriter.mo10277g2();
                return;
            }
            JSONWriter.C3839a c3839aM10265c0 = jSONWriter.m10265c0();
            Date date = (Date) obj;
            if (this.f151776c || c3839aM10265c0.m10372x()) {
                jSONWriter.mo10246Q1(date.getTime() / 1000);
                return;
            }
            ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(date.toInstant(), c3839aM10265c0.m10367s());
            int totalSeconds = zonedDateTimeOfInstant.getOffset().getTotalSeconds();
            if ((this.f151778e || c3839aM10265c0.m10370v()) && zonedDateTimeOfInstant.getNano() % 1000000 == 0) {
                jSONWriter.mo10336z1(zonedDateTimeOfInstant.getYear(), zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), zonedDateTimeOfInstant.getNano() / 1000000, totalSeconds, true);
                return;
            }
            DateTimeFormatter dateTimeFormatterM169105T = m169105T();
            if (dateTimeFormatterM169105T == null) {
                dateTimeFormatterM169105T = c3839aM10265c0.m10357i();
            }
            if (dateTimeFormatterM169105T != null) {
                jSONWriter.mo10305p2(dateTimeFormatterM169105T.format(zonedDateTimeOfInstant));
                return;
            }
            if (this.f151777d || c3839aM10265c0.m10371w()) {
                jSONWriter.mo10246Q1(date.getTime());
                return;
            }
            int iM11144V = m11144V(date);
            if (iM11144V == 0) {
                jSONWriter.mo10246Q1(date.getTime());
                return;
            }
            int year = zonedDateTimeOfInstant.getYear();
            int monthValue = zonedDateTimeOfInstant.getMonthValue();
            int dayOfMonth = zonedDateTimeOfInstant.getDayOfMonth();
            int hour = zonedDateTimeOfInstant.getHour();
            int minute = zonedDateTimeOfInstant.getMinute();
            int second = zonedDateTimeOfInstant.getSecond();
            if (iM11144V == 0) {
                jSONWriter.mo10333y1(year, monthValue, dayOfMonth, hour, minute, second);
            } else if (iM11144V % 1000000 == 0) {
                jSONWriter.mo10336z1(year, monthValue, dayOfMonth, hour, minute, second, iM11144V / 1000000, totalSeconds, false);
            } else {
                jSONWriter.mo10250U1(zonedDateTimeOfInstant.toLocalDateTime());
            }
        }

        @Override // p1035w1.InterfaceC41010o2
        /* renamed from: m */
        public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
            if (obj == null) {
                jSONWriter.mo10277g2();
                return;
            }
            Date date = (Date) obj;
            if (m11144V(obj) == 0) {
                jSONWriter.mo10252W1(date.getTime());
                return;
            }
            try {
                jSONWriter.mo10250U1(C4245f0.m11147a(this.f8859p.invoke(obj, null)));
            } catch (IllegalAccessException | InvocationTargetException e11) {
                throw new JSONException("localDateTime error", e11);
            }
        }

        public f(Class cls, String str) {
            super(str);
            try {
                this.f8858o = cls.getMethod("getNanos", null);
                this.f8859p = cls.getMethod("toLocalDateTime", null);
            } catch (NoSuchMethodException e11) {
                throw new JSONException("illegal stat", e11);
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
    public static InterfaceC41010o2 m11134a(Class cls) {
        return new a(cls);
    }

    /* renamed from: b */
    public static InterfaceC4144u3 m11135b(Class cls, String str, Locale locale) {
        return new b(cls, str, locale);
    }

    /* renamed from: c */
    public static InterfaceC4144u3 m11136c(Class cls, String str, Locale locale) {
        return new c(cls, str, locale);
    }

    /* renamed from: d */
    public static InterfaceC41010o2 m11137d(String str) {
        return str == null ? d.f8854o : new d(str);
    }

    /* renamed from: e */
    public static InterfaceC4144u3 m11138e(Class cls, String str, Locale locale) {
        return new e(cls, str, locale);
    }

    /* renamed from: f */
    public static InterfaceC41010o2 m11139f(Class cls, String str) {
        return new f(cls, str);
    }

    /* renamed from: g */
    public static boolean m11140g(Class cls) {
        Class cls2 = f8846a;
        if (cls2 != null) {
            return cls2.isAssignableFrom(cls);
        }
        for (Class<?> cls3 : cls.getInterfaces()) {
            if (cls3.getName().equals("java.sql.Clob")) {
                if (f8846a == null) {
                    f8846a = cls3;
                }
                return true;
            }
        }
        String name = cls.getName();
        if (!name.equals("java.sql.NClob")) {
            if (!name.equals("java.sql.Clob")) {
                if ((name.startsWith("oracle.sql.") || name.startsWith("oracle.jdbc.") || name.startsWith("org.h2.jdbc.") || name.startsWith("com.mysql.cj.jdbc.") || name.startsWith("org.mariadb.jdbc.") || name.startsWith("org.postgresql.jdbc.")) && f8846a == null && !f8847b) {
                    try {
                        f8846a = Clob.class;
                    } catch (Throwable unused) {
                        f8847b = true;
                    }
                }
                Class cls4 = f8846a;
                if (cls4 != null) {
                    return cls4.isAssignableFrom(cls);
                }
                return false;
            }
            if (f8846a == null) {
                f8846a = cls;
            }
        }
        return true;
    }
}
