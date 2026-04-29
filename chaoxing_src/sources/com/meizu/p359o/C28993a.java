package com.meizu.p359o;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.meizu.cloud.pushsdk.platform.message.C28904a;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.p345h.AbstractC28942a;
import com.meizu.p347i.AbstractC28947a;
import com.meizu.p364q0.C29010b;
import com.meizu.p373z.InterfaceC29057c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.o.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28993a extends AbstractC28947a<PushSwitchStatus> {
    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: a */
    public int mo115748a() {
        return 256;
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo115768a(PushSwitchStatus pushSwitchStatus, InterfaceC29057c interfaceC29057c) {
        if (m115772b() == null || pushSwitchStatus == null) {
            return;
        }
        m115772b().mo115411a(m115777c(), pushSwitchStatus);
    }

    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: b */
    public boolean mo115750b(Intent intent) {
        DebugLogger.m115485i("AbstractMessageHandler", "start PushSwitchStatusHandler match");
        return PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_PUSH_STATUS.equals(m115784e(intent));
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public PushSwitchStatus mo115786f(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra(PushConstants.MZ_MESSAGE_VALUE);
            PushSwitchStatus pushSwitchStatusM115521a = !TextUtils.isEmpty(stringExtra) ? C28904a.m115521a(stringExtra) : (PushSwitchStatus) intent.getSerializableExtra(PushConstants.EXTRA_APP_PUSH_SWITCH_STATUS);
            if (BasicPushStatus.SUCCESS_CODE.equals(pushSwitchStatusM115521a.getCode())) {
                String strM115787g = m115787g(intent);
                DebugLogger.m115483e("AbstractMessageHandler", "PushSwitchStatusHandler update local " + strM115787g + " switch status " + pushSwitchStatusM115521a);
                C29010b.m116115a(m115777c(), strM115787g, pushSwitchStatusM115521a.isSwitchNotificationMessage());
                C29010b.m116121b(m115777c(), strM115787g, pushSwitchStatusM115521a.isSwitchThroughMessage());
            }
            return pushSwitchStatusM115521a;
        } catch (Exception e11) {
            DebugLogger.m115483e("AbstractMessageHandler", "PushSwitchStatus getMessage error, " + e11.getMessage());
            return null;
        }
    }

    public C28993a(Context context, AbstractC28942a abstractC28942a) {
        super(context, abstractC28942a);
    }
}
