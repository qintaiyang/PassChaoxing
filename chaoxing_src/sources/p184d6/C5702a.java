package p184d6;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.aicommon.utils.SharedPreferencesC5136g;
import com.chaoxing.aicore.account.AiAccountManager;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5702a {

    /* renamed from: a */
    public static final String f17735a = "cx_ai_robot";

    /* renamed from: b */
    public static final String f17736b = "last_conversation_";

    /* renamed from: a */
    public static String m19218a(Context context, String key) {
        try {
            return new JSONObject(SharedPreferencesC5136g.m15555h(context, m19219b()).getString("last_conversation_" + key, null)).optString("conversationId", null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static void m19221d(Context context, String key, String conversationId) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("conversationId", conversationId);
            SharedPreferencesC5136g.m15555h(context, m19219b()).edit().putString("last_conversation_" + key, jSONObject.toString()).apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public static String m19219b() {
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        if (!TextUtils.isEmpty(uid)) {
            return "cx_ai_robot_" + uid;
        }
        return f17735a;
    }

    /* renamed from: c */
    public static void m19220c(Context context, String key) {
        try {
            SharedPreferencesC5136g.m15555h(context, m19219b()).edit().remove("last_conversation_" + key).apply();
        } catch (Exception unused) {
        }
    }
}
