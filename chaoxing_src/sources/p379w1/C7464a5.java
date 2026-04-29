package p379w1;

import com.alibaba.fastjson2.C3347i;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.C3753x;
import java.lang.reflect.Type;
import p379w1.C7506f3;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w1.a5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7464a5 extends C7506f3.a {

    /* renamed from: b */
    public static final C7464a5 f23164b = new C7464a5();

    /* renamed from: c */
    public static final byte[] f23165c = C3347i.m7268H("[Byte");

    /* renamed from: d */
    public static final long f23166d = C3753x.m7964a("[Byte");

    @Override // p379w1.InterfaceC7577o2
    /* renamed from: c */
    public void mo6499c(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j9) {
        if (obj == null) {
            jSONWriter.mo6995g2();
            return;
        }
        Byte[] bArr = (Byte[]) obj;
        jSONWriter.mo6986d1();
        for (int i9 = 0; i9 < bArr.length; i9++) {
            if (i9 != 0) {
                jSONWriter.mo7045w1();
            }
            Byte b2 = bArr[i9];
            if (b2 == null) {
                jSONWriter.mo6995g2();
            } else {
                jSONWriter.mo6962O1(b2.byteValue());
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
            jSONWriter.mo7046w2(f23165c, f23166d);
        }
        Byte[] bArr = (Byte[]) obj;
        jSONWriter.mo6988e1(bArr.length);
        for (Byte b2 : bArr) {
            if (b2 == null) {
                jSONWriter.mo6995g2();
            } else {
                jSONWriter.mo6962O1(b2.byteValue());
            }
        }
    }
}
