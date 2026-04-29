package com.xiaomi.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32100m {

    /* renamed from: a */
    private static volatile Handler f123795a;

    /* renamed from: a */
    private static final Object f123796a = new Object();

    /* renamed from: b */
    private static volatile Handler f123797b;

    /* renamed from: a */
    public static Handler m130584a() {
        if (f123797b == null) {
            synchronized (f123796a) {
                try {
                    if (f123797b == null) {
                        HandlerThread handlerThread = new HandlerThread("receiver_task");
                        handlerThread.start();
                        f123797b = new Handler(handlerThread.getLooper());
                    }
                } finally {
                }
            }
        }
        return f123797b;
    }

    /* renamed from: b */
    private static Handler m130585b() {
        if (f123795a == null) {
            synchronized (C32100m.class) {
                try {
                    if (f123795a == null) {
                        HandlerThread handlerThread = new HandlerThread("handle_receiver");
                        handlerThread.start();
                        f123795a = new Handler(handlerThread.getLooper());
                    }
                } finally {
                }
            }
        }
        return f123795a;
    }

    /* renamed from: a */
    public static Intent m130580a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i11) {
        return m130581a(context, broadcastReceiver, intentFilter, (String) null, i11);
    }

    /* renamed from: a */
    public static Intent m130581a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, int i11) {
        return m130583a(context, broadcastReceiver, intentFilter, str, m130585b(), i11);
    }

    /* renamed from: a */
    public static Intent m130582a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        return m130583a(context, broadcastReceiver, intentFilter, str, handler, 2);
    }

    /* renamed from: a */
    public static Intent m130583a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, int i11) {
        if (context == null || broadcastReceiver == null || intentFilter == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, handler, i11);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter, str, handler);
    }
}
