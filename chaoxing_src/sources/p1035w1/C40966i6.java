package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.Optional;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.i6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40966i6 extends C40939f3.a {

    /* renamed from: f */
    public static final C40966i6 f148987f = new C40966i6(null, null);

    /* renamed from: b */
    public Type f148988b;

    /* renamed from: c */
    public long f148989c;

    /* renamed from: d */
    public final String f148990d;

    /* renamed from: e */
    public final Locale f148991e;

    /* renamed from: a */
    public static C40966i6 m166116a(String str, Locale locale) {
        return str == null ? f148987f : new C40966i6(str, locale);
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        Optional optionalM166110a = C40942f6.m166110a(obj);
        if (!optionalM166110a.isPresent()) {
            jSONWriter.mo10277g2();
            return;
        }
        Object obj3 = optionalM166110a.get();
        Class<?> cls = obj3.getClass();
        String str = this.f148990d;
        InterfaceC41010o2 interfaceC41010o2M166060i = str != null ? AbstractC40927e.m166060i(null, null, str, this.f148991e, cls) : null;
        if (interfaceC41010o2M166060i == null) {
            interfaceC41010o2M166060i = jSONWriter.m10290l0(cls);
        }
        interfaceC41010o2M166060i.mo9787c(jSONWriter, obj3, obj2, this.f148988b, this.f148989c);
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        Optional optionalM166110a = C40942f6.m166110a(obj);
        if (!optionalM166110a.isPresent()) {
            jSONWriter.mo10277g2();
        } else {
            Object obj3 = optionalM166110a.get();
            jSONWriter.m10290l0(obj3.getClass()).mo9791m(jSONWriter, obj3, obj2, null, j11);
        }
    }

    public C40966i6(String str, Locale locale) {
        this.f148990d = str;
        this.f148991e = locale;
    }
}
