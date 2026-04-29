package p1035w1;

import com.alibaba.fastjson2.C3842a0;
import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.C4008i;
import com.alibaba.fastjson2.reader.C4019j;
import com.alibaba.fastjson2.util.C4241d0;
import com.alibaba.fastjson2.util.C4249h0;
import com.alibaba.fastjson2.util.C4268r;
import com.alibaba.fastjson2.util.C4270s;
import com.alibaba.fastjson2.util.C4279x;
import com.alibaba.fastjson2.util.C4281z;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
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
import kotlin.text.C36700v0;
import p002a1.C0027e;
import p002a1.C0029f;
import p002a1.C0031g;
import p1141z0.C41821c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40927e<T> implements Comparable {

    /* renamed from: a */
    public final String f148900a;

    /* renamed from: b */
    public final Type f148901b;

    /* renamed from: c */
    public final Class f148902c;

    /* renamed from: d */
    public final long f148903d;

    /* renamed from: e */
    public final int f148904e;

    /* renamed from: f */
    public final String f148905f;

    /* renamed from: g */
    public final String f148906g;

    /* renamed from: h */
    public final Field f148907h;

    /* renamed from: i */
    public final Method f148908i;

    /* renamed from: j */
    public final long f148909j;

    /* renamed from: k */
    public final byte[] f148910k;

    /* renamed from: l */
    public final char[] f148911l;

    /* renamed from: m */
    public byte[] f148912m;

    /* renamed from: n */
    public final boolean f148913n;

    /* renamed from: o */
    public final JSONWriter.C3840b f148914o;

    /* renamed from: p */
    public final boolean f148915p;

    /* renamed from: q */
    public final boolean f148916q;

    /* renamed from: r */
    public final boolean f148917r;

    /* renamed from: s */
    public transient JSONWriter.C3840b f148918s;

    /* renamed from: P */
    public abstract void mo165990P(JSONWriter jSONWriter, T t11);

    /* renamed from: a */
    public abstract Object mo165991a(T t11);

    /* renamed from: b */
    public InterfaceC41010o2 mo166071b() {
        return null;
    }

    /* renamed from: c */
    public Class mo166072c() {
        return null;
    }

    /* renamed from: d */
    public Type mo166073d() {
        return null;
    }

    /* renamed from: e */
    public InterfaceC41010o2 mo166074e(JSONWriter jSONWriter, Type type) {
        return jSONWriter.m10293m0(type, null);
    }

    /* renamed from: m */
    public boolean mo166078m() {
        return false;
    }

    /* renamed from: n */
    public boolean mo166079n() {
        return false;
    }

    /* renamed from: p */
    public boolean mo166081p() {
        return false;
    }

    /* renamed from: q */
    public abstract boolean mo165992q(JSONWriter jSONWriter, T t11);

    /* renamed from: u */
    public void mo166085u(JSONWriter jSONWriter, long j11) {
        m166086v(jSONWriter, true, j11);
    }

    /* renamed from: i */
    public static InterfaceC41010o2 m166060i(Type type, Class cls, String str, Locale locale, Class cls2) {
        if (Map.class.isAssignableFrom(cls2)) {
            return cls.isAssignableFrom(cls2) ? C40989l5.m166122e(type, cls2) : C40989l5.m166120a(cls2);
        }
        if (Calendar.class.isAssignableFrom(cls2)) {
            return (str == null || str.isEmpty()) ? C40932e4.f148931o : new C40932e4(str, locale);
        }
        if (C4008i.m10858a().isAssignableFrom(cls2)) {
            return (str == null || str.isEmpty()) ? C40899a7.f148824o : new C40899a7(str, locale);
        }
        if (C0031g.m117a().isAssignableFrom(cls2)) {
            InterfaceC41010o2 interfaceC41010o2M166026g = C3885l.m10615s().m166026g(C0031g.m117a());
            return (interfaceC41010o2M166026g == null || interfaceC41010o2M166026g == C40957h5.f148967o) ? (str == null || str.isEmpty()) ? C40957h5.f148967o : new C40957h5(str, locale) : interfaceC41010o2M166026g;
        }
        if (C0029f.m108a().isAssignableFrom(cls2)) {
            InterfaceC41010o2 interfaceC41010o2M166026g2 = C3885l.m10615s().m166026g(C0029f.m108a());
            return (interfaceC41010o2M166026g2 == null || interfaceC41010o2M166026g2 == C40941f5.f148944o) ? (str == null || str.isEmpty()) ? C40941f5.f148944o : new C40941f5(str, locale) : interfaceC41010o2M166026g2;
        }
        if (C0027e.m107a().isAssignableFrom(cls2)) {
            InterfaceC41010o2 interfaceC41010o2M166026g3 = C3885l.m10615s().m166026g(C0027e.m107a());
            return (interfaceC41010o2M166026g3 == null || interfaceC41010o2M166026g3 == C40973j5.f149005o) ? (str == null || str.isEmpty()) ? C40973j5.f149005o : new C40973j5(str, locale) : interfaceC41010o2M166026g3;
        }
        if (C3842a0.m10395a() == cls2) {
            return (str == null || str.isEmpty()) ? C41028q4.f149156o : new C41028q4(str, locale);
        }
        if (C4019j.m10860a() == cls2) {
            return C40966i6.m166116a(str, locale);
        }
        String name = cls2.getName();
        if (name.equals("org.joda.time.LocalDate")) {
            return C4249h0.m11156h(cls2, str);
        }
        if (name.equals("java.sql.Date")) {
            return new C40980k4(str, locale);
        }
        if (name.equals("java.sql.Time")) {
            return C4241d0.m11137d(str);
        }
        if (name.equals("java.sql.Timestamp")) {
            return C4241d0.m11139f(cls2, str);
        }
        if (name.equals("org.joda.time.LocalDateTime")) {
            return C4249h0.m11155g(cls2, str);
        }
        return null;
    }

    /* renamed from: A */
    public void mo165995A(JSONWriter jSONWriter, Enum r22) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: F */
    public void m166063F(JSONWriter jSONWriter, float[] fArr) {
        if (fArr != null || jSONWriter.m10226D0()) {
            m166061B(jSONWriter);
            jSONWriter.mo10239J1(fArr);
        }
    }

    /* renamed from: G */
    public void m166064G(JSONWriter jSONWriter, short[] sArr) {
        if (sArr != null || jSONWriter.m10226D0()) {
            m166061B(jSONWriter);
            jSONWriter.mo10243N1(sArr);
        }
    }

    /* renamed from: L */
    public void mo166067L(JSONWriter jSONWriter, boolean z11, List list) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: M */
    public void mo166068M(JSONWriter jSONWriter, boolean z11, List<String> list) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: O */
    public void m166070O(JSONWriter jSONWriter, char[] cArr) {
        if (cArr != null || jSONWriter.m10226D0()) {
            m166061B(jSONWriter);
            jSONWriter.mo10309q2(cArr);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        Class<?> declaringClass;
        Class<?> declaringClass2;
        AbstractC40927e abstractC40927e = (AbstractC40927e) obj;
        int iCompareTo = this.f148900a.compareTo(abstractC40927e.f148900a);
        Member member = this.f148907h;
        if (member == null) {
            member = this.f148908i;
        }
        Member member2 = abstractC40927e.f148907h;
        if (member2 == null) {
            member2 = abstractC40927e.f148908i;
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
            int i11 = this.f148904e;
            int i12 = abstractC40927e.f148904e;
            if (i11 < i12) {
                return -1;
            }
            if (i11 > i12) {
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
            Class cls = abstractC40927e.f148902c;
            Class<?> cls2 = this.f148902c;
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
    public final JSONWriter.C3840b m166076j(JSONWriter.C3840b c3840b) {
        JSONWriter.C3840b c3840b2 = this.f148918s;
        if (c3840b2 != null) {
            return c3840b2.f7730a == c3840b ? c3840b2 : new JSONWriter.C3840b(c3840b, this.f148900a);
        }
        JSONWriter.C3840b c3840b3 = new JSONWriter.C3840b(c3840b, this.f148900a);
        this.f148918s = c3840b3;
        return c3840b3;
    }

    /* renamed from: k */
    public final JSONWriter.C3840b m166077k() {
        return this.f148914o;
    }

    /* renamed from: o */
    public boolean m166080o() {
        return this.f148913n;
    }

    /* renamed from: r */
    public void m166082r(JSONWriter jSONWriter, byte[] bArr) throws IOException {
        if (bArr != null || jSONWriter.m10226D0()) {
            m166061B(jSONWriter);
            if ("base64".equals(this.f148905f) || (this.f148905f == null && (jSONWriter.m10282i0(this.f148903d) & JSONWriter.Feature.WriteByteArrayAsBase64.mask) != 0)) {
                jSONWriter.mo10297n1(bArr);
                return;
            }
            if ("hex".equals(this.f148905f)) {
                jSONWriter.mo10240K1(bArr);
                return;
            }
            if (!"gzip,base64".equals(this.f148905f) && !"gzip".equals(this.f148905f)) {
                jSONWriter.mo10308q1(bArr);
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
                    C4281z.m11255a(gZIPOutputStream);
                    jSONWriter.mo10297n1(byteArray);
                } catch (IOException e11) {
                    throw new JSONException("write gzipBytes error", e11);
                }
            } catch (Throwable th2) {
                C4281z.m11255a(gZIPOutputStream);
                throw th2;
            }
        }
    }

    /* renamed from: s */
    public void mo166083s(JSONWriter jSONWriter, boolean z11) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: t */
    public void m166084t(JSONWriter jSONWriter, boolean[] zArr) {
        if (zArr != null || jSONWriter.m10226D0()) {
            m166061B(jSONWriter);
            jSONWriter.mo10314s1(zArr);
        }
    }

    public String toString() {
        return this.f148900a;
    }

    /* renamed from: v */
    public void m166086v(JSONWriter jSONWriter, boolean z11, long j11) {
        long j12;
        if (jSONWriter.mo10326w0()) {
            jSONWriter.mo10252W1(j11);
            return;
        }
        JSONWriter.C3839a c3839aM10265c0 = jSONWriter.m10265c0();
        if (mo166079n() || c3839aM10265c0.m10371w()) {
            if (z11) {
                m166061B(jSONWriter);
            }
            jSONWriter.mo10246Q1(j11);
            return;
        }
        ZoneId zoneIdM10367s = c3839aM10265c0.m10367s();
        if (c3839aM10265c0.m10356h() != null) {
            ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(j11), zoneIdM10367s);
            if (mo166078m() || c3839aM10265c0.m10370v()) {
                jSONWriter.mo10336z1(zonedDateTimeOfInstant.getYear(), zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), zonedDateTimeOfInstant.getNano() / 1000000, zonedDateTimeOfInstant.getOffset().getTotalSeconds(), true);
                return;
            }
            String str = c3839aM10265c0.m10357i().format(zonedDateTimeOfInstant);
            if (z11) {
                m166061B(jSONWriter);
            }
            jSONWriter.mo10305p2(str);
            return;
        }
        long epochSecond = Instant.ofEpochMilli(j11).getEpochSecond() + zoneIdM10367s.getRules().getOffset(r1).getTotalSeconds();
        long jM11176a = C4268r.m11176a(epochSecond, 86400L);
        int iM11178a = (int) C4270s.m11178a(epochSecond, 86400L);
        long j13 = 719468 + jM11176a;
        if (j13 < 0) {
            long j14 = ((jM11176a + 719469) / 146097) - 1;
            j12 = j14 * 400;
            j13 += (-j14) * 146097;
        } else {
            j12 = 0;
        }
        long j15 = ((j13 * 400) + 591) / 146097;
        long j16 = j13 - ((((j15 * 365) + (j15 / 4)) - (j15 / 100)) + (j15 / 400));
        if (j16 < 0) {
            j15--;
            j16 = j13 - ((((365 * j15) + (j15 / 4)) - (j15 / 100)) + (j15 / 400));
        }
        int i11 = (int) j16;
        int i12 = ((i11 * 5) + 2) / 153;
        int i13 = ((i12 + 2) % 12) + 1;
        int i14 = (i11 - (((i12 * 306) + 5) / 10)) + 1;
        int iCheckValidIntValue = ChronoField.YEAR.checkValidIntValue(j15 + j12 + (i12 / 10));
        long j17 = iM11178a;
        ChronoField.SECOND_OF_DAY.checkValidValue(j17);
        int i15 = (int) (j17 / 3600);
        long j18 = j17 - (i15 * 3600);
        int i16 = (int) (j18 / 60);
        int i17 = (int) (j18 - (i16 * 60));
        if (z11) {
            m166061B(jSONWriter);
        }
        jSONWriter.mo10333y1(iCheckValidIntValue, i13, i14, i15, i16, i17);
    }

    /* renamed from: w */
    public void m166087w(JSONWriter jSONWriter, boolean z11, Date date) {
        if (date != null) {
            m166086v(jSONWriter, z11, date.getTime());
            return;
        }
        if (z11) {
            m166061B(jSONWriter);
        }
        jSONWriter.mo10277g2();
    }

    /* renamed from: y */
    public void m166089y(JSONWriter jSONWriter, double[] dArr) {
        if (dArr != null || jSONWriter.m10226D0()) {
            m166061B(jSONWriter);
            jSONWriter.mo10231F1(dArr);
        }
    }

    public AbstractC40927e(String str, int i11, long j11, String str2, String str3, Type type, Class cls, Field field, Method method) {
        boolean z11;
        boolean z12;
        this.f148900a = str;
        this.f148904e = i11;
        this.f148905f = str2;
        this.f148906g = str3;
        this.f148909j = C4279x.m11246a(str);
        this.f148903d = j11;
        this.f148901b = type;
        this.f148902c = cls;
        if (cls != null && (Serializable.class.isAssignableFrom(cls) || !Modifier.isFinal(cls.getModifiers()))) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f148913n = z11;
        this.f148907h = field;
        this.f148908i = method;
        this.f148915p = "symbol".equals(str2);
        this.f148916q = "trim".equals(str2);
        if ((j11 & C41821c.f151790q) != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.f148917r = z12;
        this.f148914o = new JSONWriter.C3840b(JSONWriter.C3840b.f7729g, str);
        int length = str.length();
        int i12 = length + 3;
        int i13 = i12;
        for (int i14 = 0; i14 < length; i14++) {
            char cCharAt = str.charAt(i14);
            if (cCharAt < 1 || cCharAt > 127) {
                if (cCharAt > 2047) {
                    i13 += 2;
                } else {
                    i13++;
                }
            }
        }
        byte[] bArr = new byte[i13];
        bArr[0] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
        int i15 = 1;
        for (int i16 = 0; i16 < length; i16++) {
            char cCharAt2 = str.charAt(i16);
            if (cCharAt2 >= 1 && cCharAt2 <= 127) {
                bArr[i15] = (byte) cCharAt2;
                i15++;
            } else if (cCharAt2 > 2047) {
                bArr[i15] = (byte) (((cCharAt2 >> '\f') & 15) | 224);
                int i17 = i15 + 2;
                bArr[i15 + 1] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                i15 += 3;
                bArr[i17] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                int i18 = i15 + 1;
                bArr[i15] = (byte) (((cCharAt2 >> 6) & 31) | 192);
                i15 += 2;
                bArr[i18] = (byte) ((cCharAt2 & '?') | 128);
            }
        }
        bArr[i15] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
        bArr[i15 + 1] = 58;
        this.f148910k = bArr;
        char[] cArr = new char[i12];
        this.f148911l = cArr;
        cArr[0] = C36700v0.f136558b;
        str.getChars(0, str.length(), cArr, 1);
        cArr[cArr.length - 2] = C36700v0.f136558b;
        cArr[cArr.length - 1] = ':';
    }

    /* renamed from: B */
    public final void m166061B(JSONWriter jSONWriter) {
        if (jSONWriter.mo10326w0()) {
            if (this.f148912m == null) {
                this.f148912m = C3873i.m10550H(this.f148900a);
            }
            jSONWriter.mo10269d2(this.f148912m, this.f148909j);
            return;
        }
        if (!jSONWriter.m10221B0()) {
            if (jSONWriter.mo10219A0()) {
                jSONWriter.mo10264b2(this.f148910k);
                return;
            } else if (jSONWriter.mo10335z0()) {
                jSONWriter.mo10271e2(this.f148911l);
                return;
            }
        }
        jSONWriter.mo10258Z1(this.f148900a);
        jSONWriter.mo10324v1();
    }

    /* renamed from: C */
    public void m166062C(JSONWriter jSONWriter, float f11) {
        m166061B(jSONWriter);
        jSONWriter.mo10237I1(f11);
    }

    /* renamed from: H */
    public void mo166065H(JSONWriter jSONWriter, int i11) {
        m166061B(jSONWriter);
        jSONWriter.mo10244O1(i11);
    }

    /* renamed from: I */
    public void mo166066I(JSONWriter jSONWriter, long j11) {
        m166061B(jSONWriter);
        jSONWriter.mo10246Q1(j11);
    }

    /* renamed from: N */
    public void m166069N(JSONWriter jSONWriter, String str) {
        m166061B(jSONWriter);
        if (str == null && (this.f148903d & (JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) != 0) {
            jSONWriter.mo10305p2("");
            return;
        }
        if (this.f148916q && str != null) {
            str = str.trim();
        }
        if (this.f148915p && jSONWriter.mo10326w0()) {
            jSONWriter.mo10318t2(str);
        } else if (this.f148917r) {
            jSONWriter.mo10289k2(str);
        } else {
            jSONWriter.mo10305p2(str);
        }
    }

    /* renamed from: h */
    public InterfaceC41010o2 mo166075h(JSONWriter jSONWriter, Class cls) {
        return jSONWriter.m10290l0(cls);
    }

    /* renamed from: x */
    public void m166088x(JSONWriter jSONWriter, double d11) {
        m166061B(jSONWriter);
        jSONWriter.mo10229E1(d11);
    }

    /* renamed from: z */
    public void mo165996z(JSONWriter jSONWriter, Enum r22) {
        m166061B(jSONWriter);
        jSONWriter.mo10235H1(r22);
    }
}
