package com.chaoxing.aicore.persistent.message.revert;

import com.chaoxing.aicore.data.AiIntentData;
import com.chaoxing.aicore.data.AiIntentListData;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import java.util.ArrayList;
import p363u5.AbstractC7384m;
import p363u5.C7380i;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5290f extends AbstractC5300p {
    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: a */
    public boolean mo16199a(MessageType messageType) {
        return messageType == MessageType.INTENT || messageType == MessageType.INTENT_LIST;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: c */
    public AbstractC7384m mo16200c(AiMessageCache messageCache) throws Exception {
        MessageType messageTypeValueOf = MessageType.valueOf(messageCache.getMsg_type());
        if (messageTypeValueOf == MessageType.INTENT) {
            AiIntentData aiIntentData = (AiIntentData) C7905a.m26113a(messageCache.getMsg(), AiIntentData.class);
            AiIntentListData aiIntentListData = new AiIntentListData();
            ArrayList arrayList = new ArrayList();
            arrayList.add(aiIntentData);
            aiIntentListData.setData(arrayList);
            aiIntentListData.setType(aiIntentData.getType());
            aiIntentListData.setAnswer(aiIntentData.getAnswer());
            C7380i c7380iM16125e = C5281m.m16125e(messageCache.getMsg_id());
            c7380iM16125e.m24646x0(aiIntentListData);
            return c7380iM16125e;
        }
        if (messageTypeValueOf == MessageType.INTENT_LIST) {
            AiIntentListData aiIntentListData2 = (AiIntentListData) C7905a.m26113a(messageCache.getMsg(), AiIntentListData.class);
            C7380i c7380iM16125e2 = C5281m.m16125e(messageCache.getMsg_id());
            c7380iM16125e2.m24646x0(aiIntentListData2);
            return c7380iM16125e2;
        }
        return null;
    }
}
