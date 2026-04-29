package com.chaoxing.aicore.request;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import java.lang.reflect.Field;
import okhttp3.Call;
import okhttp3.sse.EventSource;
import p40.InterfaceC38910f;
import p978u5.AbstractC40445d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5930t {

    /* renamed from: a */
    public RequesterType f17406a;

    /* renamed from: a */
    public abstract void mo19779a(@InterfaceC38910f Object... data);

    /* renamed from: e */
    public abstract void mo4551e(AbstractC40445d askMessage, String waitMsgId, @InterfaceC38910f C5929s requestParam);

    /* renamed from: c */
    public void m20159c(AbstractC40445d askMessage, String waitMsgId, @InterfaceC38910f C5929s requestParam) {
        C5928r.m20149b().m20153e(this.f17406a.sequenceNext(), askMessage, waitMsgId, requestParam);
    }

    public AbstractC5930t(RequesterType requestType) {
        this.f17406a = requestType;
        C5928r.m20149b().f17394a.put(requestType, this);
    }

    /* renamed from: b */
    public boolean m20158b(EventSource eventSource) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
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
    public void m20160d(String msgId) {
        if (!TextUtils.isEmpty(msgId)) {
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(AiErrorMessage.ErrorType.force_stop);
            aiErrorMessageM19383c.m164458Y(msgId);
            MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        }
    }
}
