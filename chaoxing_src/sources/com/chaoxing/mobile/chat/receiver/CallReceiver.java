package com.chaoxing.mobile.chat.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.manager.C8759o2;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.rtc.EaseCallKit;
import com.chaoxing.mobile.chat.rtc.utils.EaseCallState;
import com.chaoxing.mobile.util.C22769g0;
import com.hyphenate.util.EMLog;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (!C8759o2.m33714a().m33715b()) {
            return;
        }
        String stringExtra = intent.getStringExtra("from");
        if (!"video".equals(intent.getStringExtra("type"))) {
            if (!C22769g0.m91345a(context) && EaseCallKit.m34361v().m34378q() == EaseCallState.CALL_IDLE) {
                VoiceCallManager voiceCallManagerM32812L = VoiceCallManager.m32812L(context.getApplicationContext());
                voiceCallManagerM32812L.m32854L0(stringExtra, true, null);
                voiceCallManagerM32812L.mo32553d();
            } else {
                EMLog.m113212i("CallReceiver", "received a incoming call, EndReason.BUSY ");
                C6335d.m22919d().m23008u().mo22909i("CallReceiver", "received a incoming call, EndReason.BUSY ");
                return;
            }
        }
        EMLog.m113210d("CallReceiver", "app received a incoming call");
    }
}
