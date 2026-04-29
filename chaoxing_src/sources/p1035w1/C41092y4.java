package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.y4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41092y4 extends C40939f3.a {

    /* renamed from: b */
    public static final C41092y4 f149230b = new C41092y4();

    /* renamed from: c */
    public static final byte[] f149231c = C3873i.m10550H("[J");

    /* renamed from: d */
    public static final long f149232d = C4279x.m11246a("[J");

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        InterfaceC41010o2 interfaceC41010o2M10361m = (jSONWriter.m10265c0().m10365q().f148881f & 4) != 0 ? jSONWriter.m10265c0().m10361m(Long.class) : null;
        long[] jArr = (long[]) obj;
        if (interfaceC41010o2M10361m == null || interfaceC41010o2M10361m == C41052t4.f149177b) {
            jSONWriter.mo10247R1(jArr);
            return;
        }
        jSONWriter.mo10268d1();
        for (int i11 = 0; i11 < jArr.length; i11++) {
            if (i11 != 0) {
                jSONWriter.mo10327w1();
            }
            interfaceC41010o2M10361m.mo9787c(jSONWriter, Long.valueOf(jArr[i11]), Integer.valueOf(i11), Long.TYPE, j11);
        }
        jSONWriter.mo10278h();
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.mo10277g2();
            return;
        }
        if (jSONWriter.m10234H0(obj, type)) {
            jSONWriter.mo10328w2(f149231c, f149232d);
        }
        jSONWriter.mo10247R1((long[]) obj);
    }
}
