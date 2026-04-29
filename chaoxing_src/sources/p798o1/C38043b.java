package p798o1;

import com.alibaba.fastjson2.C3853d;
import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONReader;
import com.aliyun.odps.udf.UDF;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o1.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38043b extends UDF {
    /* renamed from: a */
    public String m156729a(String str, String str2) {
        Object objMo9958l;
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            objMo9958l = JSONPath.m9923B(str2).mo9958l(JSONReader.m9991A1(str));
        } catch (Throwable unused) {
            objMo9958l = null;
        }
        if (objMo9958l == null) {
            return null;
        }
        return C3853d.m10462Z0(objMo9958l);
    }
}
