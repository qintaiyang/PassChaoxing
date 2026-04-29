package com.vivo.push.sdk.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.sdk.C31764a;
import com.vivo.push.util.C31802u;
import com.vivo.push.util.ContextDelegate;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CommandService extends Service {
    /* renamed from: a */
    public boolean mo128008a(String str) {
        return "com.vivo.pushservice.action.RECEIVE".equals(str);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        C31802u.m128148c("CommandService", "onBind initSuc: ");
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        C31802u.m128148c("CommandService", getClass().getSimpleName() + " -- oncreate " + getPackageName());
        super.onCreate();
        Context context = ContextDelegate.getContext(getApplicationContext());
        C31723a.m127910a().m127911a(context);
        C31764a.m128004a().m127671a(context);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        C31802u.m128148c("CommandService", getClass().getSimpleName() + " -- onStartCommand " + getPackageName());
        if (intent == null) {
            stopSelf();
            return 2;
        }
        if (mo128008a(intent.getAction())) {
            try {
                C31764a.m128004a().m128006a(getClass().getName());
                C31764a.m128004a().m128005a(intent);
            } catch (Exception e11) {
                C31802u.m128135a("CommandService", "onStartCommand -- error", e11);
            }
            stopSelf();
            return 2;
        }
        C31802u.m128134a("CommandService", getPackageName() + " receive invalid action " + intent.getAction());
        stopSelf();
        return 2;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }
}
