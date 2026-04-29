package p518dl;

import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import org.json.JSONArray;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C32629a {
    /* renamed from: a */
    public static Result m132619a(String json) {
        Result result = new Result();
        if (!C26117w.m106865q(json)) {
            try {
                JSONArray jSONArray = new JSONArray(json);
                if (jSONArray.length() > 0) {
                    String strOptString = jSONArray.optJSONObject(0).optString("url");
                    result.setStatus(1);
                    result.setData(strOptString);
                    return result;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return result;
            }
        }
        return result;
    }
}
