package p393x5;

import a5.b;
import android.app.Application;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.setting.AgentSetting;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7755a {

    /* renamed from: a */
    public static final Map<String, AgentSetting> f23806a = new ConcurrentHashMap();

    /* renamed from: a */
    public static void m25379a() {
        f23806a.clear();
    }

    /* renamed from: c */
    public static String m25381c(String robotId, AiPlatform platform) {
        return AiAccountManager.m15657c().m15659d().getUid() + "_" + robotId + "_" + platform + "_";
    }

    /* renamed from: b */
    public static AgentSetting m25380b(@NonNull String robotId, @NonNull AiPlatform platform) {
        String strM25381c = m25381c(robotId, platform);
        Map<String, AgentSetting> map = f23806a;
        AgentSetting agentSettingM25399a = map.get(strM25381c);
        if (agentSettingM25399a != null) {
            return agentSettingM25399a;
        }
        Application applicationG = b.f().g();
        if (platform == AiPlatform.coze) {
            agentSettingM25399a = C7757c.m25396a(applicationG, robotId);
        } else if (platform == AiPlatform.robot) {
            agentSettingM25399a = C7758d.m25399a(applicationG, robotId);
        }
        if (agentSettingM25399a == null) {
            agentSettingM25399a = new AgentSetting();
        }
        map.put(strM25381c, agentSettingM25399a);
        return agentSettingM25399a;
    }

    /* renamed from: d */
    public static void m25382d(@NonNull String robotId, @NonNull AgentSetting setting, @NonNull AiPlatform platform) {
        f23806a.put(m25381c(robotId, platform), setting);
        Application applicationG = b.f().g();
        if (platform == AiPlatform.coze) {
            C7757c.m25398c(applicationG, robotId, setting);
        } else if (platform == AiPlatform.robot) {
            C7758d.m25401c(applicationG, robotId, setting);
        }
    }
}
