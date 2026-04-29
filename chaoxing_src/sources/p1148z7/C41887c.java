package p1148z7;

import android.text.TextUtils;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue;
import p978u5.C40449h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z7.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41887c extends AiPrologue {

    /* renamed from: h */
    public LearningRobot f151990h;

    @Override // com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue
    /* renamed from: f */
    public boolean mo21396f() {
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue
    /* renamed from: d */
    public boolean mo21394d() {
        LearningRobot learningRobot = this.f151990h;
        if (learningRobot == null || TextUtils.isEmpty(learningRobot.getRobotId()) || this.f151990h.getWelcome() == null || TextUtils.isEmpty(this.f151990h.getWelcome().getWelcomeMsg())) {
            return false;
        }
        String welcomeMsg = this.f151990h.getWelcome().getWelcomeMsg();
        C40449h c40449hM21391b = AiPrologue.m21391b(AiPrologue.f18295a, AiPlatform.learning);
        c40449hM21391b.m164471f0(this.f151990h.getRobotId());
        c40449hM21391b.m164417K0(true);
        c40449hM21391b.m164411E0(welcomeMsg);
        MessageCenter.m19324q().m19330F(c40449hM21391b, new MessageSetting(300L));
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue
    /* renamed from: h */
    public String mo21398h() {
        if (this.f151990h == null) {
            return null;
        }
        return AiPlatform.learning.name() + "_" + m21397g() + "_" + this.f151990h.getRobotId();
    }

    public C41887c(LearningRobot learningRobot) {
        this.f151990h = learningRobot;
    }
}
