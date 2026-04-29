package com.chaoxing.study.account;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CheckAccountStatusReceive extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C6335d.m22919d().mo22952m("receive check account status " + AccountManager.m97946E().m98013d0());
        if (!AccountManager.m97946E().m98013d0() && !AccountManager.m97946E().m98012c0()) {
            if (!AccountManager.m97946E().m98017h0()) {
                AccountManager.m97946E().m97960A(false);
            }
            C24067f.m98095b(context);
            return;
        }
        C24067f.m98094a(context);
    }
}
