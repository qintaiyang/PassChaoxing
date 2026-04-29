package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3853d;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C4272t;
import com.alibaba.fastjson2.util.C4281z;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.c1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC3939c1<T> extends AbstractC4030k<T> {

    /* renamed from: A */
    public final boolean f8016A;

    /* renamed from: B */
    public final boolean f8017B;

    /* renamed from: C */
    public final boolean f8018C;

    /* renamed from: u */
    public DateTimeFormatter f8019u;

    /* renamed from: v */
    public InterfaceC4144u3 f8020v;

    /* renamed from: w */
    public final boolean f8021w;

    /* renamed from: x */
    public final boolean f8022x;

    /* renamed from: y */
    public final boolean f8023y;

    /* renamed from: z */
    public final boolean f8024z;

    /* renamed from: M */
    public abstract void mo10709M(T t11, Date date);

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: A */
    public InterfaceC4144u3 mo10707A(JSONReader.C3837b c3837b) {
        if (this.f8020v == null) {
            this.f8020v = this.f8274f == null ? C4048l6.f8366o : new C4048l6(this.f8274f, this.f8278j);
        }
        return this.f8020v;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: B */
    public InterfaceC4144u3 mo10708B(JSONReader jSONReader) {
        if (this.f8020v == null) {
            this.f8020v = this.f8274f == null ? C4048l6.f8366o : new C4048l6(this.f8274f, this.f8278j);
        }
        return this.f8020v;
    }

    /* renamed from: N */
    public DateTimeFormatter m10710N(Locale locale) {
        DateTimeFormatter dateTimeFormatter = this.f8019u;
        if (dateTimeFormatter != null && locale == null) {
            return dateTimeFormatter;
        }
        String strReplaceAll = this.f8274f.replaceAll("aa", "a");
        if (locale != null && locale != Locale.getDefault()) {
            return DateTimeFormatter.ofPattern(strReplaceAll, locale);
        }
        Locale locale2 = this.f8278j;
        if (locale2 != null) {
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(strReplaceAll, locale2);
            this.f8019u = dateTimeFormatterOfPattern;
            return dateTimeFormatterOfPattern;
        }
        DateTimeFormatter dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern(strReplaceAll);
        this.f8019u = dateTimeFormatterOfPattern2;
        return dateTimeFormatterOfPattern2;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: h */
    public void mo10690h(T t11, long j11) {
        mo10709M(t11, new Date(j11));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: i */
    public void mo10691i(T t11, Object obj) throws NumberFormatException {
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                mo10709M(t11, null);
                return;
            }
            if ((this.f8274f == null || this.f8023y || this.f8024z) && C4281z.m11265k(str)) {
                long j11 = Long.parseLong(str);
                if (this.f8023y) {
                    j11 *= 1000;
                }
                obj = new Date(j11);
            } else {
                obj = C3853d.m10491j0(C3853d.m10462Z0(str), Date.class, this.f8274f, new JSONReader.Feature[0]);
            }
        }
        mo10709M(t11, (Date) obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC3939c1(String str, Type type, Class cls, int i11, long j11, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, Field field) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        super(str, type, cls, i11, j11, str2, locale, obj, jSONSchema, method, field);
        this.f8021w = "yyyyMMddHHmmssSSSZ".equals(str2);
        this.f8018C = "yyyy-MM-dd HH:mm:ss".equals(str2);
        boolean z16 = false;
        if (str2 != null) {
            z12 = true;
            switch (str2) {
                case "millis":
                    z11 = false;
                    z13 = false;
                    z14 = false;
                    break;
                case "unixtime":
                    z16 = true;
                    z11 = false;
                    z12 = false;
                    z13 = false;
                    z14 = false;
                    break;
                case "iso8601":
                    z11 = true;
                    z12 = false;
                    z13 = false;
                    z14 = false;
                    break;
                default:
                    if (str2.indexOf(100) != -1) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (str2.indexOf(72) == -1 && str2.indexOf(104) == -1 && str2.indexOf(75) == -1 && str2.indexOf(107) == -1) {
                        z12 = false;
                    }
                    z13 = z15;
                    z14 = z12;
                    z11 = false;
                    z12 = false;
                    break;
            }
        } else {
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        this.f8023y = z16;
        this.f8024z = z12;
        this.f8022x = z11;
        this.f8016A = z13;
        this.f8017B = z14;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: H */
    public Object mo10687H(JSONReader jSONReader) throws NumberFormatException {
        long jM10066T2;
        if (jSONReader.mo10060R0()) {
            long jMo10172z2 = jSONReader.mo10172z2();
            if (this.f8023y) {
                jMo10172z2 *= 1000;
            }
            return new Date(jMo10172z2);
        }
        if (jSONReader.mo10070V0()) {
            jSONReader.mo10069U2();
            return null;
        }
        if (this.f8021w) {
            String strMo10101e3 = jSONReader.mo10101e3();
            try {
                return new SimpleDateFormat(this.f8274f).parse(strMo10101e3);
            } catch (ParseException e11) {
                throw new JSONException(jSONReader.mo10047K0("parse error : " + strMo10101e3), e11);
            }
        }
        if (this.f8022x) {
            return new Date(jSONReader.mo10118j3().toInstant().toEpochMilli());
        }
        if (this.f8018C) {
            if ((jSONReader.m10138p0(this.f8273e) & JSONReader.Feature.SupportSmartMatch.mask) != 0 && jSONReader.mo10082Z0()) {
                jM10066T2 = jSONReader.m10066T2();
            } else {
                jM10066T2 = jSONReader.mo10063S2();
            }
        } else if (this.f8274f != null) {
            String strMo10101e32 = jSONReader.mo10101e3();
            if ((this.f8023y || this.f8024z) && C4281z.m11265k(strMo10101e32)) {
                long j11 = Long.parseLong(strMo10101e32);
                if (this.f8023y) {
                    j11 *= 1000;
                }
                jM10066T2 = j11;
            } else {
                DateTimeFormatter dateTimeFormatterM10710N = m10710N(jSONReader.m10169y0());
                jM10066T2 = (!this.f8017B ? LocalDateTime.of(LocalDate.parse(strMo10101e32, dateTimeFormatterM10710N), LocalTime.MIN) : LocalDateTime.parse(strMo10101e32, dateTimeFormatterM10710N)).atZone(jSONReader.m10153t0().m10193s()).toInstant().toEpochMilli();
            }
        } else {
            jM10066T2 = jSONReader.m10066T2();
        }
        return new Date(jM10066T2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC4030k
    /* renamed from: I */
    public void mo10688I(JSONReader jSONReader, T t11) throws NumberFormatException, ParseException {
        Date date;
        long epochMilli;
        LocalDateTime localDateTime;
        if (jSONReader.mo10060R0() && (this.f8274f == null || this.f8023y || this.f8024z)) {
            long jMo10172z2 = jSONReader.mo10172z2();
            if (this.f8023y) {
                jMo10172z2 *= 1000;
            }
            date = new Date(jMo10172z2);
        } else {
            if (jSONReader.mo10070V0()) {
                jSONReader.mo10069U2();
            } else if (this.f8021w) {
                String strMo10101e3 = jSONReader.mo10101e3();
                try {
                    date = new SimpleDateFormat(this.f8274f).parse(strMo10101e3);
                } catch (ParseException e11) {
                    throw new JSONException(jSONReader.mo10047K0("parse error : " + strMo10101e3), e11);
                }
            } else if (this.f8274f != null) {
                String strMo10101e32 = jSONReader.mo10101e3();
                if (!strMo10101e32.isEmpty() && !"null".equals(strMo10101e32)) {
                    if ((this.f8023y || this.f8024z) && C4281z.m11265k(strMo10101e32)) {
                        epochMilli = Long.parseLong(strMo10101e32);
                        if (this.f8023y) {
                            epochMilli *= 1000;
                        }
                    } else {
                        DateTimeFormatter dateTimeFormatterM10710N = m10710N(jSONReader.m10153t0().m10185k());
                        if (!this.f8017B) {
                            localDateTime = LocalDateTime.of(LocalDate.parse(strMo10101e32, dateTimeFormatterM10710N), LocalTime.MIN);
                        } else {
                            try {
                                localDateTime = LocalDateTime.parse(strMo10101e32, dateTimeFormatterM10710N);
                            } catch (DateTimeParseException e12) {
                                if (jSONReader.m10099e1(this.f8273e)) {
                                    localDateTime = C4272t.m11230t(strMo10101e32).toLocalDateTime();
                                } else {
                                    throw e12;
                                }
                            }
                        }
                        epochMilli = localDateTime.atZone(jSONReader.m10153t0().m10193s()).toInstant().toEpochMilli();
                    }
                    date = new Date(epochMilli);
                }
            } else if (!jSONReader.mo10110h1()) {
                date = new Date(jSONReader.m10066T2());
            }
            date = null;
        }
        mo10709M(t11, date);
    }
}
