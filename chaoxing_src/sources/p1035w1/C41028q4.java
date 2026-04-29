package p1035w1;

import com.alibaba.fastjson2.C3865g;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4264p;
import com.alibaba.fastjson2.util.C4266q;
import com.alibaba.fastjson2.util.C4268r;
import com.alibaba.fastjson2.util.C4270s;
import com.alibaba.fastjson2.util.C4281z;
import java.lang.reflect.Type;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import p002a1.InterfaceC0032g0;
import p002a1.InterfaceC0040o;
import p002a1.InterfaceC0047v;
import p002a1.InterfaceC0049x;
import p002a1.InterfaceC0050y;
import p1141z0.AbstractC41820b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.q4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41028q4 extends AbstractC41820b implements InterfaceC41010o2 {

    /* renamed from: o */
    public static final C41028q4 f149156o = new C41028q4(null, null);

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        long j12;
        JSONWriter jSONWriter2 = jSONWriter;
        if (obj == null) {
            jSONWriter2.mo10277g2();
            return;
        }
        JSONWriter.C3839a c3839aM10265c0 = jSONWriter2.m10265c0();
        String strM10356h = this.f151775b;
        if (strM10356h == null) {
            strM10356h = c3839aM10265c0.m10356h();
        }
        Instant instantM10535a = C3865g.m10535a(obj);
        if (strM10356h == null) {
            jSONWriter2.mo10241L1(instantM10535a);
            return;
        }
        boolean z11 = this.f151783j || (c3839aM10265c0.m10337A() && this.f151775b == null);
        if (this.f151784k || z11 || this.f151786m || this.f151785l) {
            ZoneId zoneIdM10367s = c3839aM10265c0.m10367s();
            long epochSecond = instantM10535a.getEpochSecond() + ((zoneIdM10367s == C4281z.f8983h || zoneIdM10367s.getRules() == C4281z.f8984i) ? C4281z.m11264j(r5) : zoneIdM10367s.getRules().getOffset(instantM10535a).getTotalSeconds());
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
            if (z11) {
                jSONWriter2.mo10333y1(i15, i13, i14, i16, i17, i18);
                return;
            }
            if (this.f151784k) {
                jSONWriter.mo10330x1(i15, i13, i14, i16, i17, i18);
                return;
            }
            jSONWriter2 = jSONWriter;
            if (this.f151785l) {
                jSONWriter2.mo10220A1(i15, i13, i14);
                return;
            } else if (this.f151786m) {
                jSONWriter2.mo10222B1(i15, i13, i14);
                return;
            }
        }
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(instantM10535a, c3839aM10265c0.m10367s());
        if (this.f151776c || (this.f151775b == null && c3839aM10265c0.m10372x())) {
            jSONWriter2.mo10246Q1(zonedDateTimeOfInstant.toInstant().toEpochMilli() / 1000);
            return;
        }
        if (this.f151777d || (this.f151775b == null && c3839aM10265c0.m10371w())) {
            jSONWriter2.mo10246Q1(zonedDateTimeOfInstant.toInstant().toEpochMilli());
            return;
        }
        int year = zonedDateTimeOfInstant.getYear();
        if (year >= 0 && year <= 9999) {
            if (this.f151778e || (this.f151775b == null && c3839aM10265c0.m10370v())) {
                jSONWriter2.mo10336z1(year, zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), zonedDateTimeOfInstant.getNano() / 1000000, zonedDateTimeOfInstant.getOffset().getTotalSeconds(), true);
                return;
            } else if (this.f151786m) {
                jSONWriter2.mo10222B1(year, zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth());
                return;
            } else if (this.f151785l) {
                jSONWriter2.mo10220A1(year, zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth());
                return;
            }
        }
        DateTimeFormatter dateTimeFormatterM169105T = m169105T();
        if (dateTimeFormatterM169105T == null) {
            dateTimeFormatterM169105T = c3839aM10265c0.m10357i();
        }
        if (dateTimeFormatterM169105T == null) {
            jSONWriter2.mo10334y2(zonedDateTimeOfInstant);
        } else {
            jSONWriter2.mo10305p2(dateTimeFormatterM169105T.format(zonedDateTimeOfInstant));
        }
    }

    public C41028q4(String str, Locale locale) {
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
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        jSONWriter.mo10241L1(C3865g.m10535a(obj));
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
