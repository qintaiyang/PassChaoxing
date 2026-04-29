package p253k1;

import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import io.airlift.slice.Slice;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6094a {
    /* renamed from: a */
    public static Slice m20443a(Slice slice, JSONPath jSONPath) {
        JSONReader jSONReaderM6714F1 = JSONReader.m6714F1(slice.byteArray(), slice.byteArrayOffset(), slice.length());
        C6095b c6095b = new C6095b();
        jSONPath.mo6677o(jSONReaderM6714F1, c6095b);
        return c6095b.f18845a;
    }
}
