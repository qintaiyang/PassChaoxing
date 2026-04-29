package com.meizu.p357n;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.p331a.C28870b;
import com.meizu.p345h.AbstractC28942a;
import com.meizu.p347i.AbstractC28947a;
import com.meizu.p349j.C28956a;
import com.meizu.p355m.C28973b;
import com.meizu.p355m.C28979h;
import com.meizu.p364q0.C29012d;
import com.meizu.p373z.InterfaceC29057c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.n.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28989f extends AbstractC28947a<C28979h> {
    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: a */
    public int mo115748a() {
        return 262144;
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo115781d(C28979h c28979h) {
        C29012d.m116169g(m115777c(), c28979h.m115999c(), c28979h.m115997a().m115933b().m115979a(), c28979h.m115997a().m115933b().m115986d(), c28979h.m115997a().m115933b().m115984c(), c28979h.m115997a().m115933b().m115988e());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    @Override // com.meizu.p345h.InterfaceC28944c
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo115750b(Intent intent) {
        int iM115923a;
        DebugLogger.m115485i("AbstractMessageHandler", "start WithDrawMessageHandler match");
        String stringExtra = intent.getStringExtra(PushConstants.MZ_PUSH_CONTROL_MESSAGE);
        if (!TextUtils.isEmpty(stringExtra)) {
            C28973b c28973bM115929a = C28973b.m115929a(stringExtra);
            iM115923a = c28973bM115929a.m115930a() != null ? c28973bM115929a.m115930a().m115923a() : 0;
        }
        return PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && "4".equals(String.valueOf(iM115923a));
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C28979h mo115786f(Intent intent) {
        String stringExtra = intent.getStringExtra(PushConstants.MZ_PUSH_CONTROL_MESSAGE);
        String stringExtra2 = intent.getStringExtra(PushConstants.EXTRA_APP_PUSH_SEQ_ID);
        return new C28979h(intent.getStringExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE), m115787g(intent), stringExtra, intent.getStringExtra(PushConstants.MZ_PUSH_MESSAGE_STATISTICS_IMEI_KEY), stringExtra2);
    }

    public C28989f(Context context, AbstractC28942a abstractC28942a) {
        super(context, abstractC28942a);
    }

    @Override // com.meizu.p347i.AbstractC28947a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo115768a(C28979h c28979h, InterfaceC29057c interfaceC29057c) {
        NotificationManager notificationManager = (NotificationManager) m115777c().getSystemService("notification");
        if (notificationManager != null) {
            DebugLogger.m115483e("AbstractMessageHandler", "start cancel notification id " + c28979h.m115998b());
            notificationManager.cancel(c28979h.m115998b());
            C28956a c28956aM115406a = C28870b.m115401a(m115777c()).m115406a();
            if (c28956aM115406a != null) {
                c28956aM115406a.m115816a(c28979h.m115998b());
            }
        }
    }
}
