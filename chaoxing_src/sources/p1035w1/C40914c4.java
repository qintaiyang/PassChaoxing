package p1035w1;

import com.alibaba.fastjson2.C3873i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C4279x;
import java.lang.reflect.Type;
import p1035w1.C40939f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.c4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40914c4 extends C40939f3.a {

    /* renamed from: b */
    public static final C40914c4 f148851b = new C40914c4();

    /* renamed from: c */
    public static final byte[] f148852c = C3873i.m10550H("[Z");

    /* renamed from: d */
    public static final long f148853d = C4279x.m11246a("[Z");

    @Override // p1035w1.InterfaceC41010o2
    /* renamed from: c */
    public void mo9787c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        jSONWriter.mo10314s1((boolean[]) obj);
    }

    @Override // p1035w1.C40939f3.a, p1035w1.InterfaceC41010o2
    /* renamed from: m */
    public void mo9791m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j11) {
        if (jSONWriter.m10236I0(obj, type, j11)) {
            jSONWriter.mo10328w2(f148852c, f148853d);
        }
        jSONWriter.mo10314s1((boolean[]) obj);
    }
}
