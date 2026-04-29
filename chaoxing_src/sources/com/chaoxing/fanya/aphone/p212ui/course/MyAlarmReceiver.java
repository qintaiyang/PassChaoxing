package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MyAlarmReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static InterfaceC7117a f22563a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.MyAlarmReceiver$a */
    public interface InterfaceC7117a {
        void callback();
    }

    /* renamed from: a */
    public static void m26323a(InterfaceC7117a alarmReceiverCallback) {
        f22563a = alarmReceiverCallback;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        InterfaceC7117a interfaceC7117a = f22563a;
        if (interfaceC7117a != null) {
            interfaceC7117a.callback();
        }
    }
}
