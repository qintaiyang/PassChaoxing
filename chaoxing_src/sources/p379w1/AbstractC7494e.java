package p379w1;

import a1.e;
import a1.f;
import a1.g;
import anet.channel.util.HttpConstant;
import com.alibaba.fastjson2.C3316a0;
import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.C3482i;
import com.alibaba.fastjson2.reader.C3493j;
import com.alibaba.fastjson2.util.C3715d0;
import com.alibaba.fastjson2.util.C3723h0;
import com.alibaba.fastjson2.util.C3742r;
import com.alibaba.fastjson2.util.C3744s;
import com.alibaba.fastjson2.util.C3753x;
import com.alibaba.fastjson2.util.C3755z;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoField;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import p179d1.InterfaceC5687r;
import p408z0.C7865c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7494e<T> implements Comparable {

    /* renamed from: a */
    public final String f23243a;

    /* renamed from: b */
    public final Type f23244b;

    /* renamed from: c */
    public final Class f23245c;

    /* renamed from: d */
    public final long f23246d;

    /* renamed from: e */
    public final int f23247e;

    /* renamed from: f */
    public final String f23248f;

    /* renamed from: g */
    public final String f23249g;

    /* renamed from: h */
    public final Field f23250h;

    /* renamed from: i */
    public final Method f23251i;

    /* renamed from: j */
    public final long f23252j;

    /* renamed from: k */
    public final byte[] f23253k;

    /* renamed from: l */
    public final char[] f23254l;

    /* renamed from: m */
    public byte[] f23255m;

    /* renamed from: n */
    public final boolean f23256n;

    /* renamed from: o */
    public final JSONWriter.C3314b f23257o;

    /* renamed from: p */
    public final boolean f23258p;

    /* renamed from: q */
    public final boolean f23259q;

    /* renamed from: r */
    public final boolean f23260r;

    /* renamed from: s */
    public transient JSONWriter.C3314b f23261s;

    /* renamed from: P */
    public abstract void mo24934P(JSONWriter jSONWriter, T t9);

    /* renamed from: a */
    public abstract Object mo24935a(T t9);

    /* renamed from: b */
    public InterfaceC7577o2 mo25015b() {
        return null;
    }

    /* renamed from: c */
    public Class mo25016c() {
        return null;
    }

    /* renamed from: d */
    public Type mo25017d() {
        return null;
    }

    /* renamed from: e */
    public InterfaceC7577o2 mo25018e(JSONWriter jSONWriter, Type type) {
        return jSONWriter.m7011m0(type, null);
    }

    /* renamed from: m */
    public boolean mo25022m() {
        return false;
    }

    /* renamed from: n */
    public boolean mo25023n() {
        return false;
    }

    /* renamed from: p */
    public boolean mo25025p() {
        return false;
    }

    /* renamed from: q */
    public abstract boolean mo24936q(JSONWriter jSONWriter, T t9);

    /* renamed from: u */
    public void mo25029u(JSONWriter jSONWriter, long j9) {
        m25030v(jSONWriter, true, j9);
    }

    /* renamed from: i */
    public static InterfaceC7577o2 m25004i(Type type, Class cls, String str, Locale locale, Class cls2) {
        if (Map.class.isAssignableFrom(cls2)) {
            return cls.isAssignableFrom(cls2) ? C7556l5.m25066e(type, cls2) : C7556l5.m25064a(cls2);
        }
        if (Calendar.class.isAssignableFrom(cls2)) {
            return (str == null || str.isEmpty()) ? C7499e4.f23274o : new C7499e4(str, locale);
        }
        if (C3482i.m7576a().isAssignableFrom(cls2)) {
            return (str == null || str.isEmpty()) ? C7466a7.f23167o : new C7466a7(str, locale);
        }
        if (g.a().isAssignableFrom(cls2)) {
            InterfaceC7577o2 interfaceC7577o2M24970g = C3359l.m7333s().m24970g(g.a());
            return (interfaceC7577o2M24970g == null || interfaceC7577o2M24970g == C7524h5.f23310o) ? (str == null || str.isEmpty()) ? C7524h5.f23310o : new C7524h5(str, locale) : interfaceC7577o2M24970g;
        }
        if (f.a().isAssignableFrom(cls2)) {
            InterfaceC7577o2 interfaceC7577o2M24970g2 = C3359l.m7333s().m24970g(f.a());
            return (interfaceC7577o2M24970g2 == null || interfaceC7577o2M24970g2 == C7508f5.f23287o) ? (str == null || str.isEmpty()) ? C7508f5.f23287o : new C7508f5(str, locale) : interfaceC7577o2M24970g2;
        }
        if (e.a().isAssignableFrom(cls2)) {
            InterfaceC7577o2 interfaceC7577o2M24970g3 = C3359l.m7333s().m24970g(e.a());
            return (interfaceC7577o2M24970g3 == null || interfaceC7577o2M24970g3 == C7540j5.f23348o) ? (str == null || str.isEmpty()) ? C7540j5.f23348o : new C7540j5(str, locale) : interfaceC7577o2M24970g3;
        }
        if (C3316a0.m7113a() == cls2) {
            return (str == null || str.isEmpty()) ? C7595q4.f23499o : new C7595q4(str, locale);
        }
        if (C3493j.m7578a() == cls2) {
            return C7533i6.m25060a(str, locale);
        }
        String name = cls2.getName();
        if (name.equals("org.joda.time.LocalDate")) {
            return C3723h0.m7874h(cls2, str);
        }
        if (name.equals("java.sql.Date")) {
            return new C7547k4(str, locale);
        }
        if (name.equals("java.sql.Time")) {
            return C3715d0.m7855d(str);
        }
        if (name.equals("java.sql.Timestamp")) {
            return C3715d0.m7857f(cls2, str);
        }
        if (name.equals("org.joda.time.LocalDateTime")) {
            return C3723h0.m7873g(cls2, str);
        }
        return null;
    }

    /* renamed from: A */
    public void mo24939A(JSONWriter jSONWriter, Enum r22) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: F */
    public void m25007F(JSONWriter jSONWriter, float[] fArr) {
        if (fArr != null || jSONWriter.m6944D0()) {
            m25005B(jSONWriter);
            jSONWriter.mo6957J1(fArr);
        }
    }

    /* renamed from: G */
    public void m25008G(JSONWriter jSONWriter, short[] sArr) {
        if (sArr != null || jSONWriter.m6944D0()) {
            m25005B(jSONWriter);
            jSONWriter.mo6961N1(sArr);
        }
    }

    /* renamed from: L */
    public void mo25011L(JSONWriter jSONWriter, boolean z9, List list) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: M */
    public void mo25012M(JSONWriter jSONWriter, boolean z9, List<String> list) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: O */
    public void m25014O(JSONWriter jSONWriter, char[] cArr) {
        if (cArr != null || jSONWriter.m6944D0()) {
            m25005B(jSONWriter);
            jSONWriter.mo7027q2(cArr);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        Class<?> declaringClass;
        Class<?> declaringClass2;
        AbstractC7494e abstractC7494e = (AbstractC7494e) obj;
        int iCompareTo = this.f23243a.compareTo(abstractC7494e.f23243a);
        Member member = this.f23250h;
        if (member == null) {
            member = this.f23251i;
        }
        Member member2 = abstractC7494e.f23250h;
        if (member2 == null) {
            member2 = abstractC7494e.f23251i;
        }
        if (member != null && member2 != null && member.getClass() != member2.getClass() && (declaringClass2 = member.getDeclaringClass()) != (declaringClass = member2.getDeclaringClass()) && declaringClass2 != null && declaringClass != null) {
            if (declaringClass2.isAssignableFrom(declaringClass)) {
                return 1;
            }
            if (declaringClass.isAssignableFrom(declaringClass2)) {
                return -1;
            }
        }
        if (iCompareTo != 0) {
            int i9 = this.f23247e;
            int i10 = abstractC7494e.f23247e;
            if (i9 < i10) {
                return -1;
            }
            if (i9 > i10) {
                return 1;
            }
        } else {
            if ((member instanceof Field) && (member2 instanceof Method)) {
                return -1;
            }
            if ((member instanceof Method) && (member2 instanceof Field)) {
                return 1;
            }
        }
        if (iCompareTo == 0) {
            Class cls = abstractC7494e.f23245c;
            Class<?> cls2 = this.f23245c;
            if (cls2 != cls && cls2 != null && cls != null) {
                if (cls2.isAssignableFrom(cls)) {
                    return 1;
                }
                if (cls.isAssignableFrom(cls2)) {
                    return -1;
                }
            }
            Class cls3 = Boolean.TYPE;
            if (cls2 == cls3) {
                return 1;
            }
            if (cls == cls3) {
                return -1;
            }
        }
        return iCompareTo;
    }

    /* renamed from: j */
    public final JSONWriter.C3314b m25020j(JSONWriter.C3314b c3314b) {
        JSONWriter.C3314b c3314b2 = this.f23261s;
        if (c3314b2 != null) {
            return c3314b2.f6003a == c3314b ? c3314b2 : new JSONWriter.C3314b(c3314b, this.f23243a);
        }
        JSONWriter.C3314b c3314b3 = new JSONWriter.C3314b(c3314b, this.f23243a);
        this.f23261s = c3314b3;
        return c3314b3;
    }

    /* renamed from: k */
    public final JSONWriter.C3314b m25021k() {
        return this.f23257o;
    }

    /* renamed from: o */
    public boolean m25024o() {
        return this.f23256n;
    }

    /* renamed from: r */
    public void m25026r(JSONWriter jSONWriter, byte[] bArr) throws IOException {
        if (bArr != null || jSONWriter.m6944D0()) {
            m25005B(jSONWriter);
            if ("base64".equals(this.f23248f) || (this.f23248f == null && (jSONWriter.m7000i0(this.f23246d) & JSONWriter.Feature.WriteByteArrayAsBase64.mask) != 0)) {
                jSONWriter.mo7015n1(bArr);
                return;
            }
            if ("hex".equals(this.f23248f)) {
                jSONWriter.mo6958K1(bArr);
                return;
            }
            if (!"gzip,base64".equals(this.f23248f) && !HttpConstant.GZIP.equals(this.f23248f)) {
                jSONWriter.mo7026q1(bArr);
                return;
            }
            GZIPOutputStream gZIPOutputStream = null;
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    gZIPOutputStream = bArr.length < 512 ? new GZIPOutputStream(byteArrayOutputStream, bArr.length) : new GZIPOutputStream(byteArrayOutputStream);
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    C3755z.m7973a(gZIPOutputStream);
                    jSONWriter.mo7015n1(byteArray);
                } catch (IOException e10) {
                    throw new JSONException("write gzipBytes error", e10);
                }
            } catch (Throwable th) {
                C3755z.m7973a(gZIPOutputStream);
                throw th;
            }
        }
    }

    /* renamed from: s */
    public void mo25027s(JSONWriter jSONWriter, boolean z9) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: t */
    public void m25028t(JSONWriter jSONWriter, boolean[] zArr) {
        if (zArr != null || jSONWriter.m6944D0()) {
            m25005B(jSONWriter);
            jSONWriter.mo7032s1(zArr);
        }
    }

    public String toString() {
        return this.f23243a;
    }

    /* renamed from: v */
    public void m25030v(JSONWriter jSONWriter, boolean z9, long j9) {
        long j10;
        if (jSONWriter.mo7044w0()) {
            jSONWriter.mo6970W1(j9);
            return;
        }
        JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
        if (mo25023n() || c3313aM6983c0.m7089w()) {
            if (z9) {
                m25005B(jSONWriter);
            }
            jSONWriter.mo6964Q1(j9);
            return;
        }
        ZoneId zoneIdM7085s = c3313aM6983c0.m7085s();
        if (c3313aM6983c0.m7074h() != null) {
            ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(j9), zoneIdM7085s);
            if (mo25022m() || c3313aM6983c0.m7088v()) {
                jSONWriter.mo7054z1(zonedDateTimeOfInstant.getYear(), zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), zonedDateTimeOfInstant.getNano() / 1000000, zonedDateTimeOfInstant.getOffset().getTotalSeconds(), true);
                return;
            }
            String str = c3313aM6983c0.m7075i().format(zonedDateTimeOfInstant);
            if (z9) {
                m25005B(jSONWriter);
            }
            jSONWriter.mo7023p2(str);
            return;
        }
        long epochSecond = Instant.ofEpochMilli(j9).getEpochSecond() + zoneIdM7085s.getRules().getOffset(r1).getTotalSeconds();
        long jM7894a = C3742r.m7894a(epochSecond, 86400L);
        int iM7896a = (int) C3744s.m7896a(epochSecond, 86400L);
        long j11 = 719468 + jM7894a;
        if (j11 < 0) {
            long j12 = ((jM7894a + 719469) / 146097) - 1;
            j10 = j12 * 400;
            j11 += (-j12) * 146097;
        } else {
            j10 = 0;
        }
        long j13 = ((j11 * 400) + 591) / 146097;
        long j14 = j11 - ((((j13 * 365) + (j13 / 4)) - (j13 / 100)) + (j13 / 400));
        if (j14 < 0) {
            j13--;
            j14 = j11 - ((((365 * j13) + (j13 / 4)) - (j13 / 100)) + (j13 / 400));
        }
        int i9 = (int) j14;
        int i10 = ((i9 * 5) + 2) / InterfaceC5687r.f17488G0;
        int i11 = ((i10 + 2) % 12) + 1;
        int i12 = (i9 - (((i10 * 306) + 5) / 10)) + 1;
        int iCheckValidIntValue = ChronoField.YEAR.checkValidIntValue(j13 + j10 + (i10 / 10));
        long j15 = iM7896a;
        ChronoField.SECOND_OF_DAY.checkValidValue(j15);
        int i13 = (int) (j15 / 3600);
        long j16 = j15 - (i13 * 3600);
        int i14 = (int) (j16 / 60);
        int i15 = (int) (j16 - (i14 * 60));
        if (z9) {
            m25005B(jSONWriter);
        }
        jSONWriter.mo7051y1(iCheckValidIntValue, i11, i12, i13, i14, i15);
    }

    /* renamed from: w */
    public void m25031w(JSONWriter jSONWriter, boolean z9, Date date) {
        if (date != null) {
            m25030v(jSONWriter, z9, date.getTime());
            return;
        }
        if (z9) {
            m25005B(jSONWriter);
        }
        jSONWriter.mo6995g2();
    }

    /* renamed from: y */
    public void m25033y(JSONWriter jSONWriter, double[] dArr) {
        if (dArr != null || jSONWriter.m6944D0()) {
            m25005B(jSONWriter);
            jSONWriter.mo6949F1(dArr);
        }
    }

    public AbstractC7494e(String str, int i9, long j9, String str2, String str3, Type type, Class cls, Field field, Method method) {
        boolean z9;
        boolean z10;
        this.f23243a = str;
        this.f23247e = i9;
        this.f23248f = str2;
        this.f23249g = str3;
        this.f23252j = C3753x.m7964a(str);
        this.f23246d = j9;
        this.f23244b = type;
        this.f23245c = cls;
        if (cls != null && (Serializable.class.isAssignableFrom(cls) || !Modifier.isFinal(cls.getModifiers()))) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f23256n = z9;
        this.f23250h = field;
        this.f23251i = method;
        this.f23258p = "symbol".equals(str2);
        this.f23259q = "trim".equals(str2);
        if ((j9 & C7865c.f24530q) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f23260r = z10;
        this.f23257o = new JSONWriter.C3314b(JSONWriter.C3314b.f6002g, str);
        int length = str.length();
        int i10 = length + 3;
        int i11 = i10;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt < 1 || cCharAt > 127) {
                if (cCharAt > 2047) {
                    i11 += 2;
                } else {
                    i11++;
                }
            }
        }
        byte[] bArr = new byte[i11];
        bArr[0] = 34;
        int i13 = 1;
        for (int i14 = 0; i14 < length; i14++) {
            char cCharAt2 = str.charAt(i14);
            if (cCharAt2 >= 1 && cCharAt2 <= 127) {
                bArr[i13] = (byte) cCharAt2;
                i13++;
            } else if (cCharAt2 > 2047) {
                bArr[i13] = (byte) (((cCharAt2 >> '\f') & 15) | 224);
                int i15 = i13 + 2;
                bArr[i13 + 1] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                i13 += 3;
                bArr[i15] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                int i16 = i13 + 1;
                bArr[i13] = (byte) (((cCharAt2 >> 6) & 31) | InterfaceC5687r.f17574p1);
                i13 += 2;
                bArr[i16] = (byte) ((cCharAt2 & '?') | 128);
            }
        }
        bArr[i13] = 34;
        bArr[i13 + 1] = 58;
        this.f23253k = bArr;
        char[] cArr = new char[i10];
        this.f23254l = cArr;
        cArr[0] = '\"';
        str.getChars(0, str.length(), cArr, 1);
        cArr[cArr.length - 2] = '\"';
        cArr[cArr.length - 1] = ':';
    }

    /* renamed from: B */
    public final void m25005B(JSONWriter jSONWriter) {
        if (jSONWriter.mo7044w0()) {
            if (this.f23255m == null) {
                this.f23255m = C3347i.m7268H(this.f23243a);
            }
            jSONWriter.mo6987d2(this.f23255m, this.f23252j);
            return;
        }
        if (!jSONWriter.m6939B0()) {
            if (jSONWriter.mo6937A0()) {
                jSONWriter.mo6982b2(this.f23253k);
                return;
            } else if (jSONWriter.mo7053z0()) {
                jSONWriter.mo6989e2(this.f23254l);
                return;
            }
        }
        jSONWriter.mo6976Z1(this.f23243a);
        jSONWriter.mo7042v1();
    }

    /* renamed from: C */
    public void m25006C(JSONWriter jSONWriter, float f10) {
        m25005B(jSONWriter);
        jSONWriter.mo6955I1(f10);
    }

    /* renamed from: H */
    public void mo25009H(JSONWriter jSONWriter, int i9) {
        m25005B(jSONWriter);
        jSONWriter.mo6962O1(i9);
    }

    /* renamed from: I */
    public void mo25010I(JSONWriter jSONWriter, long j9) {
        m25005B(jSONWriter);
        jSONWriter.mo6964Q1(j9);
    }

    /* renamed from: N */
    public void m25013N(JSONWriter jSONWriter, String str) {
        m25005B(jSONWriter);
        if (str == null && (this.f23246d & (JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) != 0) {
            jSONWriter.mo7023p2("");
            return;
        }
        if (this.f23259q && str != null) {
            str = str.trim();
        }
        if (this.f23258p && jSONWriter.mo7044w0()) {
            jSONWriter.mo7036t2(str);
        } else if (this.f23260r) {
            jSONWriter.mo7007k2(str);
        } else {
            jSONWriter.mo7023p2(str);
        }
    }

    /* renamed from: h */
    public InterfaceC7577o2 mo25019h(JSONWriter jSONWriter, Class cls) {
        return jSONWriter.m7008l0(cls);
    }

    /* renamed from: x */
    public void m25032x(JSONWriter jSONWriter, double d10) {
        m25005B(jSONWriter);
        jSONWriter.mo6947E1(d10);
    }

    /* renamed from: z */
    public void mo24940z(JSONWriter jSONWriter, Enum r22) {
        m25005B(jSONWriter);
        jSONWriter.mo6953H1(r22);
    }
}
