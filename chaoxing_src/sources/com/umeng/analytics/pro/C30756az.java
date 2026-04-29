package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.az */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30756az {

    /* renamed from: a */
    public static Handler f117826a = null;

    /* renamed from: b */
    public static final int f117827b = 101;

    /* renamed from: c */
    private static HandlerThread f117828c = null;

    /* renamed from: d */
    private static HashMap<Integer, a> f117829d = null;

    /* renamed from: e */
    private static final int f117830e = 256;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.az$a */
    public interface a {
        /* renamed from: a */
        void mo125209a(Object obj, int i11);
    }

    /* renamed from: a */
    public static void m125204a(Context context, int i11, int i12, a aVar, Object obj, long j11) {
        if (context == null || aVar == null) {
            return;
        }
        if (f117829d == null) {
            f117829d = new HashMap<>();
        }
        Integer numValueOf = Integer.valueOf(i12 / 100);
        if (!f117829d.containsKey(numValueOf)) {
            f117829d.put(numValueOf, aVar);
        }
        if (f117828c == null || f117826a == null) {
            m125203a();
        }
        try {
            Handler handler = f117826a;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.what = i11;
                messageObtainMessage.arg1 = i12;
                messageObtainMessage.obj = obj;
                f117826a.sendMessageDelayed(messageObtainMessage, j11);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m125208b(Message message) {
        int i11 = message.arg1;
        Object obj = message.obj;
        Integer numValueOf = Integer.valueOf(i11 / 100);
        HashMap<Integer, a> map = f117829d;
        if (map == null) {
            return;
        }
        a aVar = map.containsKey(numValueOf) ? f117829d.get(numValueOf) : null;
        if (aVar != null) {
            aVar.mo125209a(obj, i11);
        }
    }

    private C30756az() {
    }

    /* renamed from: a */
    public static void m125205a(Context context, int i11, a aVar, Object obj) {
        m125204a(context, 256, i11, aVar, obj, 0L);
    }

    /* renamed from: a */
    public static void m125206a(Context context, int i11, a aVar, Object obj, long j11) {
        m125204a(context, 256, i11, aVar, obj, j11);
    }

    /* renamed from: a */
    private static synchronized void m125203a() {
        try {
            if (f117828c == null) {
                HandlerThread handlerThread = new HandlerThread("ck_dispatch");
                f117828c = handlerThread;
                handlerThread.start();
                if (f117826a == null) {
                    f117826a = new Handler(f117828c.getLooper()) { // from class: com.umeng.analytics.pro.az.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            if (message.what == 256) {
                                C30756az.m125208b(message);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    };
                }
            }
        } catch (Throwable unused) {
        }
    }
}
