package com.umeng.message.proguard;

import android.app.Application;
import android.content.IntentFilter;
import android.os.Build;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.y9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31306y9 {

    /* renamed from: a */
    public static boolean f120387a;

    /* renamed from: a */
    public static synchronized void m126907a() {
        Application applicationM126914a;
        if (!f120387a && (applicationM126914a = AbstractC31313z5.m126914a()) != null) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                if (Build.VERSION.SDK_INT >= 33) {
                    applicationM126914a.registerReceiver(new C31305y8(), intentFilter, 2);
                } else {
                    applicationM126914a.registerReceiver(new C31305y8(), intentFilter);
                }
            } catch (Throwable unused) {
            }
            f120387a = true;
        }
    }
}
