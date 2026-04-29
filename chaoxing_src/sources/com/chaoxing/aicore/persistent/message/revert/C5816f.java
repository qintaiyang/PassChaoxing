package com.chaoxing.aicore.persistent.message.revert;

import com.chaoxing.aicore.data.AiIntentData;
import com.chaoxing.aicore.data.AiIntentListData;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p207db.model.AiMessageCache;
import java.util.ArrayList;
import p1145z4.C41869a;
import p978u5.AbstractC40454m;
import p978u5.C40450i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5816f extends AbstractC5826p {
    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: a */
    public boolean mo19459a(MessageType messageType) {
        return messageType == MessageType.INTENT || messageType == MessageType.INTENT_LIST;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: c */
    public AbstractC40454m mo19460c(AiMessageCache messageCache) throws Exception {
        MessageType messageTypeValueOf = MessageType.valueOf(messageCache.getMsg_type());
        if (messageTypeValueOf == MessageType.INTENT) {
            AiIntentData aiIntentData = (AiIntentData) C41869a.m169301a(messageCache.getMsg(), AiIntentData.class);
            AiIntentListData aiIntentListData = new AiIntentListData();
            ArrayList arrayList = new ArrayList();
            arrayList.add(aiIntentData);
            aiIntentListData.setData(arrayList);
            aiIntentListData.setType(aiIntentData.getType());
            aiIntentListData.setAnswer(aiIntentData.getAnswer());
            C40450i c40450iM19385e = C5807m.m19385e(messageCache.getMsg_id());
            c40450iM19385e.m164424x0(aiIntentListData);
            return c40450iM19385e;
        }
        if (messageTypeValueOf == MessageType.INTENT_LIST) {
            AiIntentListData aiIntentListData2 = (AiIntentListData) C41869a.m169301a(messageCache.getMsg(), AiIntentListData.class);
            C40450i c40450iM19385e2 = C5807m.m19385e(messageCache.getMsg_id());
            c40450iM19385e2.m164424x0(aiIntentListData2);
            return c40450iM19385e2;
        }
        return null;
    }
}
