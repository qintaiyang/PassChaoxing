package p379w1;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.u4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7627u4 extends C7506f3.a {

    /* renamed from: b */
    public static final C7627u4 f23540b = new C7627u4();

    /* renamed from: c */
    public static final byte[] f23541c = C3347i.m7268H("[Integer");

    /* renamed from: d */
    public static final long f23542d = C3753x.m7964a("[Integer");

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            if (!jSONWriter.m7028r0(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullListAsEmpty.mask)) {
                jSONWriter.mo6995g2();
                return;
            } else {
                jSONWriter.mo6986d1();
                jSONWriter.mo6996h();
                return;
            }
        }
        Integer[] numArr = (Integer[]) obj;
        jSONWriter.mo6986d1();
        for (int i9 = 0; i9 < numArr.length; i9++) {
            if (i9 != 0) {
                jSONWriter.mo7045w1();
            }
            Integer num = numArr[i9];
            if (num == null) {
                jSONWriter.mo6995g2();
            } else {
                jSONWriter.mo6962O1(num.intValue());
            }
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
            jSONWriter.mo7046w2(f23541c, f23542d);
        }
        Integer[] numArr = (Integer[]) obj;
        jSONWriter.mo6988e1(numArr.length);
        for (Integer num : numArr) {
            if (num == null) {
                jSONWriter.mo6995g2();
            } else {
                jSONWriter.mo6962O1(num.intValue());
            }
        }
    }
}
