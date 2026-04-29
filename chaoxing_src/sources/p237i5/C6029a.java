package p237i5;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicommon.utils.SharedPreferencesC5136g;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.coze.bean.CozeConversation;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6029a {

    /* renamed from: a */
    public static final String f18755a = "cx_ai_coze";

    /* renamed from: b */
    public static final String f18756b = "last_conversation_";

    /* renamed from: a */
    public static String m20324a(Context context, String robotId) {
        try {
            String string = SharedPreferencesC5136g.m15555h(context, m20325b()).getString("last_conversation_" + robotId, null);
            if (!TextUtils.isEmpty(string)) {
                return ((CozeConversation) C7905a.m26113a(string, CozeConversation.class)).getConversationId();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: b */
    public static String m20325b() {
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        if (!TextUtils.isEmpty(uid)) {
            return "cx_ai_coze_" + uid;
        }
        return f18755a;
    }

    /* renamed from: c */
    public static void m20326c(@NonNull Context context, @NonNull String robotId) {
        try {
            SharedPreferencesC5136g.m15555h(context, m20325b()).edit().remove("last_conversation_" + robotId).apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    public static void m20327d(@NonNull Context context, @NonNull String robotId, @NonNull CozeConversation conversation) {
        try {
            String strM26119g = C7905a.m26119g(conversation);
            SharedPreferencesC5136g.m15555h(context, m20325b()).edit().putString("last_conversation_" + robotId, strM26119g).apply();
        } catch (Exception unused) {
        }
    }
}
