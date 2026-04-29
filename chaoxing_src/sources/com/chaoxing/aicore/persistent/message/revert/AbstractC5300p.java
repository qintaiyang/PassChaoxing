package com.chaoxing.aicore.persistent.message.revert;

import android.text.TextUtils;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import p363u5.AbstractC7384m;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5300p {
    /* renamed from: a */
    public abstract boolean mo16199a(MessageType messageType);

    /* renamed from: c */
    public abstract AbstractC7384m mo16200c(AiMessageCache messageCache) throws Exception;

    /* renamed from: b */
    public static MessageExtra m16204b(String extraJson) {
        try {
            if (!TextUtils.isEmpty(extraJson)) {
                return (MessageExtra) C7905a.m26113a(extraJson, MessageExtra.class);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
