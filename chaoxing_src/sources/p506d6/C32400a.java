package p506d6;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.aicommon.utils.SharedPreferencesC5662g;
import com.chaoxing.aicore.account.AiAccountManager;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32400a {

    /* renamed from: a */
    public static final String f125401a = "cx_ai_robot";

    /* renamed from: b */
    public static final String f125402b = "last_conversation_";

    /* renamed from: a */
    public static String m132012a(Context context, String key) {
        try {
            return new JSONObject(SharedPreferencesC5662g.m18825h(context, m132013b()).getString("last_conversation_" + key, null)).optString("conversationId", null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static void m132015d(Context context, String key, String conversationId) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("conversationId", conversationId);
            SharedPreferencesC5662g.m18825h(context, m132013b()).edit().putString("last_conversation_" + key, jSONObject.toString()).apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public static String m132013b() {
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        if (!TextUtils.isEmpty(uid)) {
            return "cx_ai_robot_" + uid;
        }
        return f125401a;
    }

    /* renamed from: c */
    public static void m132014c(Context context, String key) {
        try {
            SharedPreferencesC5662g.m18825h(context, m132013b()).edit().remove("last_conversation_" + key).apply();
        } catch (Exception unused) {
        }
    }
}
