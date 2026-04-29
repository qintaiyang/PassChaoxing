package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.C3327d;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.schema.JSONSchema;
import com.alibaba.fastjson2.util.C3746t;
import com.alibaba.fastjson2.util.C3755z;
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
public abstract class AbstractC3413c1<T> extends AbstractC3504k<T> {

    /* renamed from: A */
    public final boolean f6289A;

    /* renamed from: B */
    public final boolean f6290B;

    /* renamed from: C */
    public final boolean f6291C;

    /* renamed from: u */
    public DateTimeFormatter f6292u;

    /* renamed from: v */
    public InterfaceC3618u3 f6293v;

    /* renamed from: w */
    public final boolean f6294w;

    /* renamed from: x */
    public final boolean f6295x;

    /* renamed from: y */
    public final boolean f6296y;

    /* renamed from: z */
    public final boolean f6297z;

    /* renamed from: M */
    public abstract void mo7427M(T t9, Date date);

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: A */
    public InterfaceC3618u3 mo7425A(JSONReader.C3311b c3311b) {
        if (this.f6293v == null) {
            this.f6293v = this.f6547f == null ? C3522l6.f6639o : new C3522l6(this.f6547f, this.f6551j);
        }
        return this.f6293v;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: B */
    public InterfaceC3618u3 mo7426B(JSONReader jSONReader) {
        if (this.f6293v == null) {
            this.f6293v = this.f6547f == null ? C3522l6.f6639o : new C3522l6(this.f6547f, this.f6551j);
        }
        return this.f6293v;
    }

    /* renamed from: N */
    public DateTimeFormatter m7428N(Locale locale) {
        DateTimeFormatter dateTimeFormatter = this.f6292u;
        if (dateTimeFormatter != null && locale == null) {
            return dateTimeFormatter;
        }
        String strReplaceAll = this.f6547f.replaceAll("aa", "a");
        if (locale != null && locale != Locale.getDefault()) {
            return DateTimeFormatter.ofPattern(strReplaceAll, locale);
        }
        Locale locale2 = this.f6551j;
        if (locale2 != null) {
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(strReplaceAll, locale2);
            this.f6292u = dateTimeFormatterOfPattern;
            return dateTimeFormatterOfPattern;
        }
        DateTimeFormatter dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern(strReplaceAll);
        this.f6292u = dateTimeFormatterOfPattern2;
        return dateTimeFormatterOfPattern2;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: h */
    public void mo7408h(T t9, long j9) {
        mo7427M(t9, new Date(j9));
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: i */
    public void mo7409i(T t9, Object obj) throws NumberFormatException {
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.isEmpty() || "null".equals(str)) {
                mo7427M(t9, null);
                return;
            }
            if ((this.f6547f == null || this.f6296y || this.f6297z) && C3755z.m7983k(str)) {
                long j9 = Long.parseLong(str);
                if (this.f6296y) {
                    j9 *= 1000;
                }
                obj = new Date(j9);
            } else {
                obj = C3327d.m7209j0(C3327d.m7180Z0(str), Date.class, this.f6547f, new JSONReader.Feature[0]);
            }
        }
        mo7427M(t9, (Date) obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC3413c1(String str, Type type, Class cls, int i9, long j9, String str2, Locale locale, Object obj, JSONSchema jSONSchema, Method method, Field field) {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        super(str, type, cls, i9, j9, str2, locale, obj, jSONSchema, method, field);
        this.f6294w = "yyyyMMddHHmmssSSSZ".equals(str2);
        this.f6291C = "yyyy-MM-dd HH:mm:ss".equals(str2);
        boolean z14 = false;
        if (str2 != null) {
            z10 = true;
            switch (str2) {
                case "millis":
                    z9 = false;
                    z11 = false;
                    z12 = false;
                    break;
                case "unixtime":
                    z14 = true;
                    z9 = false;
                    z10 = false;
                    z11 = false;
                    z12 = false;
                    break;
                case "iso8601":
                    z9 = true;
                    z10 = false;
                    z11 = false;
                    z12 = false;
                    break;
                default:
                    if (str2.indexOf(100) != -1) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (str2.indexOf(72) == -1 && str2.indexOf(104) == -1 && str2.indexOf(75) == -1 && str2.indexOf(107) == -1) {
                        z10 = false;
                    }
                    z11 = z13;
                    z12 = z10;
                    z9 = false;
                    z10 = false;
                    break;
            }
        } else {
            z9 = false;
            z10 = false;
            z11 = false;
            z12 = false;
        }
        this.f6296y = z14;
        this.f6297z = z10;
        this.f6295x = z9;
        this.f6289A = z11;
        this.f6290B = z12;
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: H */
    public Object mo7405H(JSONReader jSONReader) throws NumberFormatException {
        long jM6784T2;
        if (jSONReader.mo6778R0()) {
            long jMo6890z2 = jSONReader.mo6890z2();
            if (this.f6296y) {
                jMo6890z2 *= 1000;
            }
            return new Date(jMo6890z2);
        }
        if (jSONReader.mo6788V0()) {
            jSONReader.mo6787U2();
            return null;
        }
        if (this.f6294w) {
            String strMo6819e3 = jSONReader.mo6819e3();
            try {
                return new SimpleDateFormat(this.f6547f).parse(strMo6819e3);
            } catch (ParseException e10) {
                throw new JSONException(jSONReader.mo6765K0("parse error : " + strMo6819e3), e10);
            }
        }
        if (this.f6295x) {
            return new Date(jSONReader.mo6836j3().toInstant().toEpochMilli());
        }
        if (this.f6291C) {
            if ((jSONReader.m6856p0(this.f6546e) & JSONReader.Feature.SupportSmartMatch.mask) != 0 && jSONReader.mo6800Z0()) {
                jM6784T2 = jSONReader.m6784T2();
            } else {
                jM6784T2 = jSONReader.mo6781S2();
            }
        } else if (this.f6547f != null) {
            String strMo6819e32 = jSONReader.mo6819e3();
            if ((this.f6296y || this.f6297z) && C3755z.m7983k(strMo6819e32)) {
                long j9 = Long.parseLong(strMo6819e32);
                if (this.f6296y) {
                    j9 *= 1000;
                }
                jM6784T2 = j9;
            } else {
                DateTimeFormatter dateTimeFormatterM7428N = m7428N(jSONReader.m6887y0());
                jM6784T2 = (!this.f6290B ? LocalDateTime.of(LocalDate.parse(strMo6819e32, dateTimeFormatterM7428N), LocalTime.MIN) : LocalDateTime.parse(strMo6819e32, dateTimeFormatterM7428N)).atZone(jSONReader.m6871t0().m6911s()).toInstant().toEpochMilli();
            }
        } else {
            jM6784T2 = jSONReader.m6784T2();
        }
        return new Date(jM6784T2);
    }

    @Override // com.alibaba.fastjson2.reader.AbstractC3504k
    /* renamed from: I */
    public void mo7406I(JSONReader jSONReader, T t9) throws NumberFormatException, ParseException {
        Date date;
        long epochMilli;
        LocalDateTime localDateTime;
        if (jSONReader.mo6778R0() && (this.f6547f == null || this.f6296y || this.f6297z)) {
            long jMo6890z2 = jSONReader.mo6890z2();
            if (this.f6296y) {
                jMo6890z2 *= 1000;
            }
            date = new Date(jMo6890z2);
        } else {
            if (jSONReader.mo6788V0()) {
                jSONReader.mo6787U2();
            } else if (this.f6294w) {
                String strMo6819e3 = jSONReader.mo6819e3();
                try {
                    date = new SimpleDateFormat(this.f6547f).parse(strMo6819e3);
                } catch (ParseException e10) {
                    throw new JSONException(jSONReader.mo6765K0("parse error : " + strMo6819e3), e10);
                }
            } else if (this.f6547f != null) {
                String strMo6819e32 = jSONReader.mo6819e3();
                if (!strMo6819e32.isEmpty() && !"null".equals(strMo6819e32)) {
                    if ((this.f6296y || this.f6297z) && C3755z.m7983k(strMo6819e32)) {
                        epochMilli = Long.parseLong(strMo6819e32);
                        if (this.f6296y) {
                            epochMilli *= 1000;
                        }
                    } else {
                        DateTimeFormatter dateTimeFormatterM7428N = m7428N(jSONReader.m6871t0().m6903k());
                        if (!this.f6290B) {
                            localDateTime = LocalDateTime.of(LocalDate.parse(strMo6819e32, dateTimeFormatterM7428N), LocalTime.MIN);
                        } else {
                            try {
                                localDateTime = LocalDateTime.parse(strMo6819e32, dateTimeFormatterM7428N);
                            } catch (DateTimeParseException e11) {
                                if (jSONReader.m6817e1(this.f6546e)) {
                                    localDateTime = C3746t.m7948t(strMo6819e32).toLocalDateTime();
                                } else {
                                    throw e11;
                                }
                            }
                        }
                        epochMilli = localDateTime.atZone(jSONReader.m6871t0().m6911s()).toInstant().toEpochMilli();
                    }
                    date = new Date(epochMilli);
                }
            } else if (!jSONReader.mo6828h1()) {
                date = new Date(jSONReader.m6784T2());
            }
            date = null;
        }
        mo7427M(t9, date);
    }
}
