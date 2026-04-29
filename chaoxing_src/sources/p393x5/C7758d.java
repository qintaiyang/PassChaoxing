package p393x5;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicommon.utils.SharedPreferencesC5136g;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.setting.AgentSetting;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x5.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7758d {

    /* renamed from: a */
    public static final String f23816a = "cx_ai_robot_setting";

    /* renamed from: b */
    public static final String f23817b = "robot_";

    /* renamed from: a */
    public static AgentSetting m25399a(@NonNull Context context, @NonNull String robotId) {
        try {
            String string = SharedPreferencesC5136g.m15555h(context.getApplicationContext(), m25400b()).getString("robot_" + robotId, null);
            if (!TextUtils.isEmpty(string)) {
                return (AgentSetting) C7905a.m26113a(string, AgentSetting.class);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: b */
    public static String m25400b() {
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        if (!TextUtils.isEmpty(uid)) {
            return "cx_ai_robot_setting_" + uid;
        }
        return f23816a;
    }

    /* renamed from: c */
    public static void m25401c(@NonNull Context context, @NonNull String robotId, @NonNull AgentSetting setting) {
        try {
            Context applicationContext = context.getApplicationContext();
            String strM26119g = C7905a.m26119g(setting);
            SharedPreferencesC5136g.m15555h(applicationContext, m25400b()).edit().putString("robot_" + robotId, strM26119g).apply();
        } catch (Exception unused) {
        }
    }
}
