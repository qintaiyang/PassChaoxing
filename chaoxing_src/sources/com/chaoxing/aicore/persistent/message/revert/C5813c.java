package com.chaoxing.aicore.persistent.message.revert;

import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5806l;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p207db.model.AiMessageCache;
import p1145z4.C41869a;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5813c extends AbstractC5826p {
    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: a */
    public boolean mo19459a(MessageType messageType) {
        return messageType == MessageType.COMMEND || messageType == MessageType.LLM_TEXT || messageType == MessageType.RICH_TEXT || messageType == MessageType.MENU;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: c */
    public AbstractC40454m mo19460c(AiMessageCache messageCache) throws Exception {
        return C5806l.m19378c().mo19380b(null, messageCache.getMsg_id(), (AiData) C41869a.m169301a(messageCache.getMsg(), AiData.class));
    }
}
