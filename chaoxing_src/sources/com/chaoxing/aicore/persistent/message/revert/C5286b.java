package com.chaoxing.aicore.persistent.message.revert;

import com.chaoxing.aicore.data.AiCmdData;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import p206f5.C5844b;
import p363u5.AbstractC7384m;
import p363u5.C7377f;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5286b extends AbstractC5300p {
    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: a */
    public boolean mo16199a(MessageType messageType) {
        return messageType == MessageType.CMD;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: c */
    public AbstractC7384m mo16200c(AiMessageCache messageCache) throws Exception {
        AiCmdData aiCmdData = (AiCmdData) C7905a.m26113a(messageCache.getMsg(), AiCmdData.class);
        String robotNickname = null;
        if (aiCmdData.getAiResource() == null) {
            return null;
        }
        C7377f c7377fM16121a = C5281m.m16121a(aiCmdData.getData(), aiCmdData.getAiResource().getTitle(), aiCmdData.getAiResource().getLogo(), aiCmdData.getAiResource().getExtJson());
        if (aiCmdData.getData() != null) {
            if (C5844b.m19697l(aiCmdData.getData().getRobotId())) {
                robotNickname = aiCmdData.getData().getRobotNickname();
            }
            c7377fM16121a.m24678W(robotNickname);
        }
        return c7377fM16121a;
    }
}
