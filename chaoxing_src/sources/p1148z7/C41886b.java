package p1148z7;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.coze.C5704f;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue;
import java.util.ArrayList;
import java.util.List;
import p978u5.C40449h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z7.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41886b extends AiPrologue {

    /* renamed from: h */
    public final AiCozeConfig f151989h;

    @Override // com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue
    /* renamed from: d */
    public boolean mo21394d() {
        AiCozeConfig aiCozeConfig = this.f151989h;
        if (aiCozeConfig == null || TextUtils.isEmpty(aiCozeConfig.getRobotId()) || !this.f151989h.isPrepared()) {
            return false;
        }
        if (TextUtils.isEmpty(this.f151989h.getPrologue())) {
            return true;
        }
        String robotId = this.f151989h.getRobotId();
        String strM19117h = C5704f.m19112g().m19117h(robotId);
        C40449h c40449hM21391b = AiPrologue.m21391b("cx_special_message_guide_" + robotId, AiPlatform.coze);
        c40449hM21391b.m164411E0(this.f151989h.getPrologue());
        c40449hM21391b.m164471f0(robotId);
        c40449hM21391b.m164494r0(strM19117h);
        MessageCenter.m19324q().m19330F(c40449hM21391b, new MessageSetting(300L));
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue
    /* renamed from: f */
    public boolean mo21396f() {
        AiCozeConfig aiCozeConfig = this.f151989h;
        if (aiCozeConfig == null || TextUtils.isEmpty(aiCozeConfig.getRobotId()) || !this.f151989h.isPrepared()) {
            return false;
        }
        String robotId = this.f151989h.getRobotId();
        String str = "cx_special_message_guide2_" + robotId;
        List<AiGuideQuestion> listM169336l = m169336l(this.f151989h);
        if (listM169336l == null || listM169336l.isEmpty()) {
            MessageCenter.m19324q().m19335p(str, new MessageSetting());
            return true;
        }
        String strM19117h = C5704f.m19112g().m19117h(robotId);
        C40449h c40449hM21392c = AiPrologue.m21392c(str, AiPlatform.coze);
        c40449hM21392c.m164415I0(listM169336l);
        c40449hM21392c.m164471f0(robotId);
        c40449hM21392c.m164494r0(strM19117h);
        MessageCenter.m19324q().m19330F(c40449hM21392c, new MessageSetting(900L));
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue
    /* renamed from: h */
    public String mo21398h() {
        if (this.f151989h == null) {
            return null;
        }
        return AiPlatform.coze.name() + "_" + m21397g() + "_" + this.f151989h.getRobotId();
    }

    public C41886b(AiCozeConfig aiCozeConfig) {
        this.f151989h = aiCozeConfig;
    }

    /* renamed from: l */
    public static List<AiGuideQuestion> m169336l(@NonNull AiCozeConfig aiCozeConfig) {
        if (aiCozeConfig.getSuggested_questions() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : aiCozeConfig.getSuggested_questions()) {
            AiGuideQuestion aiGuideQuestion = new AiGuideQuestion();
            aiGuideQuestion.setTitle(str);
            arrayList.add(aiGuideQuestion);
        }
        return arrayList;
    }
}
