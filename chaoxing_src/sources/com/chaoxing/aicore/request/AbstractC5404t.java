package com.chaoxing.aicore.request;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import java.lang.reflect.Field;
import okhttp3.Call;
import okhttp3.sse.EventSource;
import p363u5.AbstractC7375d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5404t {

    /* renamed from: a */
    public RequesterType f15679a;

    /* renamed from: a */
    public abstract void mo16519a(@p40.f Object... data);

    /* renamed from: e */
    public abstract void mo16520e(AbstractC7375d askMessage, String waitMsgId, @p40.f C5403s requestParam);

    /* renamed from: c */
    public void m16900c(AbstractC7375d askMessage, String waitMsgId, @p40.f C5403s requestParam) {
        C5402r.m16890b().m16894e(this.f15679a.sequenceNext(), askMessage, waitMsgId, requestParam);
    }

    public AbstractC5404t(RequesterType requestType) {
        this.f15679a = requestType;
        C5402r.m16890b().f15667a.put(requestType, this);
    }

    /* renamed from: b */
    public boolean m16899b(EventSource eventSource) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = eventSource.getClass().getDeclaredField(NotificationCompat.CATEGORY_CALL);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(eventSource);
            if (obj instanceof Call) {
                return ((Call) obj).isCanceled();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    public void m16901d(String msgId) {
        if (!TextUtils.isEmpty(msgId)) {
            AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(AiErrorMessage.ErrorType.force_stop);
            aiErrorMessageM16123c.m24680Y(msgId);
            MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
        }
    }
}
