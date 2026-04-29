package com.chaoxing.aicore.persistent.message.revert;

import com.chaoxing.aicore.data.AiCmdData;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p207db.model.AiMessageCache;
import p1145z4.C41869a;
import p566f5.C32966b;
import p978u5.AbstractC40454m;
import p978u5.C40447f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5812b extends AbstractC5826p {
    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: a */
    public boolean mo19459a(MessageType messageType) {
        return messageType == MessageType.CMD;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: c */
    public AbstractC40454m mo19460c(AiMessageCache messageCache) throws Exception {
        AiCmdData aiCmdData = (AiCmdData) C41869a.m169301a(messageCache.getMsg(), AiCmdData.class);
        String robotNickname = null;
        if (aiCmdData.getAiResource() == null) {
            return null;
        }
        C40447f c40447fM19381a = C5807m.m19381a(aiCmdData.getData(), aiCmdData.getAiResource().getTitle(), aiCmdData.getAiResource().getLogo(), aiCmdData.getAiResource().getExtJson());
        if (aiCmdData.getData() != null) {
            if (C32966b.m134026l(aiCmdData.getData().getRobotId())) {
                robotNickname = aiCmdData.getData().getRobotNickname();
            }
            c40447fM19381a.m164456W(robotNickname);
        }
        return c40447fM19381a;
    }
}
