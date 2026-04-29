package com.chaoxing.mobile.push;

import android.os.Build;
import android.text.TextUtils;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.chaoxing.mobile.messagecenter.C17164c;
import com.chaoxing.mobile.messagecenter.MessageCategory;
import com.chaoxing.mobile.messagecenter.MessageProfile;
import com.heytap.mcssdk.constant.C27108b;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.tencent.open.SocialConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.push.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20724p {
    /* renamed from: a */
    public static boolean m81978a() {
        return "huawei".equalsIgnoreCase(Build.MANUFACTURER);
    }

    /* renamed from: c */
    public static MessageProfile m81980c(JSONObject jsonObject) {
        if (jsonObject == null) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) jsonObject.opt("body");
        MessageProfile messageProfile = new MessageProfile();
        if (jSONObject != null) {
            JSONObject jSONObject2 = (JSONObject) jSONObject.opt("custom");
            messageProfile.setSound(jSONObject.optString(RemoteMessageConst.Notification.SOUND));
            if (jSONObject2 != null) {
                if (TextUtils.isEmpty(jSONObject2.optString(C27108b.f102096c))) {
                    messageProfile.setId(jsonObject.optString("msg_id"));
                } else {
                    messageProfile.setId(jSONObject2.optString(C27108b.f102096c));
                }
                messageProfile.setCataid(jSONObject2.optInt("cataid"));
                messageProfile.setAtype(jSONObject2.optInt("atype"));
                messageProfile.setTypeid(jSONObject2.optInt(SocialConstants.PARAM_TYPE_ID));
                messageProfile.setTypename(jSONObject2.optString("typename"));
                if (TextUtils.isEmpty(jSONObject2.optString("title"))) {
                    messageProfile.setTitle(jSONObject.optString("title"));
                } else {
                    messageProfile.setTitle(jSONObject2.optString("title"));
                }
                messageProfile.setSender(jSONObject2.optString("sender"));
                messageProfile.setSendername(jSONObject2.optString("sendername"));
                messageProfile.setSendtime(jSONObject2.optLong("sendtime"));
                messageProfile.setEndtime(jSONObject2.optLong("endtime"));
                messageProfile.setUpdatetime(jSONObject2.optLong(C14138b0.f48540v));
                messageProfile.setDescription(jSONObject2.optString("description"));
                messageProfile.setBody(jSONObject2.optString("body"));
                messageProfile.setLogoimg(jSONObject2.optString("logoimg"));
                messageProfile.setInvaild(jSONObject2.optInt("invaild"));
                messageProfile.setUnread(jSONObject2.optInt(C17164c.c.f61356q));
                messageProfile.setMessageID(jSONObject2.optString(C27108b.f102096c));
                if (TextUtils.isEmpty(messageProfile.getId())) {
                    messageProfile.setId(messageProfile.getMessageID());
                }
                String strOptString = jSONObject2.optString("cataname");
                if (TextUtils.isEmpty(strOptString)) {
                    messageProfile.setCataname(jSONObject.optString("text"));
                } else {
                    messageProfile.setCataname(jSONObject2.optString("cataname"));
                }
                messageProfile.setSid(jSONObject2.optString("sid"));
                messageProfile.setPid(jSONObject2.optString("pid"));
                MessageCategory messageCategory = new MessageCategory();
                messageCategory.setId(messageProfile.getCataid());
                if (TextUtils.isEmpty(strOptString)) {
                    messageCategory.setName(jSONObject.optString("text"));
                } else {
                    messageCategory.setName(jSONObject2.optString("cataname"));
                }
                messageProfile.setCategory(messageCategory);
                messageProfile.setAbname(jSONObject2.optString("abname"));
                messageProfile.setWt(jSONObject2.optString("wt"));
                messageProfile.setWst(jSONObject2.optString("wst"));
                messageProfile.setWlogo(jSONObject2.optString("wlogo"));
                messageProfile.setIdCode(jSONObject2.optString("idCode"));
                messageProfile.setNoticeUUID(jSONObject2.optString("noticeUUID"));
            }
        }
        return messageProfile;
    }

    /* renamed from: b */
    public static MessageProfile m81979b(String message, boolean fromNotifactionClicked) {
        if (TextUtils.isEmpty(message)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(message);
            if (m81978a() && !fromNotifactionClicked) {
                String strOptString = jSONObject.optString("content");
                if (!TextUtils.isEmpty(strOptString)) {
                    try {
                        jSONObject = new JSONObject(strOptString);
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
            return m81980c(jSONObject);
        } catch (JSONException e12) {
            e12.printStackTrace();
            return null;
        }
    }
}
