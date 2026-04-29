package p293o1;

import com.alibaba.fastjson2.C3327d;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.aliyun.odps.udf.UDF;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o1.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6309b extends UDF {
    /* renamed from: a */
    public String m21060a(String str, String str2) {
        Object objMo6676l;
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            objMo6676l = JSONPath.m6641B(str2).mo6676l(JSONReader.m6709A1(str));
        } catch (Throwable unused) {
            objMo6676l = null;
        }
        if (objMo6676l == null) {
            return null;
        }
        return C3327d.m7180Z0(objMo6676l);
    }
}
