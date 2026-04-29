package com.meizu.p347i;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.p345h.AbstractC28942a;
import com.meizu.p355m.C28975d;
import com.meizu.p364q0.C29012d;
import com.meizu.p373z.InterfaceC29057c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.i.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28951e extends AbstractC28947a<MessageV3> {
    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: a */
    public int mo115748a() {
        return 8;
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: d, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo115781d(MessageV3 messageV3) {
        if (messageV3 == null || TextUtils.isEmpty(messageV3.getDeviceId()) || TextUtils.isEmpty(messageV3.getTaskId())) {
            return;
        }
        String strM115764a = m115764a(messageV3.getThroughMessage());
        if (TextUtils.isEmpty(strM115764a)) {
            C29012d.m116170h(m115777c(), messageV3.getUploadDataPackageName(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp());
        } else {
            C29012d.m116170h(m115777c(), strM115764a, messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp());
        }
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo115768a(MessageV3 messageV3, InterfaceC29057c interfaceC29057c) {
        if (m115772b() == null || messageV3 == null || TextUtils.isEmpty(messageV3.getThroughMessage())) {
            return;
        }
        m115772b().mo115423c(m115777c(), messageV3.getThroughMessage());
        m115772b().mo115417a(m115777c(), messageV3.getThroughMessage(), C28975d.m115944a().m115958d(messageV3.getTaskId()).m115957c(messageV3.getSeqId()).m115956b(messageV3.getPushTimestamp()).m115954a(messageV3.getDeviceId()).m115955a().m115949f());
    }

    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: b */
    public boolean mo115750b(Intent intent) {
        DebugLogger.m115485i("AbstractMessageHandler", "start ThroughMessageHandler match");
        if (!m115769a(1, m115787g(intent))) {
            return false;
        }
        if (PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction())) {
            if ("message".equals(m115784e(intent))) {
                return true;
            }
            if (TextUtils.isEmpty(m115784e(intent))) {
                String stringExtra = intent.getStringExtra("message");
                if (!TextUtils.isEmpty(stringExtra) && !m115775b(stringExtra)) {
                    return true;
                }
            }
        }
        return PushConstants.C2DM_INTENT.equals(intent.getAction());
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public MessageV3 mo115786f(Intent intent) {
        MessageV3 messageV3 = new MessageV3();
        if (PushConstants.C2DM_INTENT.equals(intent.getAction())) {
            m115772b().mo115409a(m115777c(), intent);
            return null;
        }
        messageV3.setThroughMessage(intent.getStringExtra("message"));
        messageV3.setTaskId(m115791j(intent));
        messageV3.setDeviceId(m115780d(intent));
        messageV3.setSeqId(m115790i(intent));
        messageV3.setPushTimestamp(m115789h(intent));
        messageV3.setUploadDataPackageName(m115787g(intent));
        return messageV3;
    }

    public C28951e(Context context, AbstractC28942a abstractC28942a) {
        super(context, abstractC28942a);
    }
}
