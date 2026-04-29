package p379w1;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.y4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7659y4 extends C7506f3.a {

    /* renamed from: b */
    public static final C7659y4 f23573b = new C7659y4();

    /* renamed from: c */
    public static final byte[] f23574c = C3347i.m7268H("[J");

    /* renamed from: d */
    public static final long f23575d = C3753x.m7964a("[J");

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        InterfaceC7577o2 interfaceC7577o2M7079m = (jSONWriter.m6983c0().m7083q().f23224f & 4) != 0 ? jSONWriter.m6983c0().m7079m(Long.class) : null;
        long[] jArr = (long[]) obj;
        if (interfaceC7577o2M7079m == null || interfaceC7577o2M7079m == C7619t4.f23520b) {
            jSONWriter.mo6965R1(jArr);
            return;
        }
        jSONWriter.mo6986d1();
        for (int i9 = 0; i9 < jArr.length; i9++) {
            if (i9 != 0) {
                jSONWriter.mo7045w1();
            }
            interfaceC7577o2M7079m.mo6499c(jSONWriter, Long.valueOf(jArr[i9]), Integer.valueOf(i9), Long.TYPE, j9);
        }
        jSONWriter.mo6996h();
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        if (jSONWriter.m6952H0(obj, type)) {
            jSONWriter.mo7046w2(f23574c, f23575d);
        }
        jSONWriter.mo6965R1((long[]) obj);
    }
}
