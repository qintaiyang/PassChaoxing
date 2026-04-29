package com.meizu.cloud.pushsdk.platform.message;

import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus.Tag;
import java.util.ArrayList;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.cloud.pushsdk.platform.message.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28904a {
    /* renamed from: a */
    public static PushSwitchStatus m115521a(String str) {
        DebugLogger.m115485i("StatusSerialize", "register status serialize stringToPushSwitchStatus start, statusText=" + str);
        try {
            PushSwitchStatus pushSwitchStatus = new PushSwitchStatus();
            JSONObject jSONObject = new JSONObject(str);
            PushSwitchStatus pushSwitchStatus2 = (PushSwitchStatus) m115528b(jSONObject, pushSwitchStatus);
            if (!jSONObject.isNull(PushConstants.REGISTER_STATUS_PUSH_ID)) {
                pushSwitchStatus2.setPushId(jSONObject.getString(PushConstants.REGISTER_STATUS_PUSH_ID));
            }
            if (!jSONObject.isNull(PushConstants.PUSH_SWITCH_STATUS_IS_NOTIFICATION_SWITCH)) {
                pushSwitchStatus2.setSwitchNotificationMessage(jSONObject.getBoolean(PushConstants.PUSH_SWITCH_STATUS_IS_NOTIFICATION_SWITCH));
            }
            if (!jSONObject.isNull(PushConstants.PUSH_SWITCH_STATUS_IS_THROUGH_SWITCH)) {
                pushSwitchStatus2.setSwitchThroughMessage(jSONObject.getBoolean(PushConstants.PUSH_SWITCH_STATUS_IS_THROUGH_SWITCH));
            }
            DebugLogger.m115485i("StatusSerialize", "register status serialize stringToPushSwitchStatus success, PushSwitchStatus=" + pushSwitchStatus2);
            return pushSwitchStatus2;
        } catch (JSONException e11) {
            DebugLogger.m115483e("StatusSerialize", "register status serialize stringToPushSwitchStatus error, " + e11.getMessage());
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private static BasicPushStatus m115528b(JSONObject jSONObject, BasicPushStatus basicPushStatus) throws JSONException {
        if (jSONObject == null || basicPushStatus == null) {
            return null;
        }
        if (!jSONObject.isNull("code")) {
            basicPushStatus.setCode(jSONObject.getString("code"));
        }
        if (!jSONObject.isNull("message")) {
            basicPushStatus.setMessage(jSONObject.getString("message"));
        }
        return basicPushStatus;
    }

    /* renamed from: a */
    public static String m115522a(PushSwitchStatus pushSwitchStatus) {
        DebugLogger.m115485i("StatusSerialize", "register status serialize pushSwitchStatusToString start, PushSwitchStatus=" + pushSwitchStatus);
        try {
            JSONObject jSONObjectM115527a = m115527a(new JSONObject(), pushSwitchStatus);
            if (!TextUtils.isEmpty(pushSwitchStatus.getPushId())) {
                jSONObjectM115527a.put(PushConstants.REGISTER_STATUS_PUSH_ID, pushSwitchStatus.getPushId());
            }
            jSONObjectM115527a.put(PushConstants.PUSH_SWITCH_STATUS_IS_NOTIFICATION_SWITCH, pushSwitchStatus.isSwitchNotificationMessage());
            jSONObjectM115527a.put(PushConstants.PUSH_SWITCH_STATUS_IS_THROUGH_SWITCH, pushSwitchStatus.isSwitchThroughMessage());
            String string = jSONObjectM115527a.toString();
            DebugLogger.m115485i("StatusSerialize", "register status serialize pushSwitchStatusToString success, statusText=" + string);
            return string;
        } catch (JSONException e11) {
            DebugLogger.m115483e("StatusSerialize", "register status serialize pushSwitchStatusToString error, " + e11.getMessage());
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static RegisterStatus m115529b(String str) {
        DebugLogger.m115485i("StatusSerialize", "register status serialize stringToRegisterStatus start, statusText=" + str);
        try {
            RegisterStatus registerStatus = new RegisterStatus();
            JSONObject jSONObject = new JSONObject(str);
            RegisterStatus registerStatus2 = (RegisterStatus) m115528b(jSONObject, registerStatus);
            if (!jSONObject.isNull(PushConstants.REGISTER_STATUS_PUSH_ID)) {
                registerStatus2.setPushId(jSONObject.getString(PushConstants.REGISTER_STATUS_PUSH_ID));
            }
            if (!jSONObject.isNull(PushConstants.REGISTER_STATUS_EXPIRE_TIME)) {
                registerStatus2.setExpireTime(jSONObject.getInt(PushConstants.REGISTER_STATUS_EXPIRE_TIME));
            }
            DebugLogger.m115485i("StatusSerialize", "register status serialize stringToRegisterStatus success, RegisterStatus=" + registerStatus2);
            return registerStatus2;
        } catch (JSONException e11) {
            DebugLogger.m115483e("StatusSerialize", "register status serialize stringToRegisterStatus error, " + e11.getMessage());
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public static SubAliasStatus m115530c(String str) {
        DebugLogger.m115485i("StatusSerialize", "register status serialize stringToSubAliasStatus start, statusText=" + str);
        try {
            SubAliasStatus subAliasStatus = new SubAliasStatus();
            JSONObject jSONObject = new JSONObject(str);
            SubAliasStatus subAliasStatus2 = (SubAliasStatus) m115528b(jSONObject, subAliasStatus);
            if (!jSONObject.isNull(PushConstants.REGISTER_STATUS_PUSH_ID)) {
                subAliasStatus2.setPushId(jSONObject.getString(PushConstants.REGISTER_STATUS_PUSH_ID));
            }
            if (!jSONObject.isNull("alias")) {
                subAliasStatus2.setAlias(jSONObject.getString("alias"));
            }
            DebugLogger.m115485i("StatusSerialize", "register status serialize stringToSubAliasStatus success, SubAliasStatus=" + subAliasStatus2);
            return subAliasStatus2;
        } catch (JSONException e11) {
            DebugLogger.m115483e("StatusSerialize", "register status serialize stringToSubAliasStatus error, " + e11.getMessage());
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public static SubTagsStatus m115531d(String str) {
        DebugLogger.m115485i("StatusSerialize", "register status serialize stringToSubTagsStatus start, statusText=" + str);
        try {
            SubTagsStatus subTagsStatus = new SubTagsStatus();
            JSONObject jSONObject = new JSONObject(str);
            SubTagsStatus subTagsStatus2 = (SubTagsStatus) m115528b(jSONObject, subTagsStatus);
            if (!jSONObject.isNull(PushConstants.REGISTER_STATUS_PUSH_ID)) {
                subTagsStatus2.setPushId(jSONObject.getString(PushConstants.REGISTER_STATUS_PUSH_ID));
            }
            if (!jSONObject.isNull(PushConstants.SUB_TAGS_STATUS_LIST)) {
                JSONArray jSONArray = jSONObject.getJSONArray(PushConstants.SUB_TAGS_STATUS_LIST);
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                    Objects.requireNonNull(subTagsStatus2);
                    SubTagsStatus.Tag tag = subTagsStatus2.new Tag();
                    if (!jSONObject2.isNull(PushConstants.SUB_TAGS_STATUS_ID)) {
                        tag.setTagId(jSONObject2.getInt(PushConstants.SUB_TAGS_STATUS_ID));
                    }
                    if (!jSONObject2.isNull(PushConstants.SUB_TAGS_STATUS_NAME)) {
                        tag.setTagName(jSONObject2.getString(PushConstants.SUB_TAGS_STATUS_NAME));
                    }
                    arrayList.add(tag);
                }
                subTagsStatus2.setTagList(arrayList);
            }
            DebugLogger.m115485i("StatusSerialize", "register status serialize stringToSubTagsStatus success, SubTagsStatus=" + subTagsStatus2);
            return subTagsStatus2;
        } catch (JSONException e11) {
            DebugLogger.m115483e("StatusSerialize", "register status serialize stringToSubTagsStatus error, " + e11.getMessage());
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    public static UnRegisterStatus m115532e(String str) {
        DebugLogger.m115485i("StatusSerialize", "register status serialize stringToUnregisterStatus start, statusText=" + str);
        try {
            UnRegisterStatus unRegisterStatus = new UnRegisterStatus();
            JSONObject jSONObject = new JSONObject(str);
            UnRegisterStatus unRegisterStatus2 = (UnRegisterStatus) m115528b(jSONObject, unRegisterStatus);
            if (!jSONObject.isNull(PushConstants.UNREGISTER_STATUS_IS_SUCCESS)) {
                unRegisterStatus2.setIsUnRegisterSuccess(jSONObject.getBoolean(PushConstants.UNREGISTER_STATUS_IS_SUCCESS));
            }
            DebugLogger.m115485i("StatusSerialize", "register status serialize stringToUnregisterStatus success, UnRegisterStatus=" + unRegisterStatus2);
            return unRegisterStatus2;
        } catch (JSONException e11) {
            DebugLogger.m115483e("StatusSerialize", "register status serialize stringToUnregisterStatus error, " + e11.getMessage());
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m115523a(RegisterStatus registerStatus) {
        DebugLogger.m115485i("StatusSerialize", "register status serialize registerStatusToString start, RegisterStatus=" + registerStatus);
        try {
            JSONObject jSONObjectM115527a = m115527a(new JSONObject(), registerStatus);
            if (!TextUtils.isEmpty(registerStatus.getPushId())) {
                jSONObjectM115527a.put(PushConstants.REGISTER_STATUS_PUSH_ID, registerStatus.getPushId());
            }
            if (registerStatus.getExpireTime() > 0) {
                jSONObjectM115527a.put(PushConstants.REGISTER_STATUS_EXPIRE_TIME, registerStatus.getExpireTime());
            }
            String string = jSONObjectM115527a.toString();
            DebugLogger.m115485i("StatusSerialize", "register status serialize registerStatusToString success, statusText=" + string);
            return string;
        } catch (JSONException e11) {
            DebugLogger.m115483e("StatusSerialize", "register status serialize registerStatusToString error, " + e11.getMessage());
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m115524a(SubAliasStatus subAliasStatus) {
        DebugLogger.m115485i("StatusSerialize", "register status serialize subAliasStatusToString start, SubAliasStatus=" + subAliasStatus);
        try {
            JSONObject jSONObjectM115527a = m115527a(new JSONObject(), subAliasStatus);
            if (!TextUtils.isEmpty(subAliasStatus.getPushId())) {
                jSONObjectM115527a.put(PushConstants.REGISTER_STATUS_PUSH_ID, subAliasStatus.getPushId());
            }
            jSONObjectM115527a.put("alias", subAliasStatus.getAlias());
            String string = jSONObjectM115527a.toString();
            DebugLogger.m115485i("StatusSerialize", "register status serialize subAliasStatusToString success, statusText=" + string);
            return string;
        } catch (JSONException e11) {
            DebugLogger.m115483e("StatusSerialize", "register status serialize subAliasStatusToString error, " + e11.getMessage());
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m115525a(SubTagsStatus subTagsStatus) {
        DebugLogger.m115485i("StatusSerialize", "register status serialize subTagsStatusToString start, SubTagsStatus=" + subTagsStatus);
        try {
            JSONObject jSONObjectM115527a = m115527a(new JSONObject(), subTagsStatus);
            if (!TextUtils.isEmpty(subTagsStatus.getPushId())) {
                jSONObjectM115527a.put(PushConstants.REGISTER_STATUS_PUSH_ID, subTagsStatus.getPushId());
            }
            if (subTagsStatus.getTagList() != null) {
                JSONArray jSONArray = new JSONArray();
                for (int i11 = 0; i11 < subTagsStatus.getTagList().size(); i11++) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(PushConstants.SUB_TAGS_STATUS_ID, subTagsStatus.getTagList().get(i11).getTagId());
                    jSONObject.put(PushConstants.SUB_TAGS_STATUS_NAME, subTagsStatus.getTagList().get(i11).getTagName());
                    jSONArray.put(jSONObject);
                }
                jSONObjectM115527a.put(PushConstants.SUB_TAGS_STATUS_LIST, jSONArray);
            }
            String string = jSONObjectM115527a.toString();
            DebugLogger.m115485i("StatusSerialize", "register status serialize subTagsStatusToString success, statusText=" + string);
            return string;
        } catch (JSONException e11) {
            DebugLogger.m115483e("StatusSerialize", "register status serialize subTagsStatusToString error, " + e11.getMessage());
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m115526a(UnRegisterStatus unRegisterStatus) {
        DebugLogger.m115485i("StatusSerialize", "register status serialize unregisterStatusToString start, UnRegisterStatus=" + unRegisterStatus);
        try {
            JSONObject jSONObjectM115527a = m115527a(new JSONObject(), unRegisterStatus);
            jSONObjectM115527a.put(PushConstants.UNREGISTER_STATUS_IS_SUCCESS, unRegisterStatus.isUnRegisterSuccess());
            String string = jSONObjectM115527a.toString();
            DebugLogger.m115485i("StatusSerialize", "register status serialize unregisterStatusToString success, statusText=" + string);
            return string;
        } catch (JSONException e11) {
            DebugLogger.m115483e("StatusSerialize", "register status serialize unregisterStatusToString error, " + e11.getMessage());
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static JSONObject m115527a(JSONObject jSONObject, BasicPushStatus basicPushStatus) throws JSONException {
        if (jSONObject == null || basicPushStatus == null) {
            return null;
        }
        jSONObject.put("code", basicPushStatus.getCode());
        jSONObject.put("message", basicPushStatus.getMessage());
        return jSONObject;
    }
}
