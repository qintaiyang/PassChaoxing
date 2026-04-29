package com.umeng.umcrash.custominfo;

import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.memleaksdk.MemLeakManager;
import com.p457uc.crashsdk.export.CrashApi;
import com.umeng.crash.UCrash;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UAPMCustomInfo {
    private static final String TAG = "UAPMCustomInfo";
    private static Map<String, String> sCustomInfo = new ConcurrentHashMap();

    public static void addCustomInfo(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (!sCustomInfo.containsKey(str) && sCustomInfo.size() >= 10) {
                Log.e(TAG, "addCustomInfo failed ! sCustomInfo is full with 10 limit.");
            } else {
                sCustomInfo.put(str, str2);
            }
            JSONObject jSONObject = new JSONObject((Map) sCustomInfo);
            if (CrashApi.getInstance() != null) {
                CrashApi.getInstance().addHeaderInfo("um_custom_info", jSONObject.toString());
            }
            UCrash.addHeader("um_custom_info", jSONObject.toString());
            MemLeakManager.setUMCustomInfo(jSONObject.toString());
            return;
        }
        Log.e(TAG, "addCustomInfo failed ! key or value is empty .");
    }
}
