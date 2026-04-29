package p379w1;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.m4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7563m4 extends C7506f3.a {

    /* renamed from: b */
    public static final C7563m4 f23407b = new C7563m4();

    /* renamed from: c */
    public static final byte[] f23408c = C3347i.m7268H("[D");

    /* renamed from: d */
    public static final long f23409d = C3753x.m7964a("[D");

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        jSONWriter.mo6949F1((double[]) obj);
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (jSONWriter.m6952H0(obj, type)) {
            jSONWriter.mo7046w2(f23408c, f23409d);
        }
        jSONWriter.mo6949F1((double[]) obj);
    }
}
