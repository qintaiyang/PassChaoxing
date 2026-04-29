package p1035w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.l4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40988l4 extends C40939f3.a {

    /* renamed from: b */
    public static final C40988l4 f149031b = new C40988l4();

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        jSONWriter.mo10229E1(((Double) obj).doubleValue());
        if (((jSONWriter.m10272f0() | j11) & JSONWriter.Feature.WriteClassName.mask) == 0 || type == Double.class || type == Double.TYPE) {
            return;
        }
        jSONWriter.mo10287j2('D');
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
        } else {
            jSONWriter.mo10229E1(((Double) obj).doubleValue());
        }
    }
}
