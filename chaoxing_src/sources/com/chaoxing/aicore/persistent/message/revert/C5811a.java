package com.chaoxing.aicore.persistent.message.revert;

import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p207db.model.AiMessageCache;
import p1145z4.C41869a;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5811a extends AbstractC5826p {
    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: a */
    public boolean mo19459a(MessageType messageType) {
        return messageType == MessageType.AGENT_FILE || messageType == MessageType.AGENT_IMAGE;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: c */
    public AbstractC40454m mo19460c(AiMessageCache messageCache) throws Exception {
        MessageType messageTypeValueOf = MessageType.valueOf(messageCache.getMsg_type());
        if (messageTypeValueOf == MessageType.AGENT_IMAGE) {
            return C5807m.m19397q((AiAgentImage) C41869a.m169301a(messageCache.getMsg(), AiAgentImage.class));
        }
        if (messageTypeValueOf == MessageType.AGENT_FILE) {
            return C5807m.m19396p((AiAgentFile) C41869a.m169301a(messageCache.getMsg(), AiAgentFile.class));
        }
        return null;
    }
}
