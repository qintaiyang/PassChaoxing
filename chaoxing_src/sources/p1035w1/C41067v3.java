package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicInteger;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.v3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41067v3 extends C40939f3.a {

    /* renamed from: c */
    public static final C41067v3 f149203c = new C41067v3(null);

    /* renamed from: d */
    public static final byte[] f149204d = C3873i.m10550H("AtomicInteger");

    /* renamed from: e */
    public static final long f149205e = C4279x.m11246a("AtomicInteger");

    /* renamed from: b */
    public final Class f149206b;

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.m10280h2();
        } else {
            jSONWriter.mo10244O1(((AtomicInteger) obj).intValue());
        }
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (obj == null) {
            jSONWriter.m10280h2();
            return;
        }
        AtomicInteger atomicInteger = (AtomicInteger) obj;
        if (jSONWriter.m10234H0(atomicInteger, type)) {
            jSONWriter.mo10328w2(f149204d, f149205e);
        }
        jSONWriter.mo10244O1(atomicInteger.intValue());
    }

    public C41067v3(Class cls) {
        this.f149206b = cls;
    }
}
