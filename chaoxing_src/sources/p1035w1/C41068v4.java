package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.v4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41068v4 extends C40939f3.a {

    /* renamed from: b */
    public static final C41068v4 f149207b = new C41068v4();

    /* renamed from: c */
    public static final byte[] f149208c = C3873i.m10550H("[I");

    /* renamed from: d */
    public static final long f149209d = C4279x.m11246a("[I");

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
        } else {
            jSONWriter.mo10245P1((int[]) obj);
        }
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        if (jSONWriter.m10234H0(obj, type)) {
            jSONWriter.mo10328w2(f149208c, f149209d);
        }
        jSONWriter.mo10245P1((int[]) obj);
    }
}
