package com.vivo.push;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31766t {

    /* renamed from: a */
    private static final Handler f121608a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    private static final HandlerThread f121609b;

    /* renamed from: c */
    private static final Handler f121610c;

    /* renamed from: a */
    public static void m128009a(AbstractRunnableC31762s abstractRunnableC31762s) {
        if (abstractRunnableC31762s == null) {
            C31802u.m128134a("PushClientThread", "client thread error, task is null!");
            return;
        }
        int iM128001a = abstractRunnableC31762s.m128001a();
        Message message = new Message();
        message.what = iM128001a;
        message.obj = abstractRunnableC31762s;
        f121610c.sendMessageDelayed(message, 0L);
    }

    static {
        HandlerThread handlerThread = new HandlerThread("push_client_thread");
        f121609b = handlerThread;
        handlerThread.start();
        f121610c = new HandlerC31767u(handlerThread.getLooper());
    }

    /* renamed from: b */
    public static void m128011b(Runnable runnable) {
        f121608a.post(runnable);
    }

    /* renamed from: c */
    public static void m128012c(Runnable runnable) {
        Handler handler = f121610c;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    /* renamed from: a */
    public static void m128010a(Runnable runnable) {
        Handler handler = f121610c;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 15000L);
    }
}
