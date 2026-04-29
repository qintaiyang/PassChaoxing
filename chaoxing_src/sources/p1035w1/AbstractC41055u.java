package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4264p;
import com.alibaba.fastjson2.util.C4266q;
import com.alibaba.fastjson2.util.C4268r;
import com.alibaba.fastjson2.util.C4270s;
import com.alibaba.fastjson2.util.C4281z;
import com.umeng.analytics.pro.C30777bt;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC41055u<T> extends AbstractC40927e<T> {

    /* renamed from: C */
    public static AtomicReferenceFieldUpdater<AbstractC41055u, byte[]> f149178C = AtomicReferenceFieldUpdater.newUpdater(AbstractC41055u.class, byte[].class, "t");

    /* renamed from: D */
    public static AtomicReferenceFieldUpdater<AbstractC41055u, char[]> f149179D = AtomicReferenceFieldUpdater.newUpdater(AbstractC41055u.class, char[].class, C30777bt.f117964aN);

    /* renamed from: A */
    public final boolean f149180A;

    /* renamed from: B */
    public InterfaceC41010o2 f149181B;

    /* renamed from: t */
    public volatile byte[] f149182t;

    /* renamed from: u */
    public volatile char[] f149183u;

    /* renamed from: v */
    public DateTimeFormatter f149184v;

    /* renamed from: w */
    public final boolean f149185w;

    /* renamed from: x */
    public final boolean f149186x;

    /* renamed from: y */
    public final boolean f149187y;

    /* renamed from: z */
    public final boolean f149188z;

    /* renamed from: R */
    public DateTimeFormatter m166180R() {
        String str;
        if (this.f149184v == null && (str = this.f148905f) != null && !this.f149185w && !this.f149186x && !this.f149180A) {
            this.f149184v = DateTimeFormatter.ofPattern(str);
        }
        return this.f149184v;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: h */
    public InterfaceC41010o2 mo166075h(JSONWriter jSONWriter, Class cls) {
        if (cls != this.f148902c) {
            return jSONWriter.m10290l0(cls);
        }
        C40917c7 c40917c7M10365q = jSONWriter.m10265c0().m10365q();
        if (this.f149181B == null) {
            if ((c40917c7M10365q.f148881f & 16) == 0) {
                if (this.f148905f == null) {
                    C40980k4 c40980k4 = C40980k4.f149014o;
                    this.f149181B = c40980k4;
                    return c40980k4;
                }
                C40980k4 c40980k42 = new C40980k4(this.f148905f, null);
                this.f149181B = c40980k42;
                return c40980k42;
            }
            this.f149181B = c40917c7M10365q.m166028i(cls, cls, false);
        }
        return this.f149181B;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: m */
    public boolean mo166078m() {
        return this.f149186x;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: n */
    public boolean mo166079n() {
        return this.f149185w;
    }

    @Override // p1035w1.AbstractC40927e
    /* renamed from: u */
    public void mo166085u(JSONWriter jSONWriter, long j11) {
        long j12;
        long j13;
        int year;
        if (jSONWriter.mo10326w0()) {
            m166061B(jSONWriter);
            jSONWriter.mo10252W1(j11);
            return;
        }
        JSONWriter.C3839a c3839aM10265c0 = jSONWriter.m10265c0();
        if (this.f149180A || (this.f148905f == null && c3839aM10265c0.m10372x())) {
            m166061B(jSONWriter);
            jSONWriter.mo10246Q1(j11 / 1000);
            return;
        }
        if (this.f149185w || (this.f148905f == null && c3839aM10265c0.m10371w())) {
            m166061B(jSONWriter);
            jSONWriter.mo10246Q1(j11);
            return;
        }
        ZoneId zoneIdM10367s = c3839aM10265c0.m10367s();
        String strM10356h = this.f148905f;
        if (strM10356h == null) {
            strM10356h = c3839aM10265c0.m10356h();
        }
        boolean z11 = this.f149188z || (c3839aM10265c0.m10337A() && this.f148905f == null);
        if (strM10356h == null || this.f149187y || z11) {
            long jM11176a = C4268r.m11176a(j11, 1000L) + ((zoneIdM10367s == C4281z.f8983h || zoneIdM10367s.getRules() == C4281z.f8984i) ? C4281z.m11264j(r11) : zoneIdM10367s.getRules().getOffset(Instant.ofEpochMilli(j11)).getTotalSeconds());
            long jM11176a2 = C4268r.m11176a(jM11176a, 86400L);
            int iM11178a = (int) C4270s.m11178a(jM11176a, 86400L);
            long j14 = 719468 + jM11176a2;
            if (j14 < 0) {
                j12 = 1;
                long j15 = ((jM11176a2 + 719469) / 146097) - 1;
                j13 = j15 * 400;
                j14 += (-j15) * 146097;
            } else {
                j12 = 1;
                j13 = 0;
            }
            long j16 = ((j14 * 400) + 591) / 146097;
            long j17 = j14 - ((((j16 * 365) + (j16 / 4)) - (j16 / 100)) + (j16 / 400));
            if (j17 < 0) {
                j16 -= j12;
                j17 = j14 - ((((365 * j16) + (j16 / 4)) - (j16 / 100)) + (j16 / 400));
            }
            long j18 = j16 + j13;
            int i11 = (int) j17;
            int i12 = ((i11 * 5) + 2) / 153;
            int i13 = ((i12 + 2) % 12) + 1;
            int i14 = (i11 - (((i12 * 306) + 5) / 10)) + 1;
            long j19 = j18 + (i12 / 10);
            if (j19 < -999999999 || j19 > 999999999) {
                C4266q.m11174a();
                throw C4264p.m11172a("Invalid year " + j19);
            }
            int i15 = (int) j19;
            long j21 = iM11178a;
            if (j21 < 0 || j21 > 86399) {
                C4266q.m11174a();
                throw C4264p.m11172a("Invalid secondOfDay " + j21);
            }
            int i16 = (int) (j21 / 3600);
            long j22 = j21 - (i16 * 3600);
            int i17 = (int) (j22 / 60);
            int i18 = (int) (j22 - (i17 * 60));
            if (i15 >= 0 && i15 <= 9999) {
                if (this.f149187y) {
                    m166061B(jSONWriter);
                    jSONWriter.mo10330x1(i15, i13, i14, i16, i17, i18);
                    return;
                }
                if (z11) {
                    m166061B(jSONWriter);
                    jSONWriter.mo10333y1(i15, i13, i14, i16, i17, i18);
                    return;
                }
                int iM11178a2 = (int) C4270s.m11178a(j11, 1000L);
                if (iM11178a2 == 0) {
                    m166061B(jSONWriter);
                    jSONWriter.mo10333y1(i15, i13, i14, i16, i17, i18);
                    return;
                } else {
                    int totalSeconds = c3839aM10265c0.m10367s().getRules().getOffset(Instant.ofEpochMilli(j11)).getTotalSeconds();
                    m166061B(jSONWriter);
                    jSONWriter.mo10336z1(i15, i13, i14, i16, i17, i18, iM11178a2, totalSeconds, false);
                    return;
                }
            }
        }
        m166061B(jSONWriter);
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(j11), zoneIdM10367s);
        if ((this.f149186x || (c3839aM10265c0.m10370v() && this.f148905f == null)) && (year = zonedDateTimeOfInstant.getYear()) >= 0 && year <= 9999) {
            jSONWriter.mo10336z1(year, zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), zonedDateTimeOfInstant.getNano() / 1000000, zonedDateTimeOfInstant.getOffset().getTotalSeconds(), true);
            return;
        }
        DateTimeFormatter dateTimeFormatterM166180R = m166180R();
        if (dateTimeFormatterM166180R == null) {
            dateTimeFormatterM166180R = c3839aM10265c0.m10357i();
        }
        jSONWriter.mo10305p2(dateTimeFormatterM166180R.format(zonedDateTimeOfInstant));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061 A[PHI: r2
  0x0061: PHI (r2v2 boolean) = (r2v1 boolean), (r2v1 boolean), (r2v7 boolean) binds: [B:3:0x0005, B:27:0x004c, B:36:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC41055u(String str, int i11, long j11, String str2, String str3, Type type, Class cls, Field field, Method method) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        super(str, i11, j11, str2, str3, type, cls, field, method);
        boolean z15 = false;
        if (str2 != null) {
            z12 = true;
            switch (str2) {
                case "millis":
                    z15 = true;
                    z11 = false;
                    z12 = false;
                    z14 = false;
                    z13 = false;
                    break;
                case "unixtime":
                    z11 = true;
                    z12 = false;
                    z14 = false;
                    z13 = false;
                    break;
                case "yyyy-MM-dd HH:mm:ss":
                    z11 = false;
                    z12 = false;
                    z14 = false;
                    z13 = true;
                    break;
                case "yyyyMMddHHmmss":
                    z11 = false;
                    z12 = false;
                    z14 = true;
                    z13 = false;
                    break;
                case "iso8601":
                    z11 = false;
                    z14 = false;
                    z13 = false;
                    break;
                default:
                    z11 = false;
                    z12 = false;
                    z14 = false;
                    z13 = false;
                    break;
            }
        }
        this.f149185w = z15;
        this.f149186x = z12;
        this.f149180A = z11;
        this.f149187y = z14;
        this.f149188z = z13;
    }
}
