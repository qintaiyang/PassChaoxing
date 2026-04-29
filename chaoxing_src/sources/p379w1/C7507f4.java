package p379w1;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.f4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7507f4 extends C7506f3.a {

    /* renamed from: b */
    public static final C7507f4 f23284b = new C7507f4();

    /* renamed from: c */
    public static final byte[] f23285c = C3347i.m7268H("[C");

    /* renamed from: d */
    public static final long f23286d = C3753x.m7964a("[C");

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        char[] cArr = (char[]) obj;
        if (jSONWriter.mo7053z0()) {
            jSONWriter.mo7027q2(cArr);
        } else {
            jSONWriter.mo7023p2(new String(cArr));
        }
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (jSONWriter.m6954I0(obj, type, j9)) {
            jSONWriter.mo7046w2(f23285c, f23286d);
        }
        jSONWriter.mo7027q2((char[]) obj);
    }
}
