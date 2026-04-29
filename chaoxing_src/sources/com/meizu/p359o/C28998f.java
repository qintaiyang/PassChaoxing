package com.meizu.p359o;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.platform.message.C28904a;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;
import com.meizu.p345h.AbstractC28942a;
import com.meizu.p347i.AbstractC28947a;
import com.meizu.p364q0.C29010b;
import com.meizu.p373z.InterfaceC29057c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.o.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28998f extends AbstractC28947a<UnRegisterStatus> {
    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: a */
    public int mo115748a() {
        return 1024;
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo115768a(UnRegisterStatus unRegisterStatus, InterfaceC29057c interfaceC29057c) {
        if (m115772b() == null || unRegisterStatus == null) {
            return;
        }
        m115772b().mo115415a(m115777c(), unRegisterStatus);
    }

    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: b */
    public boolean mo115750b(Intent intent) {
        DebugLogger.m115485i("AbstractMessageHandler", "start UnRegisterStatusHandler match");
        return PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_UNREGISTER_STATUS.equals(m115784e(intent));
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public UnRegisterStatus mo115786f(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra(PushConstants.MZ_MESSAGE_VALUE);
            UnRegisterStatus unRegisterStatusM115532e = !TextUtils.isEmpty(stringExtra) ? C28904a.m115532e(stringExtra) : (UnRegisterStatus) intent.getSerializableExtra(PushConstants.EXTRA_APP_PUSH_UNREGISTER_STATUS);
            if (unRegisterStatusM115532e.isUnRegisterSuccess()) {
                C29010b.m116132g(m115777c(), "", m115777c().getPackageName());
            }
            return unRegisterStatusM115532e;
        } catch (Exception e11) {
            DebugLogger.m115483e("AbstractMessageHandler", "UnRegisterStatus getMessage error, " + e11.getMessage());
            return null;
        }
    }

    public C28998f(Context context, AbstractC28942a abstractC28942a) {
        super(context, abstractC28942a);
    }
}
