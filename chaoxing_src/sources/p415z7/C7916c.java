package p415z7;

import android.text.TextUtils;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue;
import p363u5.C7379h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z7.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7916c extends AiPrologue {

    /* renamed from: h */
    public LearningRobot f24709h;

    @Override // com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue
    /* renamed from: f */
    public boolean mo18146f() {
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue
    /* renamed from: d */
    public boolean mo18144d() {
        LearningRobot learningRobot = this.f24709h;
        if (learningRobot == null || TextUtils.isEmpty(learningRobot.getRobotId()) || this.f24709h.getWelcome() == null || TextUtils.isEmpty(this.f24709h.getWelcome().getWelcomeMsg())) {
            return false;
        }
        String welcomeMsg = this.f24709h.getWelcome().getWelcomeMsg();
        C7379h c7379hM18141b = AiPrologue.m18141b(AiPrologue.f16568a, AiPlatform.learning);
        c7379hM18141b.m24693f0(this.f24709h.getRobotId());
        c7379hM18141b.m24639K0(true);
        c7379hM18141b.m24633E0(welcomeMsg);
        MessageCenter.m16064q().m16070F(c7379hM18141b, new MessageSetting(300L));
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue
    /* renamed from: h */
    public String mo18148h() {
        if (this.f24709h == null) {
            return null;
        }
        return AiPlatform.learning.name() + "_" + m18147g() + "_" + this.f24709h.getRobotId();
    }

    public C7916c(LearningRobot learningRobot) {
        this.f24709h = learningRobot;
    }
}
