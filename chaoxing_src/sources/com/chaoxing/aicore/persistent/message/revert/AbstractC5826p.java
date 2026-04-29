package com.chaoxing.aicore.persistent.message.revert;

import android.text.TextUtils;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.message.model.MessageType;
import com.chaoxing.aicore.persistent.message.p207db.model.AiMessageCache;
import p1145z4.C41869a;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.revert.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5826p {
    /* renamed from: a */
    public abstract boolean mo19459a(MessageType messageType);

    /* renamed from: c */
    public abstract AbstractC40454m mo19460c(AiMessageCache messageCache) throws Exception;

    /* renamed from: b */
    public static MessageExtra m19464b(String extraJson) {
        try {
            if (!TextUtils.isEmpty(extraJson)) {
                return (MessageExtra) C41869a.m169301a(extraJson, MessageExtra.class);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
