package p379w1;

import anet.channel.strategy.dispatch.DispatchConstants;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3738p;
import com.alibaba.fastjson2.util.C3740q;
import com.alibaba.fastjson2.util.C3742r;
import com.alibaba.fastjson2.util.C3744s;
import com.alibaba.fastjson2.util.C3755z;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC7622u<T> extends AbstractC7494e<T> {

    /* renamed from: C */
    public static AtomicReferenceFieldUpdater<AbstractC7622u, byte[]> f23521C = AtomicReferenceFieldUpdater.newUpdater(AbstractC7622u.class, byte[].class, DispatchConstants.TIMESTAMP);

    /* renamed from: D */
    public static AtomicReferenceFieldUpdater<AbstractC7622u, char[]> f23522D = AtomicReferenceFieldUpdater.newUpdater(AbstractC7622u.class, char[].class, "u");

    /* renamed from: A */
    public final boolean f23523A;

    /* renamed from: B */
    public InterfaceC7577o2 f23524B;

    /* renamed from: t */
    public volatile byte[] f23525t;

    /* renamed from: u */
    public volatile char[] f23526u;

    /* renamed from: v */
    public DateTimeFormatter f23527v;

    /* renamed from: w */
    public final boolean f23528w;

    /* renamed from: x */
    public final boolean f23529x;

    /* renamed from: y */
    public final boolean f23530y;

    /* renamed from: z */
    public final boolean f23531z;

    /* renamed from: R */
    public DateTimeFormatter m25124R() {
        String str;
        if (this.f23527v == null && (str = this.f23248f) != null && !this.f23528w && !this.f23529x && !this.f23523A) {
            this.f23527v = DateTimeFormatter.ofPattern(str);
        }
        return this.f23527v;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: h */
    public InterfaceC7577o2 mo25019h(JSONWriter jSONWriter, Class cls) {
        if (cls != this.f23245c) {
            return jSONWriter.m7008l0(cls);
        }
        C7484c7 c7484c7M7083q = jSONWriter.m6983c0().m7083q();
        if (this.f23524B == null) {
            if ((c7484c7M7083q.f23224f & 16) == 0) {
                if (this.f23248f == null) {
                    C7547k4 c7547k4 = C7547k4.f23357o;
                    this.f23524B = c7547k4;
                    return c7547k4;
                }
                C7547k4 c7547k42 = new C7547k4(this.f23248f, null);
                this.f23524B = c7547k42;
                return c7547k42;
            }
            this.f23524B = c7484c7M7083q.m24972i(cls, cls, false);
        }
        return this.f23524B;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: m */
    public boolean mo25022m() {
        return this.f23529x;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: n */
    public boolean mo25023n() {
        return this.f23528w;
    }

    @Override // p379w1.AbstractC7494e
    /* renamed from: u */
    public void mo25029u(JSONWriter jSONWriter, long j9) {
        long j10;
        long j11;
        int year;
        if (jSONWriter.mo7044w0()) {
            m25005B(jSONWriter);
            jSONWriter.mo6970W1(j9);
            return;
        }
        JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
        if (this.f23523A || (this.f23248f == null && c3313aM6983c0.m7090x())) {
            m25005B(jSONWriter);
            jSONWriter.mo6964Q1(j9 / 1000);
            return;
        }
        if (this.f23528w || (this.f23248f == null && c3313aM6983c0.m7089w())) {
            m25005B(jSONWriter);
            jSONWriter.mo6964Q1(j9);
            return;
        }
        ZoneId zoneIdM7085s = c3313aM6983c0.m7085s();
        String strM7074h = this.f23248f;
        if (strM7074h == null) {
            strM7074h = c3313aM6983c0.m7074h();
        }
        boolean z9 = this.f23531z || (c3313aM6983c0.m7055A() && this.f23248f == null);
        if (strM7074h == null || this.f23530y || z9) {
            long jM7894a = C3742r.m7894a(j9, 1000L) + ((zoneIdM7085s == C3755z.f7256h || zoneIdM7085s.getRules() == C3755z.f7257i) ? C3755z.m7982j(r11) : zoneIdM7085s.getRules().getOffset(Instant.ofEpochMilli(j9)).getTotalSeconds());
            long jM7894a2 = C3742r.m7894a(jM7894a, 86400L);
            int iM7896a = (int) C3744s.m7896a(jM7894a, 86400L);
            long j12 = 719468 + jM7894a2;
            if (j12 < 0) {
                j10 = 1;
                long j13 = ((jM7894a2 + 719469) / 146097) - 1;
                j11 = j13 * 400;
                j12 += (-j13) * 146097;
            } else {
                j10 = 1;
                j11 = 0;
            }
            long j14 = ((j12 * 400) + 591) / 146097;
            long j15 = j12 - ((((j14 * 365) + (j14 / 4)) - (j14 / 100)) + (j14 / 400));
            if (j15 < 0) {
                j14 -= j10;
                j15 = j12 - ((((365 * j14) + (j14 / 4)) - (j14 / 100)) + (j14 / 400));
            }
            long j16 = j14 + j11;
            int i9 = (int) j15;
            int i10 = ((i9 * 5) + 2) / InterfaceC5687r.f17488G0;
            int i11 = ((i10 + 2) % 12) + 1;
            int i12 = (i9 - (((i10 * 306) + 5) / 10)) + 1;
            long j17 = j16 + (i10 / 10);
            if (j17 < -999999999 || j17 > 999999999) {
                C3740q.m7892a();
                throw C3738p.m7890a("Invalid year " + j17);
            }
            int i13 = (int) j17;
            long j18 = iM7896a;
            if (j18 < 0 || j18 > 86399) {
                C3740q.m7892a();
                throw C3738p.m7890a("Invalid secondOfDay " + j18);
            }
            int i14 = (int) (j18 / 3600);
            long j19 = j18 - (i14 * 3600);
            int i15 = (int) (j19 / 60);
            int i16 = (int) (j19 - (i15 * 60));
            if (i13 >= 0 && i13 <= 9999) {
                if (this.f23530y) {
                    m25005B(jSONWriter);
                    jSONWriter.mo7048x1(i13, i11, i12, i14, i15, i16);
                    return;
                }
                if (z9) {
                    m25005B(jSONWriter);
                    jSONWriter.mo7051y1(i13, i11, i12, i14, i15, i16);
                    return;
                }
                int iM7896a2 = (int) C3744s.m7896a(j9, 1000L);
                if (iM7896a2 == 0) {
                    m25005B(jSONWriter);
                    jSONWriter.mo7051y1(i13, i11, i12, i14, i15, i16);
                    return;
                } else {
                    int totalSeconds = c3313aM6983c0.m7085s().getRules().getOffset(Instant.ofEpochMilli(j9)).getTotalSeconds();
                    m25005B(jSONWriter);
                    jSONWriter.mo7054z1(i13, i11, i12, i14, i15, i16, iM7896a2, totalSeconds, false);
                    return;
                }
            }
        }
        m25005B(jSONWriter);
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(j9), zoneIdM7085s);
        if ((this.f23529x || (c3313aM6983c0.m7088v() && this.f23248f == null)) && (year = zonedDateTimeOfInstant.getYear()) >= 0 && year <= 9999) {
            jSONWriter.mo7054z1(year, zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), zonedDateTimeOfInstant.getNano() / 1000000, zonedDateTimeOfInstant.getOffset().getTotalSeconds(), true);
            return;
        }
        DateTimeFormatter dateTimeFormatterM25124R = m25124R();
        if (dateTimeFormatterM25124R == null) {
            dateTimeFormatterM25124R = c3313aM6983c0.m7075i();
        }
        jSONWriter.mo7023p2(dateTimeFormatterM25124R.format(zonedDateTimeOfInstant));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061 A[PHI: r2
  0x0061: PHI (r2v2 boolean) = (r2v1 boolean), (r2v1 boolean), (r2v7 boolean) binds: [B:3:0x0005, B:27:0x004c, B:36:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC7622u(String str, int i9, long j9, String str2, String str3, Type type, Class cls, Field field, Method method) {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        super(str, i9, j9, str2, str3, type, cls, field, method);
        boolean z13 = false;
        if (str2 != null) {
            z10 = true;
            switch (str2) {
                case "millis":
                    z13 = true;
                    z9 = false;
                    z10 = false;
                    z12 = false;
                    z11 = false;
                    break;
                case "unixtime":
                    z9 = true;
                    z10 = false;
                    z12 = false;
                    z11 = false;
                    break;
                case "yyyy-MM-dd HH:mm:ss":
                    z9 = false;
                    z10 = false;
                    z12 = false;
                    z11 = true;
                    break;
                case "yyyyMMddHHmmss":
                    z9 = false;
                    z10 = false;
                    z12 = true;
                    z11 = false;
                    break;
                case "iso8601":
                    z9 = false;
                    z12 = false;
                    z11 = false;
                    break;
                default:
                    z9 = false;
                    z10 = false;
                    z12 = false;
                    z11 = false;
                    break;
            }
        }
        this.f23528w = z13;
        this.f23529x = z10;
        this.f23523A = z9;
        this.f23530y = z12;
        this.f23531z = z11;
    }
}
