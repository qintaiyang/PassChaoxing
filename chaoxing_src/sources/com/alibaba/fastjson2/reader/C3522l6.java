package com.alibaba.fastjson2.reader;

import androidx.core.app.NotificationManagerCompat;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.util.Collection;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import p408z0.AbstractC7864b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.l6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3522l6 extends AbstractC7864b implements InterfaceC3618u3 {

    /* renamed from: o */
    public static final C3522l6 f6639o = new C3522l6(null, null);

    /* renamed from: V */
    public static C3522l6 m7617V(String str, Locale locale) {
        return str == null ? f6639o : new C3522l6(str, locale);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0156  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m7618W(JSONReader jSONReader) throws NumberFormatException {
        long jMo6890z2;
        JSONReader jSONReader2;
        long jM6784T2;
        ZonedDateTime zonedDateTimeMo6836j3;
        LocalDateTime localDateTimeOf;
        long j9;
        int i9;
        if (this.f24521h) {
            String strMo6819e3 = jSONReader.mo6819e3();
            try {
                return new SimpleDateFormat(this.f24515b).parse(strMo6819e3);
            } catch (ParseException e10) {
                throw new JSONException(jSONReader.mo6765K0("parse error : " + strMo6819e3), e10);
            }
        }
        if (jSONReader.mo6828h1()) {
            return null;
        }
        boolean z9 = this.f24516c;
        if ((z9 || z9) && jSONReader.mo6800Z0()) {
            jMo6890z2 = jSONReader.mo6890z2();
            if (this.f24516c) {
                jMo6890z2 *= 1000;
            }
        } else if (this.f24515b != null) {
            if (this.f24523j) {
                long jM6784T22 = jSONReader.m6814d1() ? jSONReader.m6784T2() : jSONReader.mo6781S2();
                if (jM6784T22 != 0 || !jSONReader.wasNull()) {
                    return new Date(jM6784T22);
                }
                zonedDateTimeMo6836j3 = jSONReader.mo6836j3();
            } else {
                DateTimeFormatter dateTimeFormatterM25935U = m25935U(jSONReader.m6887y0());
                if (dateTimeFormatterM25935U != null) {
                    String strMo6819e32 = jSONReader.mo6819e3();
                    if (strMo6819e32.isEmpty() || "null".equals(strMo6819e32)) {
                        return null;
                    }
                    if (this.f24520g) {
                        localDateTimeOf = LocalDateTime.parse(strMo6819e32, dateTimeFormatterM25935U);
                    } else if (this.f24519f) {
                        localDateTimeOf = LocalDateTime.of(LocalDate.parse(strMo6819e32, dateTimeFormatterM25935U), LocalTime.MIN);
                    } else {
                        TemporalAccessor temporalAccessor = dateTimeFormatterM25935U.parse(strMo6819e32);
                        localDateTimeOf = LocalDateTime.of(LocalDate.of(temporalAccessor.get(ChronoField.YEAR), temporalAccessor.get(ChronoField.MONTH_OF_YEAR), 1), LocalTime.MIN);
                    }
                    zonedDateTimeMo6836j3 = localDateTimeOf.atZone(jSONReader.m6871t0().m6911s());
                } else {
                    zonedDateTimeMo6836j3 = jSONReader.mo6836j3();
                }
            }
            if (zonedDateTimeMo6836j3 == null) {
                return null;
            }
            long epochSecond = zonedDateTimeMo6836j3.toEpochSecond();
            int nano = zonedDateTimeMo6836j3.toLocalTime().getNano();
            if (epochSecond >= 0 || nano <= 0) {
                j9 = epochSecond * 1000;
                i9 = nano / 1000000;
            } else {
                j9 = (epochSecond + 1) * 1000;
                i9 = (nano / 1000000) + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
            }
            jMo6890z2 = j9 + i9;
        } else {
            if (jSONReader.m6820f1()) {
                jSONReader2 = jSONReader;
                if (jSONReader2.mo6849n1('\"', 'v', 'a', 'l', '\"')) {
                    jSONReader2.mo6837k1(':');
                    jM6784T2 = jSONReader2.mo6890z2();
                    jSONReader2.mo6837k1('}');
                    jSONReader2.m6843l3(false);
                }
                if (jM6784T2 != 0 && jSONReader2.wasNull()) {
                    return null;
                }
                jMo6890z2 = !this.f24516c ? jM6784T2 * 1000 : jM6784T2;
            } else {
                jSONReader2 = jSONReader;
            }
            jM6784T2 = jSONReader2.m6784T2();
            if (jM6784T2 != 0) {
            }
            if (!this.f24516c) {
            }
        }
        return new Date(jMo6890z2);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC3618u3
    /* renamed from: f */
    public Class mo6471f() {
        return Date.class;
    }

    public C3522l6(String str, Locale locale) {
        super(str, locale);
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
        if (jSONReader.mo6778R0()) {
            long jMo6890z2 = jSONReader.mo6890z2();
            if (this.f24516c) {
                jMo6890z2 *= 1000;
            }
            return new Date(jMo6890z2);
        }
        if (jSONReader.mo6875u2()) {
            return null;
        }
        return m7618W(jSONReader);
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
            long jMo6890z2 = jSONReader.mo6890z2();
            if (this.f24516c) {
                jMo6890z2 *= 1000;
            }
            return new Date(jMo6890z2);
        }
        if (jSONReader.mo6875u2()) {
            return null;
        }
        return m7618W(jSONReader);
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
