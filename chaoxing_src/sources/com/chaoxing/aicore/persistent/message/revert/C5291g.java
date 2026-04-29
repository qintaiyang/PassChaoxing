package com.chaoxing.aicore.persistent.message.revert;

import com.chaoxing.aicore.data.AiLocalDataNew;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import p363u5.AbstractC7384m;
import p363u5.C7382k;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5291g extends AbstractC5300p {
    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: a */
    public boolean mo16199a(MessageType messageType) {
        return messageType == MessageType.LOCAL;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: c */
    public AbstractC7384m mo16200c(AiMessageCache messageCache) throws Exception {
        AiLocalDataNew aiLocalDataNew = (AiLocalDataNew) C7905a.m26113a(messageCache.getMsg(), AiLocalDataNew.class);
        if (aiLocalDataNew.getDataList() != null) {
            C7382k c7382kM16127g = C5281m.m16127g(messageCache.getMsg_id());
            c7382kM16127g.m24657y0(aiLocalDataNew);
            return c7382kM16127g;
        }
        return null;
    }
}
