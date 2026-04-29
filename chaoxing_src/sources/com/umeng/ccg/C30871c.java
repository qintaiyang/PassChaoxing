package com.umeng.ccg;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.ccg.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30871c {

    /* renamed from: a */
    public static Handler f118783a = null;

    /* renamed from: b */
    public static final int f118784b = 101;

    /* renamed from: c */
    public static final int f118785c = 102;

    /* renamed from: d */
    public static final int f118786d = 103;

    /* renamed from: e */
    public static final int f118787e = 104;

    /* renamed from: f */
    public static final int f118788f = 105;

    /* renamed from: g */
    public static final int f118789g = 106;

    /* renamed from: h */
    public static final int f118790h = 107;

    /* renamed from: i */
    public static final int f118791i = 0;

    /* renamed from: j */
    public static final int f118792j = 1;

    /* renamed from: k */
    public static final int f118793k = 2;

    /* renamed from: l */
    public static final int f118794l = 201;

    /* renamed from: m */
    public static final int f118795m = 202;

    /* renamed from: n */
    public static final int f118796n = 203;

    /* renamed from: o */
    public static final int f118797o = 204;

    /* renamed from: p */
    public static final int f118798p = 301;

    /* renamed from: q */
    public static final int f118799q = 302;

    /* renamed from: r */
    public static final int f118800r = 303;

    /* renamed from: s */
    public static final int f118801s = 304;

    /* renamed from: t */
    public static final int f118802t = 305;

    /* renamed from: u */
    private static HandlerThread f118803u = null;

    /* renamed from: v */
    private static HashMap<Integer, a> f118804v = null;

    /* renamed from: w */
    private static final int f118805w = 256;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.ccg.c$a */
    public interface a {
        /* renamed from: a */
        void mo125858a(Object obj, int i11);
    }

    /* renamed from: a */
    public static void m125853a(Context context, int i11, int i12, a aVar, Object obj, long j11) {
        if (context == null || aVar == null) {
            return;
        }
        if (f118804v == null) {
            f118804v = new HashMap<>();
        }
        Integer numValueOf = Integer.valueOf(i12 / 100);
        if (!f118804v.containsKey(numValueOf)) {
            f118804v.put(numValueOf, aVar);
        }
        if (f118803u == null || f118783a == null) {
            m125852a();
        }
        try {
            Handler handler = f118783a;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.what = i11;
                messageObtainMessage.arg1 = i12;
                messageObtainMessage.obj = obj;
                f118783a.sendMessageDelayed(messageObtainMessage, j11);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m125857b(Message message) {
        int i11 = message.arg1;
        Object obj = message.obj;
        Integer numValueOf = Integer.valueOf(i11 / 100);
        HashMap<Integer, a> map = f118804v;
        if (map == null) {
            return;
        }
        a aVar = map.containsKey(numValueOf) ? f118804v.get(numValueOf) : null;
        if (aVar != null) {
            aVar.mo125858a(obj, i11);
        }
    }

    private C30871c() {
    }

    /* renamed from: a */
    public static void m125854a(Context context, int i11, a aVar, Object obj) {
        m125853a(context, 256, i11, aVar, obj, 0L);
    }

    /* renamed from: a */
    public static void m125855a(Context context, int i11, a aVar, Object obj, long j11) {
        m125853a(context, 256, i11, aVar, obj, j11);
    }

    /* renamed from: a */
    private static synchronized void m125852a() {
        try {
            if (f118803u == null) {
                HandlerThread handlerThread = new HandlerThread("ccg_dispatch");
                f118803u = handlerThread;
                handlerThread.start();
                if (f118783a == null) {
                    f118783a = new Handler(f118803u.getLooper()) { // from class: com.umeng.ccg.c.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // android.os.Handler
                        public void handleMessage(Message message) {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            if (message.what == 256) {
                                C30871c.m125857b(message);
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
