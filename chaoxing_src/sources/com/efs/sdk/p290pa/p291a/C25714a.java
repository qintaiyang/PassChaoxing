package com.efs.sdk.p290pa.p291a;

import android.app.Application;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.efs.sdk.p290pa.PAANRListener;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.pa.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25714a {

    /* renamed from: a */
    volatile boolean f98377a;

    /* renamed from: b */
    final Handler f98378b;

    /* renamed from: c */
    final Thread f98379c;

    /* renamed from: d */
    long f98380d;

    /* renamed from: e */
    long f98381e;

    /* renamed from: f */
    boolean f98382f;

    /* renamed from: g */
    Handler f98383g;

    /* renamed from: h */
    PAANRListener f98384h;

    /* renamed from: i */
    long f98385i;

    /* renamed from: j */
    long f98386j;

    /* renamed from: k */
    final long f98387k;

    /* renamed from: l */
    boolean f98388l;

    /* renamed from: m */
    final Runnable f98389m;

    /* renamed from: n */
    final Runnable f98390n;

    /* renamed from: o */
    private HandlerThread f98391o;

    /* renamed from: p */
    private Application f98392p;

    public C25714a(Application application, long j11) {
        this(application, j11, true);
    }

    /* renamed from: a */
    public static boolean m105123a(StringBuilder sb2) {
        Set<Map.Entry<Thread, StackTraceElement[]>> setEntrySet = Thread.getAllStackTraces().entrySet();
        if (setEntrySet.size() == 0) {
            return false;
        }
        boolean z11 = false;
        for (Map.Entry<Thread, StackTraceElement[]> entry : setEntrySet) {
            Thread key = entry.getKey();
            StackTraceElement[] value = entry.getValue();
            if (key.getId() == Looper.getMainLooper().getThread().getId()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(key.getName());
                sb3.append(" ");
                sb3.append(key.getPriority());
                sb3.append(" ");
                sb3.append(key.getState());
                sb3.append("\n");
                for (StackTraceElement stackTraceElement : value) {
                    String string = stackTraceElement.toString();
                    sb3.append("  at  ");
                    sb3.append(string);
                    sb3.append('\n');
                }
                sb3.append("\n");
                sb2.insert(0, (CharSequence) sb3);
                z11 = true;
            } else {
                sb2.append(key.getName());
                sb2.append(" ");
                sb2.append(key.getPriority());
                sb2.append(" ");
                sb2.append(key.getState());
                sb2.append("\n");
                for (StackTraceElement stackTraceElement2 : value) {
                    String string2 = stackTraceElement2.toString();
                    sb2.append("  at  ");
                    sb2.append(string2);
                    sb2.append('\n');
                }
                sb2.append("\n");
            }
        }
        if (!z11) {
            sb2.insert(0, m105122a(Looper.getMainLooper().getThread()));
        }
        return true;
    }

    public C25714a(Application application, long j11, boolean z11) {
        this.f98377a = true;
        this.f98381e = 4L;
        this.f98382f = true;
        this.f98385i = 0L;
        this.f98389m = new Runnable() { // from class: com.efs.sdk.pa.a.a.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public final void run() {
                PAANRListener pAANRListener;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C25714a.this.f98382f) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                C25714a c25714a = C25714a.this;
                long j12 = jUptimeMillis - c25714a.f98386j;
                if (j12 > c25714a.f98387k && (pAANRListener = c25714a.f98384h) != null) {
                    pAANRListener.unexcept(Long.valueOf(j12));
                }
                if (C25714a.this.f98377a) {
                    C25714a c25714a2 = C25714a.this;
                    c25714a2.f98385i = 0L;
                    c25714a2.f98377a = false;
                    C25714a c25714a3 = C25714a.this;
                    c25714a3.f98378b.postAtFrontOfQueue(c25714a3.f98390n);
                } else {
                    C25714a c25714a4 = C25714a.this;
                    c25714a4.f98385i++;
                    if (!c25714a4.f98377a) {
                        C25714a c25714a5 = C25714a.this;
                        long j13 = c25714a5.f98385i;
                        long j14 = c25714a5.f98381e;
                        if (j13 >= j14 && j13 == j14) {
                            StringBuilder sb2 = new StringBuilder();
                            if (c25714a5.f98388l) {
                                sb2.append(C25714a.m105122a(c25714a5.f98379c));
                            } else if (C25714a.m105123a(sb2)) {
                            }
                            if (c25714a5.f98384h != null && sb2.length() > 0) {
                                c25714a5.f98384h.anrStack(sb2.toString());
                            }
                        }
                    }
                }
                C25714a.this.f98386j = SystemClock.uptimeMillis();
                C25714a c25714a6 = C25714a.this;
                c25714a6.f98383g.postDelayed(c25714a6.f98389m, c25714a6.f98380d);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.f98390n = new Runnable() { // from class: com.efs.sdk.pa.a.a.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public final void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C25714a.this.f98377a = true;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.f98387k = j11;
        this.f98392p = application;
        this.f98388l = z11;
        long j12 = ((long) (j11 * 0.8f)) / this.f98381e;
        this.f98380d = j12;
        if (j12 < 100) {
            this.f98380d = 100L;
            this.f98381e = j11 / 100;
        }
        Log.i("Matrix.AnrTracer", "anrTrace, final mAnrBeatTime:" + this.f98380d + ", mAnrBeatRate:" + this.f98380d);
        this.f98379c = Looper.getMainLooper().getThread();
        this.f98378b = new Handler(Looper.getMainLooper());
        HandlerThread handlerThread = new HandlerThread("ANR HANDLER THREAD");
        this.f98391o = handlerThread;
        handlerThread.start();
        this.f98383g = new Handler(this.f98391o.getLooper());
    }

    /* renamed from: a */
    public static String m105122a(Thread thread) {
        StringBuilder sb2 = new StringBuilder();
        StackTraceElement[] stackTrace = thread.getStackTrace();
        sb2.append(thread.getName());
        sb2.append(" ");
        sb2.append(thread.getPriority());
        sb2.append(" ");
        sb2.append(thread.getState());
        sb2.append("\n");
        for (StackTraceElement stackTraceElement : stackTrace) {
            String string = stackTraceElement.toString();
            sb2.append("  at  ");
            sb2.append(string);
            sb2.append('\n');
        }
        sb2.append("\n");
        return sb2.toString();
    }
}
