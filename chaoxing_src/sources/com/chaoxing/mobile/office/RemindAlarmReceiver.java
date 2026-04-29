package com.chaoxing.mobile.office;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.office.bean.RemindInfo;
import com.chaoxing.mobile.office.utils.C20074a;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20083c1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.office.utils.C20146x1;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import sk.C40066e;
import sk.C40072k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RemindAlarmReceiver extends BroadcastReceiver {
    /* renamed from: a */
    public final void m78183a(Context context) {
        new C40066e().m162830g(context, false);
    }

    /* renamed from: b */
    public final void m78184b(Context context, RemindInfo remindInfo) {
        Intent intent = new Intent(context, (Class<?>) ReminderDialogActivity.class);
        intent.putExtra("remindInfo", remindInfo);
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        context.startActivity(intent);
    }

    /* renamed from: c */
    public final void m78185c(Context context) {
        if (!AccountManager.m97946E().m98012c0()) {
            C20146x1.m79516f(context);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (!C26117w.m106865q(intent.getAction()) && intent.getAction().equalsIgnoreCase(C20074a.f73701b)) {
            RemindInfo remindInfoM162914f = C40072k.m162909d(context).m162914f(intent.getLongExtra("remindId", 0L));
            if (!AccountManager.m97946E().m98012c0() && remindInfoM162914f != null && remindInfoM162914f.getOpen() != 0 && remindInfoM162914f.getOperation() != 3) {
                if (C20077a2.m79214B(context.getApplicationContext())) {
                    m78185c(context);
                    C20083c1.m79257a(context, remindInfoM162914f);
                } else {
                    m78184b(context, remindInfoM162914f);
                }
                m78183a(context);
                C6335d.m22917b().m22960c("remindTime:" + C20143w1.m79489f(remindInfoM162914f.getRemindTime()) + " happenTime:" + C20143w1.m79489f(remindInfoM162914f.getHappenTime()) + " title:" + remindInfoM162914f.getTitle());
            }
        }
    }
}
