package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.C3522l6;
import com.alibaba.fastjson2.reader.InterfaceC3618u3;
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
import p379w1.AbstractC7494e;
import p379w1.C7470b2;
import p379w1.InterfaceC7577o2;
import p408z0.AbstractC7864b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.util.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3715d0 {

    /* renamed from: a */
    public static Class f7119a;

    /* renamed from: b */
    public static volatile boolean f7120b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.d0$a */
    public static class a implements InterfaceC7577o2 {

        /* renamed from: b */
        public final Class f7121b;

        /* renamed from: c */
        public final Method f7122c;

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) throws IOException {
            try {
                jSONWriter.m7019o2((Reader) this.f7122c.invoke(obj, null));
            } catch (Throwable th) {
                throw new JSONException("invoke method getCharacterStream error", th);
            }
        }

        public a(Class cls) {
            if (C3715d0.f7119a == null && !C3715d0.f7120b) {
                try {
                    C3715d0.f7119a = Clob.class;
                } catch (Throwable unused) {
                    C3715d0.f7120b = true;
                }
            }
            Class cls2 = C3715d0.f7119a;
            if (cls2 != null) {
                this.f7121b = cls;
                try {
                    this.f7122c = cls2.getMethod("getCharacterStream", null);
                    return;
                } catch (Throwable th) {
                    throw new JSONException("getMethod getCharacterStream error", th);
                }
            }
            throw new JSONException("class java.sql.Clob not found");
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
        /* renamed from: m */
        public /* synthetic */ void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24956o(this, jSONWriter, obj, obj2, type, j9);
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
    /* renamed from: com.alibaba.fastjson2.util.d0$b */
    public static class b extends C3522l6 {

        /* renamed from: p */
        public final Constructor f7123p;

        /* renamed from: q */
        public final Method f7124q;

        /* renamed from: X */
        public Object m7859X(long j9) {
            try {
                return this.f7123p.newInstance(Long.valueOf(j9));
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
                throw new JSONException("create java.sql.Date error", e10);
            }
        }

        public b(Class cls, String str, Locale locale) {
            super(str, locale);
            try {
                this.f7123p = cls.getConstructor(Long.TYPE);
                this.f7124q = cls.getMethod("valueOf", a1.f.a());
            } catch (NoSuchMethodException e10) {
                throw new IllegalStateException("illegal stat", e10);
            }
        }

        @Override // com.alibaba.fastjson2.reader.C3522l6, com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: K */
        public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
            return mo6470e(jSONReader, type, obj, j9);
        }

        @Override // com.alibaba.fastjson2.reader.C3522l6, com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: e */
        public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) throws NumberFormatException {
            Instant instant;
            if (jSONReader.mo6778R0()) {
                long jMo6890z2 = jSONReader.mo6890z2();
                if (this.f24516c) {
                    jMo6890z2 *= 1000;
                }
                return m7859X(jMo6890z2);
            }
            if (jSONReader.mo6875u2()) {
                return null;
            }
            if (this.f24516c && jSONReader.mo6800Z0()) {
                return m7859X(Long.parseLong(jSONReader.mo6819e3()) * 1000);
            }
            if (this.f24515b != null && !this.f24518e && !this.f24517d) {
                String strMo6819e3 = jSONReader.mo6819e3();
                if (strMo6819e3.isEmpty()) {
                    return null;
                }
                DateTimeFormatter dateTimeFormatterM25934T = m25934T();
                if (this.f24515b != null && !this.f24520g) {
                    instant = LocalDateTime.of(LocalDate.parse(strMo6819e3, dateTimeFormatterM25934T), LocalTime.MIN).atZone(jSONReader.m6871t0().m6911s()).toInstant();
                } else {
                    instant = LocalDateTime.parse(strMo6819e3, dateTimeFormatterM25934T).atZone(jSONReader.m6871t0().m6911s()).toInstant();
                }
                return m7859X(instant.toEpochMilli());
            }
            LocalDateTime localDateTimeMo6756F2 = jSONReader.mo6756F2();
            if (localDateTimeMo6756F2 != null) {
                try {
                    return this.f7124q.invoke(null, localDateTimeMo6756F2.toLocalDate());
                } catch (IllegalAccessException | InvocationTargetException e10) {
                    throw new JSONException(jSONReader.mo6765K0("invoke method java.sql.Date.valueOf error"), e10);
                }
            }
            if (jSONReader.wasNull()) {
                return null;
            }
            return m7859X(jSONReader.m6784T2());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.d0$c */
    public static class c extends C3522l6 {

        /* renamed from: p */
        public final Constructor f7125p;

        /* renamed from: q */
        public final Method f7126q;

        /* renamed from: X */
        public Object m7860X(long j9) {
            try {
                return this.f7125p.newInstance(Long.valueOf(j9));
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
                throw new JSONException("create java.sql.Timestamp error", e10);
            }
        }

        public c(Class cls, String str, Locale locale) {
            super(str, locale);
            try {
                this.f7125p = cls.getConstructor(Long.TYPE);
                this.f7126q = cls.getMethod("valueOf", String.class);
            } catch (NoSuchMethodException e10) {
                throw new IllegalStateException("illegal stat", e10);
            }
        }

        @Override // com.alibaba.fastjson2.reader.C3522l6, com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: K */
        public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
            return mo6470e(jSONReader, type, obj, j9);
        }

        @Override // com.alibaba.fastjson2.reader.C3522l6, com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: e */
        public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) throws NumberFormatException {
            ZonedDateTime zonedDateTimeMo6836j3;
            LocalDateTime localDateTimeOf;
            if (jSONReader.mo6778R0()) {
                long jMo6890z2 = jSONReader.mo6890z2();
                if (this.f24516c) {
                    jMo6890z2 *= 1000;
                }
                return m7860X(jMo6890z2);
            }
            if (jSONReader.mo6875u2()) {
                return null;
            }
            if (!this.f24518e && !this.f24517d) {
                if (this.f24516c) {
                    return m7860X(jSONReader.mo6888y2().longValue() * 1000);
                }
                if (this.f24515b != null) {
                    DateTimeFormatter dateTimeFormatterM25935U = m25935U(jSONReader.m6887y0());
                    if (dateTimeFormatterM25935U != null) {
                        String strMo6819e3 = jSONReader.mo6819e3();
                        if (strMo6819e3.isEmpty()) {
                            return null;
                        }
                        if (!this.f24520g) {
                            localDateTimeOf = LocalDateTime.of(LocalDate.parse(strMo6819e3, dateTimeFormatterM25935U), LocalTime.MIN);
                        } else {
                            localDateTimeOf = !this.f24519f ? LocalDateTime.of(LocalDate.of(1970, 1, 1), LocalTime.parse(strMo6819e3, dateTimeFormatterM25935U)) : LocalDateTime.parse(strMo6819e3, dateTimeFormatterM25935U);
                        }
                        zonedDateTimeMo6836j3 = localDateTimeOf.atZone(jSONReader.m6871t0().m6911s());
                    } else {
                        zonedDateTimeMo6836j3 = jSONReader.mo6836j3();
                    }
                    return m7860X(zonedDateTimeMo6836j3.toInstant().toEpochMilli());
                }
                String strMo6819e32 = jSONReader.mo6819e3();
                if (!"0000-00-00".equals(strMo6819e32) && !"0000-00-00 00:00:00".equals(strMo6819e32)) {
                    if (strMo6819e32.isEmpty() || "null".equals(strMo6819e32)) {
                        return null;
                    }
                    try {
                        return this.f7126q.invoke(null, strMo6819e32);
                    } catch (IllegalAccessException | InvocationTargetException e10) {
                        throw new JSONException(jSONReader.mo6765K0("invoke java.sql.Time.valueOf error"), e10);
                    }
                }
                return m7860X(0L);
            }
            return m7860X(jSONReader.m6784T2());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.d0$d */
    public static class d extends AbstractC7864b implements InterfaceC7577o2 {

        /* renamed from: o */
        public static d f7127o = new d(null);

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            String strM7074h;
            if (obj == null) {
                jSONWriter.mo6995g2();
                return;
            }
            JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
            if (this.f24516c || c3313aM6983c0.m7090x()) {
                jSONWriter.mo6964Q1(((Date) obj).getTime() / 1000);
                return;
            }
            if (this.f24517d || c3313aM6983c0.m7089w()) {
                jSONWriter.mo6964Q1(((Date) obj).getTime());
                return;
            }
            if (this.f24518e || c3313aM6983c0.m7088v()) {
                ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(((Date) obj).getTime()), c3313aM6983c0.m7085s());
                jSONWriter.mo7054z1(zonedDateTimeOfInstant.getYear(), zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), 0, zonedDateTimeOfInstant.getOffset().getTotalSeconds(), true);
                return;
            }
            String str = this.f24515b;
            DateTimeFormatter dateTimeFormatterM25934T = (str == null || str.contains("dd")) ? null : m25934T();
            if (dateTimeFormatterM25934T == null && (strM7074h = c3313aM6983c0.m7074h()) != null && !strM7074h.contains("dd")) {
                dateTimeFormatterM25934T = c3313aM6983c0.m7075i();
            }
            if (dateTimeFormatterM25934T == null) {
                jSONWriter.mo7023p2(obj.toString());
            } else {
                jSONWriter.mo7023p2(dateTimeFormatterM25934T.format(ZonedDateTime.ofInstant(Instant.ofEpochMilli(((Date) obj).getTime()), c3313aM6983c0.m7085s())));
            }
        }

        public d(String str) {
            super(str);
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
        /* renamed from: m */
        public /* synthetic */ void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            C7470b2.m24956o(this, jSONWriter, obj, obj2, type, j9);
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
    /* renamed from: com.alibaba.fastjson2.util.d0$e */
    public static class e extends C3522l6 {

        /* renamed from: p */
        public final Constructor f7128p;

        /* renamed from: q */
        public final Method f7129q;

        /* renamed from: r */
        public final Method f7130r;

        /* renamed from: X */
        public Object m7861X(long j9, int i9) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            try {
                Object objNewInstance = this.f7128p.newInstance(Long.valueOf(j9));
                if (i9 == 0) {
                    return objNewInstance;
                }
                this.f7129q.invoke(objNewInstance, Integer.valueOf(i9));
                return objNewInstance;
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e10) {
                throw new JSONException("create java.sql.Timestamp error", e10);
            }
        }

        public e(Class cls, String str, Locale locale) {
            super(str, locale);
            try {
                this.f7128p = cls.getConstructor(Long.TYPE);
                this.f7129q = cls.getMethod("setNanos", Integer.TYPE);
                this.f7130r = cls.getMethod("valueOf", a1.g.a());
            } catch (NoSuchMethodException e10) {
                throw new IllegalStateException("illegal stat", e10);
            }
        }

        @Override // com.alibaba.fastjson2.reader.C3522l6, com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: K */
        public Object mo6463K(JSONReader jSONReader, Type type, Object obj, long j9) {
            if (jSONReader.mo6778R0()) {
                long jMo6890z2 = jSONReader.mo6890z2();
                if (this.f24516c) {
                    jMo6890z2 *= 1000;
                }
                return m7861X(jMo6890z2, 0);
            }
            if (jSONReader.mo6875u2()) {
                return null;
            }
            return mo6470e(jSONReader, type, obj, j9);
        }

        @Override // com.alibaba.fastjson2.reader.C3522l6, com.alibaba.fastjson2.reader.InterfaceC3618u3
        /* renamed from: e */
        public Object mo6470e(JSONReader jSONReader, Type type, Object obj, long j9) throws NumberFormatException {
            Instant instant;
            if (jSONReader.mo6778R0()) {
                long jMo6890z2 = jSONReader.mo6890z2();
                if (this.f24516c) {
                    jMo6890z2 *= 1000;
                }
                return m7861X(jMo6890z2, 0);
            }
            if (jSONReader.mo6875u2()) {
                return null;
            }
            if (this.f24515b != null && !this.f24518e && !this.f24517d) {
                String strMo6819e3 = jSONReader.mo6819e3();
                if (strMo6819e3.isEmpty()) {
                    return null;
                }
                DateTimeFormatter dateTimeFormatterM25934T = m25934T();
                if (!this.f24520g) {
                    instant = LocalDateTime.of(LocalDate.parse(strMo6819e3, dateTimeFormatterM25934T), LocalTime.MIN).atZone(jSONReader.m6871t0().m6911s()).toInstant();
                } else {
                    instant = LocalDateTime.parse(strMo6819e3, dateTimeFormatterM25934T).atZone(jSONReader.m6871t0().m6911s()).toInstant();
                }
                return m7861X(instant.toEpochMilli(), instant.getNano());
            }
            LocalDateTime localDateTimeMo6756F2 = jSONReader.mo6756F2();
            if (localDateTimeMo6756F2 != null) {
                try {
                    return this.f7130r.invoke(null, localDateTimeMo6756F2);
                } catch (IllegalAccessException | InvocationTargetException e10) {
                    throw new JSONException("invoke java.sql.Timestamp.valueOf error", e10);
                }
            }
            if (jSONReader.wasNull()) {
                return null;
            }
            return m7861X(jSONReader.m6784T2(), 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.fastjson2.util.d0$f */
    public static class f extends AbstractC7864b implements InterfaceC7577o2 {

        /* renamed from: o */
        public final Method f7131o;

        /* renamed from: p */
        public final Method f7132p;

        /* renamed from: V */
        public final int m7862V(Object obj) {
            try {
                return ((Integer) this.f7131o.invoke(obj, null)).intValue();
            } catch (IllegalAccessException | InvocationTargetException e10) {
                throw new JSONException("getNanos error", e10);
            }
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: c */
        public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            if (obj == null) {
                jSONWriter.mo6995g2();
                return;
            }
            JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
            Date date = (Date) obj;
            if (this.f24516c || c3313aM6983c0.m7090x()) {
                jSONWriter.mo6964Q1(date.getTime() / 1000);
                return;
            }
            ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(date.toInstant(), c3313aM6983c0.m7085s());
            int totalSeconds = zonedDateTimeOfInstant.getOffset().getTotalSeconds();
            if ((this.f24518e || c3313aM6983c0.m7088v()) && zonedDateTimeOfInstant.getNano() % 1000000 == 0) {
                jSONWriter.mo7054z1(zonedDateTimeOfInstant.getYear(), zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), zonedDateTimeOfInstant.getNano() / 1000000, totalSeconds, true);
                return;
            }
            DateTimeFormatter dateTimeFormatterM25934T = m25934T();
            if (dateTimeFormatterM25934T == null) {
                dateTimeFormatterM25934T = c3313aM6983c0.m7075i();
            }
            if (dateTimeFormatterM25934T != null) {
                jSONWriter.mo7023p2(dateTimeFormatterM25934T.format(zonedDateTimeOfInstant));
                return;
            }
            if (this.f24517d || c3313aM6983c0.m7089w()) {
                jSONWriter.mo6964Q1(date.getTime());
                return;
            }
            int iM7862V = m7862V(date);
            if (iM7862V == 0) {
                jSONWriter.mo6964Q1(date.getTime());
                return;
            }
            int year = zonedDateTimeOfInstant.getYear();
            int monthValue = zonedDateTimeOfInstant.getMonthValue();
            int dayOfMonth = zonedDateTimeOfInstant.getDayOfMonth();
            int hour = zonedDateTimeOfInstant.getHour();
            int minute = zonedDateTimeOfInstant.getMinute();
            int second = zonedDateTimeOfInstant.getSecond();
            if (iM7862V == 0) {
                jSONWriter.mo7051y1(year, monthValue, dayOfMonth, hour, minute, second);
            } else if (iM7862V % 1000000 == 0) {
                jSONWriter.mo7054z1(year, monthValue, dayOfMonth, hour, minute, second, iM7862V / 1000000, totalSeconds, false);
            } else {
                jSONWriter.mo6968U1(zonedDateTimeOfInstant.toLocalDateTime());
            }
        }

        @Override // p379w1.InterfaceC7577o2
        /* renamed from: m */
        public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
            if (obj == null) {
                jSONWriter.mo6995g2();
                return;
            }
            Date date = (Date) obj;
            if (m7862V(obj) == 0) {
                jSONWriter.mo6970W1(date.getTime());
                return;
            }
            try {
                jSONWriter.mo6968U1(C3719f0.m7865a(this.f7132p.invoke(obj, null)));
            } catch (IllegalAccessException | InvocationTargetException e10) {
                throw new JSONException("localDateTime error", e10);
            }
        }

        public f(Class cls, String str) {
            super(str);
            try {
                this.f7131o = cls.getMethod("getNanos", null);
                this.f7132p = cls.getMethod("toLocalDateTime", null);
            } catch (NoSuchMethodException e10) {
                throw new JSONException("illegal stat", e10);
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
    public static InterfaceC7577o2 m7852a(Class cls) {
        return new a(cls);
    }

    /* renamed from: b */
    public static InterfaceC3618u3 m7853b(Class cls, String str, Locale locale) {
        return new b(cls, str, locale);
    }

    /* renamed from: c */
    public static InterfaceC3618u3 m7854c(Class cls, String str, Locale locale) {
        return new c(cls, str, locale);
    }

    /* renamed from: d */
    public static InterfaceC7577o2 m7855d(String str) {
        return str == null ? d.f7127o : new d(str);
    }

    /* renamed from: e */
    public static InterfaceC3618u3 m7856e(Class cls, String str, Locale locale) {
        return new e(cls, str, locale);
    }

    /* renamed from: f */
    public static InterfaceC7577o2 m7857f(Class cls, String str) {
        return new f(cls, str);
    }

    /* renamed from: g */
    public static boolean m7858g(Class cls) {
        Class cls2 = f7119a;
        if (cls2 != null) {
            return cls2.isAssignableFrom(cls);
        }
        for (Class<?> cls3 : cls.getInterfaces()) {
            if (cls3.getName().equals("java.sql.Clob")) {
                if (f7119a == null) {
                    f7119a = cls3;
                }
                return true;
            }
        }
        String name = cls.getName();
        if (!name.equals("java.sql.NClob")) {
            if (!name.equals("java.sql.Clob")) {
                if ((name.startsWith("oracle.sql.") || name.startsWith("oracle.jdbc.") || name.startsWith("org.h2.jdbc.") || name.startsWith("com.mysql.cj.jdbc.") || name.startsWith("org.mariadb.jdbc.") || name.startsWith("org.postgresql.jdbc.")) && f7119a == null && !f7120b) {
                    try {
                        f7119a = Clob.class;
                    } catch (Throwable unused) {
                        f7120b = true;
                    }
                }
                Class cls4 = f7119a;
                if (cls4 != null) {
                    return cls4.isAssignableFrom(cls);
                }
                return false;
            }
            if (f7119a == null) {
                f7119a = cls;
            }
        }
        return true;
    }
}
