package com.arthenica.ffmpegkit;

import android.util.Log;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4033q {

    /* renamed from: a */
    public static final String f8188a = "streams";

    /* renamed from: b */
    public static final String f8189b = "chapters";

    /* renamed from: b */
    public static C4032p m9009b(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("streams");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(f8189b);
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; jSONArrayOptJSONArray != null && i9 < jSONArrayOptJSONArray.length(); i9++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i9);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(new C4017a0(jSONObjectOptJSONObject));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; jSONArrayOptJSONArray2 != null && i10 < jSONArrayOptJSONArray2.length(); i10++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i10);
            if (jSONObjectOptJSONObject2 != null) {
                arrayList2.add(new C4023g(jSONObjectOptJSONObject2));
            }
        }
        return new C4032p(jSONObject, arrayList, arrayList2);
    }

    /* renamed from: a */
    public static C4032p m9008a(String str) {
        try {
            return m9009b(str);
        } catch (JSONException e10) {
            Log.e(FFmpegKitConfig.f8098a, String.format("MediaInformation parsing failed.%s", b3.a.l(e10)));
            return null;
        }
    }
}
