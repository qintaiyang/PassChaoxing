package com.chaoxing.aicore.persistent.message.revert;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiAskData;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5280l;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import p363u5.AbstractC7384m;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5293i extends AbstractC5300p {
    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: a */
    public boolean mo16199a(MessageType messageType) {
        return messageType == MessageType.TEXT;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: c */
    public AbstractC7384m mo16200c(AiMessageCache messageCache) throws Exception {
        if (TextUtils.equals(messageCache.getTo_uid(), C5281m.f15345a)) {
            return C5281m.m16138r(((AiAskData) C7905a.m26113a(messageCache.getMsg(), AiAskData.class)).getAsk());
        }
        return C5280l.m16118c().mo16120b(null, messageCache.getMsg_id(), (AiData) C7905a.m26113a(messageCache.getMsg(), AiData.class));
    }
}
