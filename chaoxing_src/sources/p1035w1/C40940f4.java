package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.f4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C40940f4 extends C40939f3.a {

    /* renamed from: b */
    public static final C40940f4 f148941b = new C40940f4();

    /* renamed from: c */
    public static final byte[] f148942c = C3873i.m10550H("[C");

    /* renamed from: d */
    public static final long f148943d = C4279x.m11246a("[C");

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        char[] cArr = (char[]) obj;
        if (jSONWriter.mo10335z0()) {
            jSONWriter.mo10309q2(cArr);
        } else {
            jSONWriter.mo10305p2(new String(cArr));
        }
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (jSONWriter.m10236I0(obj, type, j11)) {
            jSONWriter.mo10328w2(f148942c, f148943d);
        }
        jSONWriter.mo10309q2((char[]) obj);
    }
}
