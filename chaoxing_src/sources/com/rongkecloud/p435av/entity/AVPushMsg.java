package com.rongkecloud.p435av.entity;

import android.text.TextUtils;
import com.rongkecloud.sdkbase.RKCloudLog;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AVPushMsg {
    private static final String TAG = "AVPushMsg";

    public static int getInt(JSONObject jSONObject, String str) {
        try {
            if (jSONObject.has(str)) {
                return jSONObject.getInt(str);
            }
            return 0;
        } catch (JSONException unused) {
            RKCloudLog.m121570w(TAG, "getInt -- not find key =" + str);
            return 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    public abstract String getJson();

    public abstract String getType();

    public static long getLong(JSONObject jSONObject, String str) {
        try {
            if (jSONObject.has(str)) {
                return jSONObject.getLong(str);
            }
            return 0L;
        } catch (JSONException unused) {
            RKCloudLog.m121570w(TAG, "getLong -- not find key =" + str);
            return 0L;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        }
    }

    public static String getString(JSONObject jSONObject, String str) {
        try {
            return jSONObject.has(str) ? jSONObject.getString(str) : "";
        } catch (JSONException unused) {
            RKCloudLog.m121570w(TAG, "getString -- not find key =" + str);
            return "";
        } catch (Exception e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static AVPushMsg build(String str) {
        JSONObject jSONObject;
        String string;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            jSONObject = new JSONObject(str);
            string = jSONObject.getString("type");
        } catch (Exception e11) {
            RKCloudLog.m121567e(TAG, "build -- error info=" + e11.getMessage(), e11);
        }
        if (NCR.TYPE.equals(string)) {
            return NCR.parseNotifyMsg(jSONObject);
        }
        if (RJC.TYPE.equals(string)) {
            return RJC.parseNotifyMsg(jSONObject);
        }
        if (RMC.TYPE.equals(string)) {
            return RMC.parseNotifyMsg(jSONObject);
        }
        if (ASR.TYPE.equals(string)) {
            return ASR.parseNotifyMsg(jSONObject);
        }
        return null;
    }
}
