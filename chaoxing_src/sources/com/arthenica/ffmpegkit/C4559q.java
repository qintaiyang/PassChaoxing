package com.arthenica.ffmpegkit;

import android.util.Log;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p039b3.C2858a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4559q {

    /* renamed from: a */
    public static final String f9915a = "streams";

    /* renamed from: b */
    public static final String f9916b = "chapters";

    /* renamed from: b */
    public static C4558p m12290b(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("streams");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("chapters");
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; jSONArrayOptJSONArray != null && i11 < jSONArrayOptJSONArray.length(); i11++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(new C4543a0(jSONObjectOptJSONObject));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; jSONArrayOptJSONArray2 != null && i12 < jSONArrayOptJSONArray2.length(); i12++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i12);
            if (jSONObjectOptJSONObject2 != null) {
                arrayList2.add(new C4549g(jSONObjectOptJSONObject2));
            }
        }
        return new C4558p(jSONObject, arrayList, arrayList2);
    }

    /* renamed from: a */
    public static C4558p m12289a(String str) {
        try {
            return m12290b(str);
        } catch (JSONException e11) {
            Log.e(FFmpegKitConfig.f9825a, String.format("MediaInformation parsing failed.%s", C2858a.m3166l(e11)));
            return null;
        }
    }
}
