package com.taobao.agoo;

import android.content.Context;
import com.taobao.accs.client.C30191a;
import com.taobao.accs.utl.ALog;
import org.android.agoo.message.MessageReceiverService;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TaobaoMessageIntentReceiverService extends MessageReceiverService {
    @Override // org.android.agoo.message.MessageReceiverService
    public String getIntentServiceClassName(Context context) {
        ALog.m122471w("Taobao", "getPackage Name=" + context.getPackageName(), new Object[0]);
        context.getPackageName();
        return C30191a.m122262b();
    }
}
