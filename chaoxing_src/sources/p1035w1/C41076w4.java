package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.w4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41076w4 extends C40939f3.a {

    /* renamed from: c */
    public static final C41076w4 f149216c = new C41076w4(null);

    /* renamed from: b */
    public final Class f149217b;

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.m10280h2();
            return;
        }
        long jLongValue = ((Number) obj).longValue();
        jSONWriter.mo10246Q1(jLongValue);
        if (jLongValue < -2147483648L || jLongValue > 2147483647L || ((jSONWriter.m10272f0() | j11) & JSONWriter.Feature.WriteClassName.mask) == 0 || type == Short.class || type == Short.TYPE) {
            return;
        }
        jSONWriter.mo10287j2('L');
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.m10280h2();
        } else {
            jSONWriter.mo10246Q1(((Long) obj).longValue());
        }
    }

    public C41076w4(Class cls) {
        this.f149217b = cls;
    }
}
