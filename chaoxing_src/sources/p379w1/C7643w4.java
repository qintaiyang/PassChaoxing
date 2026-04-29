package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.w4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7643w4 extends C7506f3.a {

    /* renamed from: c */
    public static final C7643w4 f23559c = new C7643w4(null);

    /* renamed from: b */
    public final Class f23560b;

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.m6998h2();
            return;
        }
        long jLongValue = ((Number) obj).longValue();
        jSONWriter.mo6964Q1(jLongValue);
        if (jLongValue < -2147483648L || jLongValue > 2147483647L || ((jSONWriter.m6990f0() | j9) & JSONWriter.Feature.WriteClassName.mask) == 0 || type == Short.class || type == Short.TYPE) {
            return;
        }
        jSONWriter.mo7005j2('L');
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.m6998h2();
        } else {
            jSONWriter.mo6964Q1(((Long) obj).longValue());
        }
    }

    public C7643w4(Class cls) {
        this.f23560b = cls;
    }
}
