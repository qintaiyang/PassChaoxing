package com.toofifi.mobile.receiver;

import a30.ApplicationC0064a;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.common.AppStatusManager;
import com.toofifi.mobile.component.net.UdpService;
import com.toofifi.mobile.p456ui.activity.ActivityC30644b;
import com.toofifi.mobile.p456ui.activity.MainActivityNew;
import u20.C40428h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class OemApiBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f116779a = "OemApiBroadcastReceiver";

    public OemApiBroadcastReceiver() {
        new IntentFilter();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if ("com.toofifi.mobile.action.start_mirror".equals(action)) {
            Log.e(f116779a, "receiver action=ACTION_START_MIRROR");
            if (ApplicationC0064a.m247b().f216a != null) {
                UdpService udpService = ApplicationC0064a.m247b().f216a;
                udpService.getClass();
                if (ApplicationC0064a.m247b().f216a.m123782c() == 0) {
                    ApplicationC0064a.m247b().f216a.m123824y0(C40428h.f147602n);
                } else {
                    Intent intent2 = new Intent(udpService, (Class<?>) ActivityC30644b.class);
                    intent2.setFlags(268435456);
                    udpService.startActivity(intent2);
                }
                C30496d.m123640d().m123647h(MainActivityNew.class.hashCode(), 4212);
                return;
            }
            return;
        }
        if ("com.toofifi.mobile.action.stop_mirror".equals(action)) {
            Log.e(f116779a, "receiver action=ACTION_STOP_MIRROR");
            if (ApplicationC0064a.m247b().f216a != null) {
                UdpService udpService2 = ApplicationC0064a.m247b().f216a;
                udpService2.getClass();
                if (!AppStatusManager.m123664h() && !AppStatusManager.m123665i()) {
                    if (AppStatusManager.m123667k() || AppStatusManager.m123668l()) {
                        udpService2.m123777X0();
                        return;
                    }
                    return;
                }
                udpService2.m123745E0();
                return;
            }
            return;
        }
        int iM123673q = 0;
        if ("com.toofifi.mobile.action.get_play_status1".equals(action)) {
            if (ApplicationC0064a.m247b().f216a != null) {
                ApplicationC0064a.m247b().f216a.getClass();
                iM123673q = AppStatusManager.m123673q();
            }
            Log.e(f116779a, "receiver action=ACTION_GET_PLAY_STATUS1, status=" + iM123673q);
            Intent intent3 = new Intent("com.toofifi.mobile.action.get_play_status2");
            intent3.putExtra("get_play_status", iM123673q);
            context.sendBroadcast(intent3);
            return;
        }
        if ("com.toofifi.mobile.action.get_play_status2".equals(action)) {
            int intExtra = intent.getIntExtra("get_play_status", 0);
            Log.e(f116779a, "receiver action=ACTION_GET_PLAY_STATUS2, status=" + intExtra);
        }
    }
}
