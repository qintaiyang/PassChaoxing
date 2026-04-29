package p379w1;

import a1.g0;
import a1.o;
import a1.v;
import a1.x;
import a1.y;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3738p;
import com.alibaba.fastjson2.util.C3740q;
import com.alibaba.fastjson2.util.C3742r;
import com.alibaba.fastjson2.util.C3744s;
import com.alibaba.fastjson2.util.C3755z;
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
import p179d1.InterfaceC5687r;
import p408z0.AbstractC7864b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.k4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7547k4 extends AbstractC7864b implements InterfaceC7577o2 {

    /* renamed from: o */
    public static final C7547k4 f23357o = new C7547k4(null, null);

    /* renamed from: p */
    public static final char[] f23358p = "new Date(".toCharArray();

    /* renamed from: q */
    public static final byte[] f23359q;

    /* renamed from: r */
    public static final char[] f23360r;

    /* renamed from: s */
    public static final byte[] f23361s;

    static {
        Charset charset = StandardCharsets.UTF_8;
        f23359q = "new Date(".getBytes(charset);
        f23360r = "{\"@type\":\"java.sql.Date\",\"val\":".toCharArray();
        f23361s = "{\"@type\":\"java.sql.Date\",\"val\":".getBytes(charset);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        String strM7074h;
        JSONWriter.C3313a c3313a;
        Date date;
        long j10;
        byte[] bArr;
        char[] cArr;
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
        Date date2 = (Date) obj;
        long time = date2.getTime();
        if (jSONWriter.m6952H0(obj, type)) {
            char c10 = '}';
            if (jSONWriter.mo7053z0()) {
                if ("java.sql.Date".equals(date2.getClass().getName())) {
                    cArr = f23360r;
                } else {
                    cArr = f23358p;
                    c10 = ')';
                }
                jSONWriter.mo7013m2(cArr);
            } else {
                if ("java.sql.Date".equals(date2.getClass().getName())) {
                    bArr = f23361s;
                } else {
                    bArr = f23359q;
                    c10 = ')';
                }
                jSONWriter.mo7010l2(bArr);
            }
            jSONWriter.mo6964Q1(time);
            jSONWriter.mo7005j2(c10);
            return;
        }
        if (this.f24517d || (this.f24515b == null && c3313aM6983c0.m7089w())) {
            jSONWriter.mo6964Q1(time);
            return;
        }
        if (this.f24516c || (this.f24515b == null && c3313aM6983c0.m7090x())) {
            jSONWriter.mo6964Q1(time / 1000);
            return;
        }
        ZoneId zoneIdM7085s = c3313aM6983c0.m7085s();
        ZoneId zoneId = C3755z.f7256h;
        int iM7982j = (zoneIdM7085s == zoneId || zoneIdM7085s.getRules() == C3755z.f7257i) ? C3755z.m7982j(C3742r.m7894a(time, 1000L)) : (zoneIdM7085s == ZoneOffset.UTC || "UTC".equals(zoneIdM7085s.getId())) ? 0 : ZonedDateTime.ofInstant(Instant.ofEpochMilli(time), zoneIdM7085s).getOffset().getTotalSeconds();
        boolean z9 = this.f24518e || c3313aM6983c0.m7088v();
        if (z9) {
            strM7074h = null;
        } else {
            strM7074h = this.f24515b;
            if (strM7074h == null) {
                strM7074h = c3313aM6983c0.m7074h();
            }
        }
        if (strM7074h == null) {
            long jM7894a = C3742r.m7894a(time, 1000L) + ((zoneIdM7085s == zoneId || zoneIdM7085s.getRules() == C3755z.f7257i) ? C3755z.m7982j(r15) : zoneIdM7085s.getRules().getOffset(Instant.ofEpochMilli(time)).getTotalSeconds());
            long jM7894a2 = C3742r.m7894a(jM7894a, 86400L);
            int iM7896a = (int) C3744s.m7896a(jM7894a, 86400L);
            long j11 = jM7894a2 + 719468;
            if (j11 < 0) {
                c3313a = c3313aM6983c0;
                date = date2;
                long j12 = ((jM7894a2 + 719469) / 146097) - 1;
                j10 = j12 * 400;
                j11 += (-j12) * 146097;
            } else {
                c3313a = c3313aM6983c0;
                date = date2;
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
            long j15 = j13 + j10 + (i10 / 10);
            if (j15 < -999999999 || j15 > 999999999) {
                C3740q.m7892a();
                throw C3738p.m7890a("Invalid year " + j15);
            }
            int i13 = (int) j15;
            long j16 = iM7896a;
            if (j16 < 0 || j16 > 86399) {
                C3740q.m7892a();
                throw C3738p.m7890a("Invalid secondOfDay " + j16);
            }
            int i14 = (int) (j16 / 3600);
            long j17 = j16 - (i14 * 3600);
            int i15 = (int) (j17 / 60);
            int i16 = (int) (j17 - (i15 * 60));
            if (i13 >= 0 && i13 <= 9999) {
                int iM7896a2 = (int) C3744s.m7896a(time, 1000L);
                if (iM7896a2 != 0 || z9) {
                    jSONWriter.mo7054z1(i13, i11, i12, i14, i15, i16, iM7896a2, iM7982j, z9);
                    return;
                }
                if (i14 == 0 && i15 == 0 && i16 == 0 && "java.sql.Date".equals(date.getClass().getName())) {
                    jSONWriter.mo6938A1(i13, i11, i12);
                    return;
                } else {
                    jSONWriter.mo7051y1(i13, i11, i12, i14, i15, i16);
                    return;
                }
            }
        } else {
            c3313a = c3313aM6983c0;
        }
        jSONWriter.mo7023p2((this.f24515b != null ? m25934T() : c3313a.m7075i()).format(ZonedDateTime.ofInstant(Instant.ofEpochMilli(time), zoneIdM7085s)));
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo6995g2();
        } else {
            jSONWriter.mo6970W1(((Date) obj).getTime());
        }
    }

    public C7547k4(String str, Locale locale) {
        super(str, locale);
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
    public /* synthetic */ void mo6495M(v vVar) {
        C7470b2.m24948g(this, vVar);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: N */
    public /* synthetic */ AbstractC7494e mo6496N(long j9) {
        return C7470b2.m24943b(this, j9);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: R */
    public /* synthetic */ void mo6497R(o oVar) {
        C7470b2.m24947f(this, oVar);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: b */
    public /* synthetic */ long mo6498b() {
        return C7470b2.m24942a(this);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: h */
    public /* synthetic */ void mo6500h(g0 g0Var) {
        C7470b2.m24951j(this, g0Var);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: j */
    public /* synthetic */ void mo6501j(y yVar) {
        C7470b2.m24950i(this, yVar);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: l */
    public /* synthetic */ void mo6502l(JSONWriter jSONWriter, Object obj) {
        C7470b2.m24958q(this, jSONWriter, obj);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: o */
    public /* synthetic */ void mo6504o(x xVar) {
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
