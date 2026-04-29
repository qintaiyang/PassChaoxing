package com.meizu.p347i;

import android.content.Context;
import android.content.Intent;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.notification.MPushMessage;
import com.meizu.p345h.AbstractC28942a;
import com.meizu.p364q0.C29012d;
import com.meizu.p373z.InterfaceC29057c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.i.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28948b extends C28949c {
    @Override // com.meizu.p347i.C28949c, com.meizu.p345h.InterfaceC28944c
    /* renamed from: a */
    public int mo115748a() {
        return 2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.meizu.p347i.C28949c, com.meizu.p347i.AbstractC28947a
    /* renamed from: a */
    public void mo115768a(MessageV3 messageV3, InterfaceC29057c interfaceC29057c) {
        if (interfaceC29057c != null) {
            interfaceC29057c.mo116514a(messageV3);
            m115772b().mo115420b(m115777c(), MzPushMessage.fromMessageV3(messageV3));
        }
    }

    @Override // com.meizu.p347i.C28949c, com.meizu.p345h.InterfaceC28944c
    /* renamed from: b */
    public boolean mo115750b(Intent intent) {
        DebugLogger.m115485i("AbstractMessageHandler", "start MessageV2Handler match");
        return m115769a(0, m115787g(intent)) && PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_NOTIFICATION_SHOW.equals(m115784e(intent));
    }

    @Override // com.meizu.p347i.C28949c, com.meizu.p347i.AbstractC28947a
    /* renamed from: l */
    public MessageV3 mo115786f(Intent intent) {
        MPushMessage mPushMessage = (MPushMessage) intent.getSerializableExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE);
        return MessageV3.parse(m115787g(intent), m115780d(intent), mPushMessage.getTaskId(), mPushMessage);
    }

    public C28948b(Context context, AbstractC28942a abstractC28942a) {
        super(context, abstractC28942a);
    }

    @Override // com.meizu.p347i.C28949c, com.meizu.p347i.AbstractC28947a
    /* renamed from: g */
    public void mo115779c(MessageV3 messageV3) {
        C29012d.m116168f(m115777c(), messageV3.getUploadDataPackageName(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp(), messageV3.getDelayedReportMillis());
    }

    @Override // com.meizu.p347i.C28949c, com.meizu.p347i.AbstractC28947a
    /* renamed from: h */
    public void mo115781d(MessageV3 messageV3) {
        C29012d.m116164d(m115777c(), messageV3.getUploadDataPackageName(), messageV3.getDeviceId(), messageV3.getTaskId(), messageV3.getSeqId(), messageV3.getPushTimestamp(), messageV3.getDelayedReportMillis());
    }
}
