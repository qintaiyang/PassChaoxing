package com.chaoxing.aicore.persistent.message.revert;

import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p207db.model.AiMessageCache;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import org.json.JSONObject;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5814d extends AbstractC5826p {
    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: a */
    public boolean mo19459a(MessageType messageType) {
        return messageType == MessageType.ERROR;
    }

    @Override // com.chaoxing.aicore.persistent.message.revert.AbstractC5826p
    /* renamed from: c */
    public AbstractC40454m mo19460c(AiMessageCache messageCache) throws Exception {
        JSONObject jSONObject = new JSONObject(messageCache.getMsg());
        int iOptInt = jSONObject.optInt(PushMessageHelper.ERROR_TYPE, -1);
        String strOptString = jSONObject.optString("content", null);
        AiErrorMessage.ErrorType errorType = AiErrorMessage.ErrorType.getErrorType(iOptInt);
        if (errorType == null) {
            return null;
        }
        AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(errorType);
        aiErrorMessageM19383c.m19438z0(strOptString);
        return aiErrorMessageM19383c;
    }
}
