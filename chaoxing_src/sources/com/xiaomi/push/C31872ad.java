package com.xiaomi.push;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ad */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31872ad {
    /* renamed from: a */
    public static boolean m128576a(Context context) {
        try {
            return ((KeyguardManager) context.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
        } catch (Exception e11) {
            AbstractC31818b.m128231a(e11);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m128577b(Context context) {
        Intent intentM130582a = null;
        try {
            intentM130582a = C32100m.m130582a(context, (BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), (String) null, (Handler) null);
        } catch (Exception unused) {
        }
        if (intentM130582a == null) {
            return false;
        }
        int intExtra = intentM130582a.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }
}
