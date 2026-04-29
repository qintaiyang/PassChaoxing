package p379w1;

import a1.g0;
import a1.o;
import a1.v;
import a1.x;
import a1.y;
import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import p408z0.AbstractC7864b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.e4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7499e4 extends AbstractC7864b implements InterfaceC7577o2 {

    /* renamed from: o */
    public static final C7499e4 f23274o = new C7499e4(null, null);

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
        long timeInMillis = ((Calendar) obj).getTimeInMillis();
        if (this.f24516c || (this.f24515b == null && c3313aM6983c0.m7090x())) {
            jSONWriter.mo6964Q1(timeInMillis / 1000);
            return;
        }
        String str = this.f24515b;
        if (str == null && str == null && c3313aM6983c0.m7089w()) {
            jSONWriter.mo6964Q1(timeInMillis);
            return;
        }
        ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(timeInMillis), c3313aM6983c0.m7085s());
        int totalSeconds = zonedDateTimeOfInstant.getOffset().getTotalSeconds();
        int year = zonedDateTimeOfInstant.getYear();
        if (year >= 0 && year <= 9999) {
            if (this.f24515b == null && c3313aM6983c0.m7088v()) {
                jSONWriter.mo7054z1(year, zonedDateTimeOfInstant.getMonthValue(), zonedDateTimeOfInstant.getDayOfMonth(), zonedDateTimeOfInstant.getHour(), zonedDateTimeOfInstant.getMinute(), zonedDateTimeOfInstant.getSecond(), zonedDateTimeOfInstant.getNano() / 1000000, totalSeconds, true);
                return;
            }
            String strM7074h = this.f24515b;
            if (strM7074h == null) {
                strM7074h = c3313aM6983c0.m7074h();
            }
            if (strM7074h == null) {
                int monthValue = zonedDateTimeOfInstant.getMonthValue();
                int dayOfMonth = zonedDateTimeOfInstant.getDayOfMonth();
                int hour = zonedDateTimeOfInstant.getHour();
                int minute = zonedDateTimeOfInstant.getMinute();
                int second = zonedDateTimeOfInstant.getSecond();
                int nano = zonedDateTimeOfInstant.getNano();
                if (nano == 0) {
                    jSONWriter.mo7051y1(year, monthValue, dayOfMonth, hour, minute, second);
                    return;
                } else {
                    jSONWriter.mo7054z1(year, monthValue, dayOfMonth, hour, minute, second, nano / 1000000, totalSeconds, false);
                    return;
                }
            }
        }
        DateTimeFormatter dateTimeFormatterM25934T = this.f24515b != null ? m25934T() : c3313aM6983c0.m7075i();
        if (dateTimeFormatterM25934T == null) {
            jSONWriter.mo7052y2(zonedDateTimeOfInstant);
        } else {
            jSONWriter.mo7023p2(dateTimeFormatterM25934T.format(zonedDateTimeOfInstant));
        }
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo6995g2();
        } else {
            jSONWriter.mo6970W1(((Calendar) obj).getTimeInMillis());
        }
    }

    public C7499e4(String str, Locale locale) {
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
