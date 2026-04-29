package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.Currency;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.j4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40972j4 extends C40939f3.a {

    /* renamed from: c */
    public static final C40972j4 f149000c = new C40972j4(null);

    /* renamed from: d */
    public static final C40972j4 f149001d = new C40972j4(null);

    /* renamed from: e */
    public static final byte[] f149002e = C3873i.m10550H(C4271s0.m11196l(Currency.class));

    /* renamed from: f */
    public static final long f149003f = C4279x.m11246a(C4271s0.m11196l(Currency.class));

    /* renamed from: b */
    public final Class f149004b;

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        Currency currency = (Currency) obj;
        if (jSONWriter.m10228E0(currency) && this.f149004b == null) {
            jSONWriter.mo10328w2(f149002e, f149003f);
        }
        jSONWriter.mo10305p2(currency.getCurrencyCode());
    }

    public C40972j4(Class cls) {
        this.f149004b = cls;
    }

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (jSONWriter.mo10326w0()) {
            mo9791m(jSONWriter, obj, obj2, type, j11);
        } else if (obj == null) {
            jSONWriter.mo10277g2();
        } else {
            jSONWriter.mo10305p2(((Currency) obj).getCurrencyCode());
        }
    }
}
