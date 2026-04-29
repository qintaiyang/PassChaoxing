package p1148z7;

import android.text.TextUtils;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue;
import p978u5.C40449h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z7.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41888d extends AiPrologue {

    /* renamed from: h */
    public final AiRobotConfig f151991h;

    @Override // com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue
    /* renamed from: d */
    public boolean mo21394d() {
        AiRobotConfig aiRobotConfig = this.f151991h;
        if (aiRobotConfig == null || TextUtils.isEmpty(aiRobotConfig.getRobotId())) {
            return false;
        }
        if (this.f151991h.getWelList() == null || this.f151991h.getWelList().isEmpty()) {
            return true;
        }
        String str = this.f151991h.getWelList().get(0);
        C40449h c40449hM21391b = AiPrologue.m21391b("cx_special_message_guide_" + this.f151991h.getRobotId(), AiPlatform.robot);
        c40449hM21391b.m164411E0(str);
        c40449hM21391b.m164471f0(this.f151991h.getRobotId());
        MessageCenter.m19324q().m19330F(c40449hM21391b, new MessageSetting(300L));
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue
    /* renamed from: f */
    public boolean mo21396f() {
        AiRobotConfig aiRobotConfig = this.f151991h;
        if (aiRobotConfig == null || TextUtils.isEmpty(aiRobotConfig.getRobotId())) {
            return false;
        }
        String str = "cx_special_message_guide2_" + this.f151991h.getRobotId();
        if (this.f151991h.getWelList() == null || this.f151991h.getWelList().size() <= 1) {
            MessageCenter.m19324q().m19335p(str, new MessageSetting());
            return true;
        }
        String str2 = this.f151991h.getWelList().get(1);
        C40449h c40449hM21392c = AiPrologue.m21392c(str, AiPlatform.robot);
        c40449hM21392c.m164411E0(str2);
        c40449hM21392c.m164471f0(this.f151991h.getRobotId());
        MessageCenter.m19324q().m19330F(c40449hM21392c, new MessageSetting(900L));
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue
    /* renamed from: h */
    public String mo21398h() {
        AiRobotConfig aiRobotConfig = this.f151991h;
        if (aiRobotConfig == null || TextUtils.isEmpty(aiRobotConfig.getRobotId())) {
            return null;
        }
        return AiPlatform.robot.name() + "_" + m21397g() + "_" + this.f151991h.getRobotId();
    }

    public C41888d(AiRobotConfig aiRobotConfig) {
        this.f151991h = aiRobotConfig;
    }
}
