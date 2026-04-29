package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4264p;
import com.alibaba.fastjson2.util.C4266q;
import com.alibaba.fastjson2.util.C4268r;
import com.alibaba.fastjson2.util.C4270s;
import com.alibaba.fastjson2.util.C4281z;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0040o;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1136yw.C41784a;
import p1141z0.AbstractC41820b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.k4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40980k4 extends AbstractC41820b implements InterfaceC41010o2 {

    /* renamed from: o */
    public static final C40980k4 f149014o = new C40980k4(null, null);

    /* renamed from: p */
    public static final char[] f149015p = "new Date(".toCharArray();

    /* renamed from: q */
    public static final byte[] f149016q;

    /* renamed from: r */
    public static final char[] f149017r;

    /* renamed from: s */
    public static final byte[] f149018s;

    static {
        Charset charset = StandardCharsets.UTF_8;
        f149016q = "new Date(".getBytes(charset);
        f149017r = "{\"@type\":\"java.sql.Date\",\"val\":".toCharArray();
        f149018s = "{\"@type\":\"java.sql.Date\",\"val\":".getBytes(charset);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        String strM10356h;
        JSONWriter.C3839a c3839a;
        Date date;
        long j12;
        byte[] bArr;
        char[] cArr;
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        JSONWriter.C3839a c3839aM10265c0 = jSONWriter.m10265c0();
        Date date2 = (Date) obj;
        long time = date2.getTime();
        if (jSONWriter.m10234H0(obj, type)) {
            char c11 = '}';
            if (jSONWriter.mo10335z0()) {
                if ("java.sql.Date".equals(date2.getClass().getName())) {
                    cArr = f149017r;
                } else {
                    cArr = f149015p;
                    c11 = ')';
                }
                jSONWriter.mo10295m2(cArr);
            } else {
                if ("java.sql.Date".equals(date2.getClass().getName())) {
                    bArr = f149018s;
                } else {
                    bArr = f149016q;
                    c11 = ')';
                }
                jSONWriter.mo10292l2(bArr);
            }
            jSONWriter.mo10246Q1(time);
            jSONWriter.mo10287j2(c11);
            return;
        }
        if (this.f151777d || (this.f151775b == null && c3839aM10265c0.m10371w())) {
            jSONWriter.mo10246Q1(time);
            return;
        }
        if (this.f151776c || (this.f151775b == null && c3839aM10265c0.m10372x())) {
            jSONWriter.mo10246Q1(time / 1000);
            return;
        }
        ZoneId zoneIdM10367s = c3839aM10265c0.m10367s();
        ZoneId zoneId = C4281z.f8983h;
        int iM11264j = (zoneIdM10367s == zoneId || zoneIdM10367s.getRules() == C4281z.f8984i) ? C4281z.m11264j(C4268r.m11176a(time, 1000L)) : (zoneIdM10367s == ZoneOffset.UTC || C41784a.f151568a.equals(zoneIdM10367s.getId())) ? 0 : ZonedDateTime.ofInstant(Instant.ofEpochMilli(time), zoneIdM10367s).getOffset().getTotalSeconds();
        boolean z11 = this.f151778e || c3839aM10265c0.m10370v();
        if (z11) {
            strM10356h = null;
        } else {
            strM10356h = this.f151775b;
            if (strM10356h == null) {
                strM10356h = c3839aM10265c0.m10356h();
            }
        }
        if (strM10356h == null) {
            long jM11176a = C4268r.m11176a(time, 1000L) + ((zoneIdM10367s == zoneId || zoneIdM10367s.getRules() == C4281z.f8984i) ? C4281z.m11264j(r15) : zoneIdM10367s.getRules().getOffset(Instant.ofEpochMilli(time)).getTotalSeconds());
            long jM11176a2 = C4268r.m11176a(jM11176a, 86400L);
            int iM11178a = (int) C4270s.m11178a(jM11176a, 86400L);
            long j13 = jM11176a2 + 719468;
            if (j13 < 0) {
                c3839a = c3839aM10265c0;
                date = date2;
                long j14 = ((jM11176a2 + 719469) / 146097) - 1;
                j12 = j14 * 400;
                j13 += (-j14) * 146097;
            } else {
                c3839a = c3839aM10265c0;
                date = date2;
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
            long j17 = j15 + j12 + (i12 / 10);
            if (j17 < -999999999 || j17 > 999999999) {
                C4266q.m11174a();
                throw C4264p.m11172a("Invalid year " + j17);
            }
            int i15 = (int) j17;
            long j18 = iM11178a;
            if (j18 < 0 || j18 > 86399) {
                C4266q.m11174a();
                throw C4264p.m11172a("Invalid secondOfDay " + j18);
            }
            int i16 = (int) (j18 / 3600);
            long j19 = j18 - (i16 * 3600);
            int i17 = (int) (j19 / 60);
            int i18 = (int) (j19 - (i17 * 60));
            if (i15 >= 0 && i15 <= 9999) {
                int iM11178a2 = (int) C4270s.m11178a(time, 1000L);
                if (iM11178a2 != 0 || z11) {
                    jSONWriter.mo10336z1(i15, i13, i14, i16, i17, i18, iM11178a2, iM11264j, z11);
                    return;
                }
                if (i16 == 0 && i17 == 0 && i18 == 0 && "java.sql.Date".equals(date.getClass().getName())) {
                    jSONWriter.mo10220A1(i15, i13, i14);
                    return;
                } else {
                    jSONWriter.mo10333y1(i15, i13, i14, i16, i17, i18);
                    return;
                }
            }
        } else {
            c3839a = c3839aM10265c0;
        }
        jSONWriter.mo10305p2((this.f151775b != null ? m169105T() : c3839a.m10357i()).format(ZonedDateTime.ofInstant(Instant.ofEpochMilli(time), zoneIdM10367s)));
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
        } else {
            jSONWriter.mo10252W1(((Date) obj).getTime());
        }
    }

    public C40980k4(String str, Locale locale) {
        super(str, locale);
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
