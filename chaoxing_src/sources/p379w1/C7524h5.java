package p379w1;

import a1.g0;
import a1.o;
import a1.v;
import a1.x;
import a1.y;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3719f0;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import p408z0.AbstractC7864b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.h5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7524h5 extends AbstractC7864b implements InterfaceC7577o2 {

    /* renamed from: o */
    public static final C7524h5 f23310o = new C7524h5(null, null);

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        JSONWriter.C3313a c3313aM6983c0 = jSONWriter.m6983c0();
        LocalDateTime localDateTimeM7865a = C3719f0.m7865a(obj);
        if (this.f24516c || (this.f24515b == null && c3313aM6983c0.m7090x())) {
            jSONWriter.mo6964Q1(localDateTimeM7865a.atZone(c3313aM6983c0.m7085s()).toInstant().toEpochMilli() / 1000);
            return;
        }
        if (this.f24517d || (this.f24515b == null && c3313aM6983c0.m7089w())) {
            jSONWriter.mo6964Q1(localDateTimeM7865a.atZone(c3313aM6983c0.m7085s()).toInstant().toEpochMilli());
            return;
        }
        int year = localDateTimeM7865a.getYear();
        if (year >= 0 && year <= 9999) {
            if (this.f24518e || (this.f24515b == null && c3313aM6983c0.m7088v())) {
                jSONWriter.mo7054z1(year, localDateTimeM7865a.getMonthValue(), localDateTimeM7865a.getDayOfMonth(), localDateTimeM7865a.getHour(), localDateTimeM7865a.getMinute(), localDateTimeM7865a.getSecond(), localDateTimeM7865a.getNano() / 1000000, c3313aM6983c0.m7085s().getRules().getOffset(localDateTimeM7865a).getTotalSeconds(), true);
                return;
            }
            if (this.f24523j) {
                jSONWriter.mo7051y1(year, localDateTimeM7865a.getMonthValue(), localDateTimeM7865a.getDayOfMonth(), localDateTimeM7865a.getHour(), localDateTimeM7865a.getMinute(), localDateTimeM7865a.getSecond());
                return;
            }
            if (this.f24524k) {
                jSONWriter.mo7048x1(year, localDateTimeM7865a.getMonthValue(), localDateTimeM7865a.getDayOfMonth(), localDateTimeM7865a.getHour(), localDateTimeM7865a.getMinute(), localDateTimeM7865a.getSecond());
                return;
            } else if (this.f24526m) {
                jSONWriter.mo6940B1(year, localDateTimeM7865a.getMonthValue(), localDateTimeM7865a.getDayOfMonth());
                return;
            } else if (this.f24525l) {
                jSONWriter.mo6938A1(year, localDateTimeM7865a.getMonthValue(), localDateTimeM7865a.getDayOfMonth());
                return;
            }
        }
        DateTimeFormatter dateTimeFormatterM25934T = m25934T();
        if (dateTimeFormatterM25934T == null) {
            dateTimeFormatterM25934T = c3313aM6983c0.m7075i();
        }
        if (dateTimeFormatterM25934T == null) {
            jSONWriter.mo6968U1(localDateTimeM7865a);
        } else {
            jSONWriter.mo7023p2(dateTimeFormatterM25934T.format(localDateTimeM7865a));
        }
    }

    public C7524h5(String str, Locale locale) {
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
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        jSONWriter.mo6968U1(C3719f0.m7865a(obj));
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
