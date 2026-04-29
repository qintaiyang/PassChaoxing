package com.chaoxing.aicore.persistent.message.revert;

import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p207db.model.AiMessageCache;
import p1145z4.C41869a;
import p978u5.AbstractC40454m;
import p978u5.AbstractC40462u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5821k extends AbstractC5826p {
    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: a */
    public boolean mo19459a(MessageType messageType) {
        return messageType == MessageType.COZE_TEXT;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: c */
    public AbstractC40454m mo19460c(AiMessageCache messageCache) throws Exception {
        CozeMessageData cozeMessageData = (CozeMessageData) C41869a.m169301a(messageCache.getMsg(), CozeMessageData.class);
        AbstractC40462u abstractC40462uM19399s = C5807m.m19399s(cozeMessageData);
        if (cozeMessageData != null) {
            abstractC40462uM19399s.m164456W(cozeMessageData.getBot_name());
        }
        return abstractC40462uM19399s;
    }
}
