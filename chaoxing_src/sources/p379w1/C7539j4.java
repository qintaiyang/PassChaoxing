package p379w1;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import java.util.Currency;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.j4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7539j4 extends C7506f3.a {

    /* renamed from: c */
    public static final C7539j4 f23343c = new C7539j4(null);

    /* renamed from: d */
    public static final C7539j4 f23344d = new C7539j4(null);

    /* renamed from: e */
    public static final byte[] f23345e = C3347i.m7268H(C3745s0.m7914l(Currency.class));

    /* renamed from: f */
    public static final long f23346f = C3753x.m7964a(C3745s0.m7914l(Currency.class));

    /* renamed from: b */
    public final Class f23347b;

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        Currency currency = (Currency) obj;
        if (jSONWriter.m6946E0(currency) && this.f23347b == null) {
            jSONWriter.mo7046w2(f23345e, f23346f);
        }
        jSONWriter.mo7023p2(currency.getCurrencyCode());
    }

    public C7539j4(Class cls) {
        this.f23347b = cls;
    }

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (jSONWriter.mo7044w0()) {
            mo6503m(jSONWriter, obj, obj2, type, j9);
        } else if (obj == null) {
            jSONWriter.mo6995g2();
        } else {
            jSONWriter.mo7023p2(((Currency) obj).getCurrencyCode());
        }
    }
}
