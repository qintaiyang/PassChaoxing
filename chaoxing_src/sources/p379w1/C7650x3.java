package p379w1;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicLong;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.x3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7650x3 extends C7506f3.a {

    /* renamed from: c */
    public static final C7650x3 f23564c = new C7650x3(null);

    /* renamed from: d */
    public static final byte[] f23565d = C3347i.m7268H("AtomicLong");

    /* renamed from: e */
    public static final long f23566e = C3753x.m7964a("AtomicLong");

    /* renamed from: b */
    public final Class f23567b;

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.m6998h2();
        } else {
            jSONWriter.mo6964Q1(((Number) obj).longValue());
        }
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.m6998h2();
            return;
        }
        AtomicLong atomicLong = (AtomicLong) obj;
        if (jSONWriter.m6952H0(atomicLong, type)) {
            jSONWriter.mo7046w2(f23565d, f23566e);
        }
        jSONWriter.mo6964Q1(atomicLong.longValue());
    }

    public C7650x3(Class cls) {
        this.f23567b = cls;
    }
}
