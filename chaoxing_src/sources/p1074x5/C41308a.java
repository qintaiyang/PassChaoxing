package p1074x5;

import android.app.Application;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.setting.AgentSetting;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p006a5.C0092b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: x5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41308a {

    /* renamed from: a */
    public static final Map<String, AgentSetting> f150035a = new ConcurrentHashMap();

    /* renamed from: a */
    public static void m167122a() {
        f150035a.clear();
    }

    /* renamed from: c */
    public static String m167124c(String robotId, AiPlatform platform) {
        return AiAccountManager.m18917c().m18919d().getUid() + "_" + robotId + "_" + platform + "_";
    }

    /* renamed from: b */
    public static AgentSetting m167123b(@NonNull String robotId, @NonNull AiPlatform platform) {
        String strM167124c = m167124c(robotId, platform);
        Map<String, AgentSetting> map = f150035a;
        AgentSetting agentSettingM167142a = map.get(strM167124c);
        if (agentSettingM167142a != null) {
            return agentSettingM167142a;
        }
        Application applicationM385g = C0092b.m378f().m385g();
        if (platform == AiPlatform.coze) {
            agentSettingM167142a = C41310c.m167139a(applicationM385g, robotId);
        } else if (platform == AiPlatform.robot) {
            agentSettingM167142a = C41311d.m167142a(applicationM385g, robotId);
        }
        if (agentSettingM167142a == null) {
            agentSettingM167142a = new AgentSetting();
        }
        map.put(strM167124c, agentSettingM167142a);
        return agentSettingM167142a;
    }

    /* renamed from: d */
    public static void m167125d(@NonNull String robotId, @NonNull AgentSetting setting, @NonNull AiPlatform platform) {
        f150035a.put(m167124c(robotId, platform), setting);
        Application applicationM385g = C0092b.m378f().m385g();
        if (platform == AiPlatform.coze) {
            C41310c.m167141c(applicationM385g, robotId, setting);
        } else if (platform == AiPlatform.robot) {
            C41311d.m167144c(applicationM385g, robotId, setting);
        }
    }
}
