package p646i5;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicommon.utils.SharedPreferencesC5662g;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.coze.bean.CozeConversation;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33835a {

    /* renamed from: a */
    public static final String f129224a = "cx_ai_coze";

    /* renamed from: b */
    public static final String f129225b = "last_conversation_";

    /* renamed from: a */
    public static String m136904a(Context context, String robotId) {
        try {
            String string = SharedPreferencesC5662g.m18825h(context, m136905b()).getString("last_conversation_" + robotId, null);
            if (!TextUtils.isEmpty(string)) {
                return ((CozeConversation) C41869a.m169301a(string, CozeConversation.class)).getConversationId();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: b */
    public static String m136905b() {
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        if (!TextUtils.isEmpty(uid)) {
            return "cx_ai_coze_" + uid;
        }
        return f129224a;
    }

    /* renamed from: c */
    public static void m136906c(@NonNull Context context, @NonNull String robotId) {
        try {
            SharedPreferencesC5662g.m18825h(context, m136905b()).edit().remove("last_conversation_" + robotId).apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    public static void m136907d(@NonNull Context context, @NonNull String robotId, @NonNull CozeConversation conversation) {
        try {
            String strM169307g = C41869a.m169307g(conversation);
            SharedPreferencesC5662g.m18825h(context, m136905b()).edit().putString("last_conversation_" + robotId, strM169307g).apply();
        } catch (Exception unused) {
        }
    }
}
