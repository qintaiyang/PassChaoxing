package com.chaoxing.aicore.persistent.message.revert;

import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import org.json.JSONObject;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5288d extends AbstractC5300p {
    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: a */
    public boolean mo16199a(MessageType messageType) {
        return messageType == MessageType.ERROR;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5300p
    /* renamed from: c */
    public AbstractC7384m mo16200c(AiMessageCache messageCache) throws Exception {
        JSONObject jSONObject = new JSONObject(messageCache.getMsg());
        int iOptInt = jSONObject.optInt("error_type", -1);
        String strOptString = jSONObject.optString("content", null);
        AiErrorMessage.ErrorType errorType = AiErrorMessage.ErrorType.getErrorType(iOptInt);
        if (errorType == null) {
            return null;
        }
        AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(errorType);
        aiErrorMessageM16123c.m16178z0(strOptString);
        return aiErrorMessageM16123c;
    }
}
