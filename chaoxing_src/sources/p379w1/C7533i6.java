package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.Optional;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.i6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7533i6 extends C7506f3.a {

    /* renamed from: f */
    public static final C7533i6 f23330f = new C7533i6(null, null);

    /* renamed from: b */
    public Type f23331b;

    /* renamed from: c */
    public long f23332c;

    /* renamed from: d */
    public final String f23333d;

    /* renamed from: e */
    public final Locale f23334e;

    /* renamed from: a */
    public static C7533i6 m25060a(String str, Locale locale) {
        return str == null ? f23330f : new C7533i6(str, locale);
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        Optional optionalM25054a = C7509f6.m25054a(obj);
        if (!optionalM25054a.isPresent()) {
            jSONWriter.mo6995g2();
            return;
        }
        Object obj3 = optionalM25054a.get();
        Class<?> cls = obj3.getClass();
        String str = this.f23333d;
        InterfaceC7577o2 interfaceC7577o2M25004i = str != null ? AbstractC7494e.m25004i(null, null, str, this.f23334e, cls) : null;
        if (interfaceC7577o2M25004i == null) {
            interfaceC7577o2M25004i = jSONWriter.m7008l0(cls);
        }
        interfaceC7577o2M25004i.mo6499c(jSONWriter, obj3, obj2, this.f23331b, this.f23332c);
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        Optional optionalM25054a = C7509f6.m25054a(obj);
        if (!optionalM25054a.isPresent()) {
            jSONWriter.mo6995g2();
        } else {
            Object obj3 = optionalM25054a.get();
            jSONWriter.m7008l0(obj3.getClass()).mo6503m(jSONWriter, obj3, obj2, null, j9);
        }
    }

    public C7533i6(String str, Locale locale) {
        this.f23333d = str;
        this.f23334e = locale;
    }
}
