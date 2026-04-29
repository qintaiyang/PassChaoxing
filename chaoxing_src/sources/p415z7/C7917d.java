package p415z7;

import android.text.TextUtils;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue;
import p363u5.C7379h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z7.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7917d extends AiPrologue {

    /* renamed from: h */
    public final AiRobotConfig f24710h;

    @Override // com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue
    /* renamed from: d */
    public boolean mo18144d() {
        AiRobotConfig aiRobotConfig = this.f24710h;
        if (aiRobotConfig == null || TextUtils.isEmpty(aiRobotConfig.getRobotId())) {
            return false;
        }
        if (this.f24710h.getWelList() == null || this.f24710h.getWelList().isEmpty()) {
            return true;
        }
        String str = this.f24710h.getWelList().get(0);
        C7379h c7379hM18141b = AiPrologue.m18141b("cx_special_message_guide_" + this.f24710h.getRobotId(), AiPlatform.robot);
        c7379hM18141b.m24633E0(str);
        c7379hM18141b.m24693f0(this.f24710h.getRobotId());
        MessageCenter.m16064q().m16070F(c7379hM18141b, new MessageSetting(300L));
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue
    /* renamed from: f */
    public boolean mo18146f() {
        AiRobotConfig aiRobotConfig = this.f24710h;
        if (aiRobotConfig == null || TextUtils.isEmpty(aiRobotConfig.getRobotId())) {
            return false;
        }
        String str = "cx_special_message_guide2_" + this.f24710h.getRobotId();
        if (this.f24710h.getWelList() == null || this.f24710h.getWelList().size() <= 1) {
            MessageCenter.m16064q().m16075p(str, new MessageSetting());
            return true;
        }
        String str2 = this.f24710h.getWelList().get(1);
        C7379h c7379hM18142c = AiPrologue.m18142c(str, AiPlatform.robot);
        c7379hM18142c.m24633E0(str2);
        c7379hM18142c.m24693f0(this.f24710h.getRobotId());
        MessageCenter.m16064q().m16070F(c7379hM18142c, new MessageSetting(900L));
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue
    /* renamed from: h */
    public String mo18148h() {
        AiRobotConfig aiRobotConfig = this.f24710h;
        if (aiRobotConfig == null || TextUtils.isEmpty(aiRobotConfig.getRobotId())) {
            return null;
        }
        return AiPlatform.robot.name() + "_" + m18147g() + "_" + this.f24710h.getRobotId();
    }

    public C7917d(AiRobotConfig aiRobotConfig) {
        this.f24710h = aiRobotConfig;
    }
}
