package p379w1;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.w6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7645w6 extends C7506f3.a {

    /* renamed from: b */
    public static final byte[] f23561b = C3347i.m7268H("[String");

    /* renamed from: c */
    public static final long f23562c = C3753x.m7964a("[String");

    /* renamed from: d */
    public static final C7645w6 f23563d = new C7645w6();

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo7012m1();
            return;
        }
        String[] strArr = (String[]) obj;
        jSONWriter.mo6986d1();
        for (int i9 = 0; i9 < strArr.length; i9++) {
            if (i9 != 0) {
                jSONWriter.mo7045w1();
            }
            String str = strArr[i9];
            if (str != null) {
                jSONWriter.mo7023p2(str);
            } else if (jSONWriter.m7028r0(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) {
                jSONWriter.mo7023p2("");
            } else {
                jSONWriter.mo6995g2();
            }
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
        if (jSONWriter.m6954I0(obj, type, j9)) {
            jSONWriter.mo7046w2(f23561b, f23562c);
        }
        String[] strArr = (String[]) obj;
        jSONWriter.mo6988e1(strArr.length);
        for (String str : strArr) {
            if (str != null) {
                jSONWriter.mo7023p2(str);
            } else if (jSONWriter.m7028r0(JSONWriter.Feature.NullAsDefaultValue.mask | JSONWriter.Feature.WriteNullStringAsEmpty.mask)) {
                jSONWriter.mo7023p2("");
            } else {
                jSONWriter.mo6995g2();
            }
        }
    }
}
