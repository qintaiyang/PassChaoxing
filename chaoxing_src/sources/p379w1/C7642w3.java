package p379w1;

import com.alibaba.fastjson2.JSONWriter;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicIntegerArray;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.w3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7642w3 extends C7506f3.a {

    /* renamed from: b */
    public static final C7642w3 f23558b = new C7642w3();

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo7012m1();
            return;
        }
        AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
        jSONWriter.mo6986d1();
        for (int i9 = 0; i9 < atomicIntegerArray.length(); i9++) {
            if (i9 != 0) {
                jSONWriter.mo7045w1();
            }
            jSONWriter.mo6962O1(atomicIntegerArray.get(i9));
        }
        jSONWriter.mo6996h();
    }

    @Override // p379w1.C7506f3.a, p379w1.InterfaceC7577o2
    /* renamed from: m */
    public void mo6503m(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo7012m1();
            return;
        }
        AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
        jSONWriter.mo6988e1(atomicIntegerArray.length());
        for (int i9 = 0; i9 < atomicIntegerArray.length(); i9++) {
            jSONWriter.mo6962O1(atomicIntegerArray.get(i9));
        }
    }
}
