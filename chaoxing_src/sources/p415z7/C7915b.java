package p415z7;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.coze.C5178f;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue;
import java.util.ArrayList;
import java.util.List;
import p363u5.C7379h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z7.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7915b extends AiPrologue {

    /* renamed from: h */
    public final AiCozeConfig f24708h;

    @Override // com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue
    /* renamed from: d */
    public boolean mo18144d() {
        AiCozeConfig aiCozeConfig = this.f24708h;
        if (aiCozeConfig == null || TextUtils.isEmpty(aiCozeConfig.getRobotId()) || !this.f24708h.isPrepared()) {
            return false;
        }
        if (TextUtils.isEmpty(this.f24708h.getPrologue())) {
            return true;
        }
        String robotId = this.f24708h.getRobotId();
        String strM15857h = C5178f.m15852g().m15857h(robotId);
        C7379h c7379hM18141b = AiPrologue.m18141b("cx_special_message_guide_" + robotId, AiPlatform.coze);
        c7379hM18141b.m24633E0(this.f24708h.getPrologue());
        c7379hM18141b.m24693f0(robotId);
        c7379hM18141b.m24716r0(strM15857h);
        MessageCenter.m16064q().m16070F(c7379hM18141b, new MessageSetting(300L));
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue
    /* renamed from: f */
    public boolean mo18146f() {
        AiCozeConfig aiCozeConfig = this.f24708h;
        if (aiCozeConfig == null || TextUtils.isEmpty(aiCozeConfig.getRobotId()) || !this.f24708h.isPrepared()) {
            return false;
        }
        String robotId = this.f24708h.getRobotId();
        String str = "cx_special_message_guide2_" + robotId;
        List<AiGuideQuestion> listM26186l = m26186l(this.f24708h);
        if (listM26186l == null || listM26186l.isEmpty()) {
            MessageCenter.m16064q().m16075p(str, new MessageSetting());
            return true;
        }
        String strM15857h = C5178f.m15852g().m15857h(robotId);
        C7379h c7379hM18142c = AiPrologue.m18142c(str, AiPlatform.coze);
        c7379hM18142c.m24637I0(listM26186l);
        c7379hM18142c.m24693f0(robotId);
        c7379hM18142c.m24716r0(strM15857h);
        MessageCenter.m16064q().m16070F(c7379hM18142c, new MessageSetting(900L));
        return true;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue
    /* renamed from: h */
    public String mo18148h() {
        if (this.f24708h == null) {
            return null;
        }
        return AiPlatform.coze.name() + "_" + m18147g() + "_" + this.f24708h.getRobotId();
    }

    public C7915b(AiCozeConfig aiCozeConfig) {
        this.f24708h = aiCozeConfig;
    }

    /* renamed from: l */
    public static List<AiGuideQuestion> m26186l(@NonNull AiCozeConfig aiCozeConfig) {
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
