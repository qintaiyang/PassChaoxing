package com.chaoxing.mobile.player.attachment;

import ae.C0133a;
import android.text.TextUtils;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.study.account.AccountManager;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.attachment.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20387a {
    /* renamed from: a */
    public static Attachment m80728a(String videoJson) {
        try {
            JSONObject jSONObject = new JSONObject(videoJson);
            jSONObject.optInt("playPosition", 0);
            String strOptString = jSONObject.optString("videoInfoURLStr");
            StringBuffer stringBuffer = new StringBuffer(strOptString);
            if (!TextUtils.isEmpty(strOptString) && strOptString.contains("?")) {
                stringBuffer.append("puid=" + AccountManager.m97946E().m97969F().getPuid());
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("videolist");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            return (Attachment) C0133a.m637b(((JSONObject) jSONArrayOptJSONArray.get(0)).optString("attachment"), Attachment.class);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
