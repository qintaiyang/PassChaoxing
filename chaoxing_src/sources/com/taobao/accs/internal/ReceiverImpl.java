package com.taobao.accs.internal;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.taobao.accs.base.IBaseReceiver;
import com.taobao.accs.client.C30191a;
import com.taobao.accs.p438a.C30174a;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30255j;
import com.taobao.accs.utl.UtilityImpl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ReceiverImpl implements IBaseReceiver {
    @Override // com.taobao.accs.base.IBaseReceiver
    public void onReceive(Context context, Intent intent) {
        ALog.m122465d("ReceiverImpl", "ReceiverImpl onReceive begin......", new Object[0]);
        if (intent == null || TextUtils.isEmpty(intent.getAction())) {
            intent = new Intent();
        }
        try {
            if (UtilityImpl.m122504e(context)) {
                intent.setClassName(context.getPackageName(), C30255j.channelService);
                C30174a.m122193a(context.getApplicationContext(), intent);
            }
            if (UtilityImpl.m122506f(context)) {
                context.getPackageName();
                intent.setClassName(context, C30191a.m122262b());
                C30174a.m122193a(context.getApplicationContext(), intent);
            }
        } catch (Throwable th2) {
            ALog.m122467e("ReceiverImpl", "ReceiverImpl onReceive,exception,e=" + th2.getMessage(), new Object[0]);
        }
    }
}
