package p1074x5;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicommon.utils.SharedPreferencesC5662g;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.setting.AgentSetting;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x5.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41310c {

    /* renamed from: a */
    public static final String f150043a = "cx_ai_coze_setting";

    /* renamed from: b */
    public static final String f150044b = "robot_";

    /* renamed from: a */
    public static AgentSetting m167139a(@NonNull Context context, @NonNull String robotId) {
        try {
            String string = SharedPreferencesC5662g.m18825h(context.getApplicationContext(), m167140b()).getString("robot_" + robotId, null);
            if (!TextUtils.isEmpty(string)) {
                return (AgentSetting) C41869a.m169301a(string, AgentSetting.class);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: b */
    public static String m167140b() {
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        if (!TextUtils.isEmpty(uid)) {
            return "cx_ai_coze_setting_" + uid;
        }
        return f150043a;
    }

    /* renamed from: c */
    public static void m167141c(@NonNull Context context, @NonNull String robotId, @NonNull AgentSetting setting) {
        try {
            Context applicationContext = context.getApplicationContext();
            String strM169307g = C41869a.m169307g(setting);
            SharedPreferencesC5662g.m18825h(applicationContext, m167140b()).edit().putString("robot_" + robotId, strM169307g).apply();
        } catch (Exception unused) {
        }
    }
}
