package com.rongkecloud.chat.entity;

import android.text.TextUtils;
import com.rongkecloud.sdkbase.RKCloud;
import com.rongkecloud.sdkbase.RKCloudLog;
import org.json.JSONException;
import org.json.JSONObject;
import p693js.C35197k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class ChatPushMsg {
    private static final String TAG = "ChatPushMsg";
    public String chatId;

    /* renamed from: sl */
    public long f113874sl = 0;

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

    public static ChatPushMsg build(String str) {
        ChatPushMsg notifyMsg = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            if (MMS.TYPE.equals(string)) {
                notifyMsg = MMS.parseNotifyMsg(jSONObject);
                if (getString(jSONObject, "srcname").equals(RKCloud.getUserName())) {
                    notifyMsg.chatId = getString(jSONObject, "dest");
                } else {
                    notifyMsg.chatId = getString(jSONObject, "srcname");
                }
            } else if (GMG.TYPE.equals(string)) {
                notifyMsg = GMG.parseNotifyMsg(jSONObject);
                notifyMsg.chatId = getString(jSONObject, "group");
            } else if (JMG.TYPE.equals(string)) {
                notifyMsg = JMG.parseNotifyMsg(jSONObject);
                notifyMsg.chatId = getString(jSONObject, "group");
            } else if (LMG.TYPE.equals(string)) {
                notifyMsg = LMG.parseNotifyMsg(jSONObject);
                notifyMsg.chatId = getString(jSONObject, "group");
            } else if (GUP.TYPE.equals(string)) {
                notifyMsg = GUP.parseNotifyMsg(jSONObject);
                notifyMsg.chatId = getString(jSONObject, "group");
            } else if (RevokeMessage.TYPE.equals(string)) {
                notifyMsg = RevokeMessage.parseNotifyMsg(jSONObject);
            } else if (CMG.TYPE.equals(string)) {
                notifyMsg = CMG.parseNotifyMsg(jSONObject);
            } else if (MRV.TYPE.equals(string)) {
                notifyMsg = MRV.parseNotifyMsg(jSONObject);
            } else if (MRD.TYPE.equals(string)) {
                notifyMsg = MRD.parseNotifyMsg(jSONObject);
            } else if (MCS.TYPE.equals(string)) {
                notifyMsg = MCS.parseNotifyMsg(jSONObject);
            } else if (TRG.TYPE.equals(string)) {
                notifyMsg = TRG.parseNotifyMsg(jSONObject);
                notifyMsg.chatId = getString(jSONObject, C35197k.f132975C);
            } else if (ODR.TYPE.equals(string)) {
                notifyMsg = ODR.parseNotifyMsg(jSONObject);
            }
            if (notifyMsg != null) {
                notifyMsg.f113874sl = getSl(jSONObject);
            }
            return notifyMsg;
        } catch (Exception e11) {
            RKCloudLog.m121570w(TAG, "build -- error info=" + e11.getMessage());
            return notifyMsg;
        }
    }

    public static long getSl(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("sl", null);
            if (!TextUtils.isEmpty(strOptString)) {
                return Long.parseLong(strOptString);
            }
            return 0L;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        }
    }
}
