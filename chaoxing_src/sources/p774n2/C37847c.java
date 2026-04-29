package p774n2;

import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37847c {
    /* renamed from: a */
    public static JSONObject m155685a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            JSONObject[] jSONObjectArr = {jSONObject, jSONObject2};
            for (int i11 = 0; i11 < 2; i11++) {
                JSONObject jSONObject4 = jSONObjectArr[i11];
                if (jSONObject4 != null) {
                    Iterator itKeys = jSONObject4.keys();
                    while (itKeys.hasNext()) {
                        String str = (String) itKeys.next();
                        jSONObject3.put(str, jSONObject4.get(str));
                    }
                }
            }
            return jSONObject3;
        } catch (JSONException e11) {
            C37848d.m155690e(e11);
            return jSONObject3;
        }
    }
}
