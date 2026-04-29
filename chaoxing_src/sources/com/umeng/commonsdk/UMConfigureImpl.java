package com.umeng.commonsdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30761bd;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.utils.onMessageSendListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMConfigureImpl {

    /* renamed from: e */
    private static final int f118853e = 1000;

    /* renamed from: f */
    private static ScheduledExecutorService f118854f;

    /* renamed from: g */
    private static Context f118855g;

    /* renamed from: a */
    private static String f118849a = C30761bd.m125244b().m125247b(C30761bd.f117876o);

    /* renamed from: b */
    private static CopyOnWriteArrayList<onMessageSendListener> f118850b = new CopyOnWriteArrayList<>();

    /* renamed from: c */
    private static int f118851c = 0;

    /* renamed from: d */
    private static boolean f118852d = false;

    /* renamed from: h */
    private static int f118856h = 0;

    /* renamed from: i */
    private static Runnable f118857i = new Runnable() { // from class: com.umeng.commonsdk.UMConfigureImpl.1
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (UMConfigureImpl.f118851c == 0 || UMConfigureImpl.f118856h >= 10) {
                    if (!UMConfigureImpl.f118852d) {
                        boolean unused = UMConfigureImpl.f118852d = true;
                        UMConfigureImpl.m125918b(UMConfigureImpl.f118855g);
                    }
                    if (UMConfigureImpl.f118854f != null) {
                        UMConfigureImpl.f118854f.shutdown();
                        ScheduledExecutorService unused2 = UMConfigureImpl.f118854f = null;
                    }
                }
                UMConfigureImpl.m125924f();
            } catch (Exception unused3) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static synchronized void m125918b(Context context) {
        try {
            UMEnvelopeBuild.setTransmissionSendFlag(true);
            CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList = f118850b;
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
                Iterator<onMessageSendListener> it = f118850b.iterator();
                while (it.hasNext()) {
                    it.next().onMessageSend();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    private static void m125919c(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(f118849a, 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean(f118849a, true);
                editorEdit.commit();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    private static boolean m125922d(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(f118849a, 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getBoolean(f118849a, false);
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: f */
    public static /* synthetic */ int m125924f() {
        int i11 = f118856h;
        f118856h = i11 + 1;
        return i11;
    }

    public static void init(Context context) {
        if (context == null) {
            return;
        }
        f118855g = context;
        try {
            if (f118851c < 1) {
                UMEnvelopeBuild.setTransmissionSendFlag(true);
                return;
            }
            if (m125922d(context)) {
                UMEnvelopeBuild.setTransmissionSendFlag(true);
                return;
            }
            UMEnvelopeBuild.setTransmissionSendFlag(false);
            m125919c(context);
            if (f118854f == null) {
                ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
                f118854f = scheduledExecutorServiceNewScheduledThreadPool;
                scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(f118857i, 0L, 100L, TimeUnit.MILLISECONDS);
            }
        } catch (Exception unused) {
        }
    }

    public static synchronized void registerInterruptFlag() {
        try {
            f118851c++;
        } catch (Exception unused) {
        }
    }

    public static synchronized void registerMessageSendListener(onMessageSendListener onmessagesendlistener) {
        CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList;
        try {
            CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList2 = f118850b;
            if (copyOnWriteArrayList2 != null) {
                copyOnWriteArrayList2.add(onmessagesendlistener);
            }
            if (UMEnvelopeBuild.getTransmissionSendFlag() && (copyOnWriteArrayList = f118850b) != null && copyOnWriteArrayList.size() > 0) {
                Iterator<onMessageSendListener> it = f118850b.iterator();
                while (it.hasNext()) {
                    it.next().onMessageSend();
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void removeInterruptFlag() {
        try {
            f118851c--;
        } catch (Exception unused) {
        }
    }

    public static synchronized void removeMessageSendListener(onMessageSendListener onmessagesendlistener) {
        try {
            CopyOnWriteArrayList<onMessageSendListener> copyOnWriteArrayList = f118850b;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.remove(onmessagesendlistener);
            }
        } catch (Exception unused) {
        }
    }
}
