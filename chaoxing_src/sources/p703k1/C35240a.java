package p703k1;

import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import io.airlift.slice.Slice;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k1.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35240a {
    /* renamed from: a */
    public static Slice m140246a(Slice slice, JSONPath jSONPath) {
        JSONReader jSONReaderM9996F1 = JSONReader.m9996F1(slice.byteArray(), slice.byteArrayOffset(), slice.length());
        C35241b c35241b = new C35241b();
        jSONPath.mo9959o(jSONReaderM9996F1, c35241b);
        return c35241b.f133131a;
    }
}
