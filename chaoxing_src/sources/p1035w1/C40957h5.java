package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4245f0;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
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
/* renamed from: w1.h5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40957h5 extends AbstractC41820b implements InterfaceC41010o2 {

    /* renamed from: o */
    public static final C40957h5 f148967o = new C40957h5(null, null);

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        JSONWriter.C3839a c3839aM10265c0 = jSONWriter.m10265c0();
        LocalDateTime localDateTimeM11147a = C4245f0.m11147a(obj);
        if (this.f151776c || (this.f151775b == null && c3839aM10265c0.m10372x())) {
            jSONWriter.mo10246Q1(localDateTimeM11147a.atZone(c3839aM10265c0.m10367s()).toInstant().toEpochMilli() / 1000);
            return;
        }
        if (this.f151777d || (this.f151775b == null && c3839aM10265c0.m10371w())) {
            jSONWriter.mo10246Q1(localDateTimeM11147a.atZone(c3839aM10265c0.m10367s()).toInstant().toEpochMilli());
            return;
        }
        int year = localDateTimeM11147a.getYear();
        if (year >= 0 && year <= 9999) {
            if (this.f151778e || (this.f151775b == null && c3839aM10265c0.m10370v())) {
                jSONWriter.mo10336z1(year, localDateTimeM11147a.getMonthValue(), localDateTimeM11147a.getDayOfMonth(), localDateTimeM11147a.getHour(), localDateTimeM11147a.getMinute(), localDateTimeM11147a.getSecond(), localDateTimeM11147a.getNano() / 1000000, c3839aM10265c0.m10367s().getRules().getOffset(localDateTimeM11147a).getTotalSeconds(), true);
                return;
            }
            if (this.f151783j) {
                jSONWriter.mo10333y1(year, localDateTimeM11147a.getMonthValue(), localDateTimeM11147a.getDayOfMonth(), localDateTimeM11147a.getHour(), localDateTimeM11147a.getMinute(), localDateTimeM11147a.getSecond());
                return;
            }
            if (this.f151784k) {
                jSONWriter.mo10330x1(year, localDateTimeM11147a.getMonthValue(), localDateTimeM11147a.getDayOfMonth(), localDateTimeM11147a.getHour(), localDateTimeM11147a.getMinute(), localDateTimeM11147a.getSecond());
                return;
            } else if (this.f151786m) {
                jSONWriter.mo10222B1(year, localDateTimeM11147a.getMonthValue(), localDateTimeM11147a.getDayOfMonth());
                return;
            } else if (this.f151785l) {
                jSONWriter.mo10220A1(year, localDateTimeM11147a.getMonthValue(), localDateTimeM11147a.getDayOfMonth());
                return;
            }
        }
        DateTimeFormatter dateTimeFormatterM169105T = m169105T();
        if (dateTimeFormatterM169105T == null) {
            dateTimeFormatterM169105T = c3839aM10265c0.m10357i();
        }
        if (dateTimeFormatterM169105T == null) {
            jSONWriter.mo10250U1(localDateTimeM11147a);
        } else {
            jSONWriter.mo10305p2(dateTimeFormatterM169105T.format(localDateTimeM11147a));
        }
    }

    public C40957h5(String str, Locale locale) {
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
        jSONWriter.mo10250U1(C4245f0.m11147a(obj));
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
