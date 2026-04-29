package com.alibaba.fastjson2.reader;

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
import kotlin.text.C36700v0;
import p1141z0.AbstractC41820b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.l6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4048l6 extends AbstractC41820b implements InterfaceC4144u3 {

    /* renamed from: o */
    public static final C4048l6 f8366o = new C4048l6(null, null);

    /* renamed from: V */
    public static C4048l6 m10899V(String str, Locale locale) {
        return str == null ? f8366o : new C4048l6(str, locale);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0156  */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m10900W(JSONReader jSONReader) throws NumberFormatException {
        long jMo10172z2;
        JSONReader jSONReader2;
        long jM10066T2;
        ZonedDateTime zonedDateTimeMo10118j3;
        LocalDateTime localDateTimeOf;
        long j11;
        int i11;
        if (this.f151781h) {
            String strMo10101e3 = jSONReader.mo10101e3();
            try {
                return new SimpleDateFormat(this.f151775b).parse(strMo10101e3);
            } catch (ParseException e11) {
                throw new JSONException(jSONReader.mo10047K0("parse error : " + strMo10101e3), e11);
            }
        }
        if (jSONReader.mo10110h1()) {
            return null;
        }
        boolean z11 = this.f151776c;
        if ((z11 || z11) && jSONReader.mo10082Z0()) {
            jMo10172z2 = jSONReader.mo10172z2();
            if (this.f151776c) {
                jMo10172z2 *= 1000;
            }
        } else if (this.f151775b != null) {
            if (this.f151783j) {
                long jM10066T22 = jSONReader.m10096d1() ? jSONReader.m10066T2() : jSONReader.mo10063S2();
                if (jM10066T22 != 0 || !jSONReader.wasNull()) {
                    return new Date(jM10066T22);
                }
                zonedDateTimeMo10118j3 = jSONReader.mo10118j3();
            } else {
                DateTimeFormatter dateTimeFormatterM169106U = m169106U(jSONReader.m10169y0());
                if (dateTimeFormatterM169106U != null) {
                    String strMo10101e32 = jSONReader.mo10101e3();
                    if (strMo10101e32.isEmpty() || "null".equals(strMo10101e32)) {
                        return null;
                    }
                    if (this.f151780g) {
                        localDateTimeOf = LocalDateTime.parse(strMo10101e32, dateTimeFormatterM169106U);
                    } else if (this.f151779f) {
                        localDateTimeOf = LocalDateTime.of(LocalDate.parse(strMo10101e32, dateTimeFormatterM169106U), LocalTime.MIN);
                    } else {
                        TemporalAccessor temporalAccessor = dateTimeFormatterM169106U.parse(strMo10101e32);
                        localDateTimeOf = LocalDateTime.of(LocalDate.of(temporalAccessor.get(ChronoField.YEAR), temporalAccessor.get(ChronoField.MONTH_OF_YEAR), 1), LocalTime.MIN);
                    }
                    zonedDateTimeMo10118j3 = localDateTimeOf.atZone(jSONReader.m10153t0().m10193s());
                } else {
                    zonedDateTimeMo10118j3 = jSONReader.mo10118j3();
                }
            }
            if (zonedDateTimeMo10118j3 == null) {
                return null;
            }
            long epochSecond = zonedDateTimeMo10118j3.toEpochSecond();
            int nano = zonedDateTimeMo10118j3.toLocalTime().getNano();
            if (epochSecond >= 0 || nano <= 0) {
                j11 = epochSecond * 1000;
                i11 = nano / 1000000;
            } else {
                j11 = (epochSecond + 1) * 1000;
                i11 = (nano / 1000000) - 1000;
            }
            jMo10172z2 = j11 + i11;
        } else {
            if (jSONReader.m10102f1()) {
                jSONReader2 = jSONReader;
                if (jSONReader2.mo10131n1(C36700v0.f136558b, 'v', 'a', 'l', C36700v0.f136558b)) {
                    jSONReader2.mo10119k1(':');
                    jM10066T2 = jSONReader2.mo10172z2();
                    jSONReader2.mo10119k1('}');
                    jSONReader2.m10125l3(false);
                }
                if (jM10066T2 != 0 && jSONReader2.wasNull()) {
                    return null;
                }
                jMo10172z2 = !this.f151776c ? jM10066T2 * 1000 : jM10066T2;
            } else {
                jSONReader2 = jSONReader;
            }
            jM10066T2 = jSONReader2.m10066T2();
            if (jM10066T2 != 0) {
            }
            if (!this.f151776c) {
            }
        }
        return new Date(jMo10172z2);
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC4144u3
    /* renamed from: f */
    public Class mo9759f() {
        return Date.class;
    }

    public C4048l6(String str, Locale locale) {
        super(str, locale);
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
        if (jSONReader.mo10060R0()) {
            long jMo10172z2 = jSONReader.mo10172z2();
            if (this.f151776c) {
                jMo10172z2 *= 1000;
            }
            return new Date(jMo10172z2);
        }
        if (jSONReader.mo10157u2()) {
            return null;
        }
        return m10900W(jSONReader);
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
            long jMo10172z2 = jSONReader.mo10172z2();
            if (this.f151776c) {
                jMo10172z2 *= 1000;
            }
            return new Date(jMo10172z2);
        }
        if (jSONReader.mo10157u2()) {
            return null;
        }
        return m10900W(jSONReader);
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
