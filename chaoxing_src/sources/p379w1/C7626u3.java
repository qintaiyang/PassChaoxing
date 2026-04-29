package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.u3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7626u3 extends C7506f3.a {

    /* renamed from: b */
    public static final C7626u3 f23539b = new C7626u3();

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.m7035t1();
        } else {
            jSONWriter.mo7029r1(((AtomicBoolean) obj).get());
        }
    }
}
