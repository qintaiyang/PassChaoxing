package com.taobao.agoo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.taobao.accs.client.C30191a;
import com.taobao.accs.p438a.C30174a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AgooCommondReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            context.getPackageName();
            String strM122262b = C30191a.m122262b();
            intent.setFlags(0);
            intent.setClassName(context, strM122262b);
            C30174a.m122193a(context, intent);
        } catch (Throwable unused) {
        }
    }
}
