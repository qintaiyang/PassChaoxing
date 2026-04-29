package com.efs.sdk.base.core.config.remote;

import androidx.annotation.NonNull;
import com.efs.sdk.base.core.util.Log;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p056c2.C3087b;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.config.remote.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25521c {

    /* renamed from: a */
    private static final SimpleDateFormat f97204a = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.CHINA);

    /* renamed from: a */
    public static boolean m104329a(@NonNull String str, @NonNull RemoteConfig remoteConfig) {
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("config");
            int i11 = jSONObject.getInt("cver");
            String strOptString = "";
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("common");
                if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() > 0) {
                    Iterator itKeys = jSONObjectOptJSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String str2 = (String) itKeys.next();
                        map.put(str2, jSONObjectOptJSONObject2.optString(str2, ""));
                    }
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("app_configs");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                        JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(i12);
                        if (jSONObject2 != null && jSONObject2.length() == 2) {
                            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("conditions");
                            JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("actions");
                            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                                m104328a(map, jSONArrayOptJSONArray3);
                            }
                        }
                    }
                }
                strOptString = jSONObjectOptJSONObject.optString("sign");
            }
            remoteConfig.m104303a(map);
            remoteConfig.mConfigVersion = i11;
            remoteConfig.m104302a(strOptString);
            return true;
        } catch (Throwable th2) {
            Log.m104356e("efs.config", "parseConfig error, data is ".concat(String.valueOf(str)), th2);
            return false;
        }
    }

    /* renamed from: a */
    private static void m104328a(Map<String, String> map, JSONArray jSONArray) {
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            try {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i11);
                if (jSONObject != null && jSONObject.length() >= 2) {
                    String strOptString = jSONObject.optString("opt");
                    Object objOpt = jSONObject.opt(C40592d.f148097h);
                    if (strOptString != null && objOpt != null) {
                        String strOptString2 = jSONObject.optString("lt", null);
                        String strOptString3 = jSONObject.optString(C3087b.f3580k, null);
                        if (strOptString2 != null) {
                            strOptString = strOptString + "_" + strOptString2;
                        }
                        if (strOptString3 != null) {
                            strOptString = strOptString + "_" + strOptString3;
                        }
                        map.put(strOptString, String.valueOf(objOpt));
                    }
                }
            } catch (Throwable th2) {
                Log.m104356e("efs.config", "updateConfigCond error", th2);
                return;
            }
        }
    }
}
