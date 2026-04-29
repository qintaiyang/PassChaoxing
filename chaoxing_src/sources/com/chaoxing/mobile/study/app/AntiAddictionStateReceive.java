package com.chaoxing.mobile.study.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.library.app.C8104e;
import java.util.concurrent.TimeUnit;
import mm.C37783a;
import p887qj.C39292a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AntiAddictionStateReceive extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (!C8104e.m30969l().m30985s() && C39292a.m159901a().m159902b(context)) {
            long jM155430d = C37783a.m155428b().m155430d();
            long jM159903c = C39292a.m159901a().m159903c(context);
            if (jM155430d > 0 && jM159903c > 0 && Math.abs(jM155430d - jM159903c) <= TimeUnit.MINUTES.toMillis(1L)) {
                context.startActivity(new Intent(context, (Class<?>) AntiAddictionWarningActivity.class).addFlags(268435456));
            }
        }
    }
}
