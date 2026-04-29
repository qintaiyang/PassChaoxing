package com.umeng.powersdk;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.powersdk.C31329c;
import java.lang.ref.WeakReference;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PowerManager {
    public static final String TAG = "PowerManager";

    /* renamed from: a */
    private static Context f120455a = null;

    /* renamed from: b */
    private static boolean f120456b = false;

    /* renamed from: c */
    private static EfsReporter f120457c = null;

    /* renamed from: d */
    private static PowerConfigManager f120458d = null;
    public static boolean isDebug = true;

    public static Context getApplicationContext() {
        return f120455a;
    }

    public static PowerConfigManager getPowerConfigManager() {
        return f120458d;
    }

    public static EfsReporter getReporter() {
        return f120457c;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f A[Catch: all -> 0x0086, TryCatch #1 {all -> 0x0086, blocks: (B:8:0x000f, B:10:0x0015, B:13:0x001c, B:15:0x0020, B:5:0x0007), top: B:31:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void init(Context context, EfsReporter efsReporter) {
        String str;
        if (context == null || efsReporter == null) {
            try {
                if (isDebug) {
                    str = "init power manager error! parameter is null!";
                } else {
                    if (!isInit()) {
                        f120455a = context.getApplicationContext();
                        f120457c = efsReporter;
                        f120458d = new PowerConfigManager(context, efsReporter);
                        f120456b = true;
                        final C31329c c31329c = C31329c.a.f120483a;
                        try {
                            if (getPowerConfigManager() == null || !getPowerConfigManager().enableTracer()) {
                                return;
                            }
                            SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("efs_power", 0);
                            if (sharedPreferences != null) {
                                c31329c.f120468b = sharedPreferences.getInt("apm_powerperf_collect_interval", 5);
                                c31329c.f120469c = sharedPreferences.getInt("apm_powerperf_collect_max_period_sec", 100);
                            }
                            final HandlerThread handlerThread = new HandlerThread("power-info");
                            handlerThread.start();
                            final Handler handler = new Handler(handlerThread.getLooper()) { // from class: com.umeng.powersdk.c.1
                                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                @Override // android.os.Handler
                                public final void handleMessage(Message message) {
                                    NBSRunnableInstrumentation.preRunMethod(this);
                                    super.handleMessage(message);
                                    if (message.what == C31329c.this.f120467a) {
                                        try {
                                            handlerThread.quit();
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                            return;
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            };
                            handler.post(new Runnable() { // from class: com.umeng.powersdk.c.2
                                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                @Override // java.lang.Runnable
                                public final void run() {
                                    NBSRunnableInstrumentation.preRunMethod(this);
                                    try {
                                        final C31329c c31329c2 = C31329c.this;
                                        final Handler handler2 = handler;
                                        final int i11 = c31329c2.f120468b;
                                        final int i12 = c31329c2.f120469c;
                                        final long jElapsedRealtime = SystemClock.elapsedRealtime();
                                        handler2.post(new Runnable() { // from class: com.umeng.powersdk.c.3
                                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                NBSRunnableInstrumentation.preRunMethod(this);
                                                if (C31329c.this.f120471e) {
                                                    if (SystemClock.elapsedRealtime() - jElapsedRealtime > i12 * 1000) {
                                                        handler2.sendEmptyMessage(C31329c.this.f120467a);
                                                    } else {
                                                        try {
                                                            EfsJSONLog efsJSONLog = new EfsJSONLog("powerperf");
                                                            efsJSONLog.put("power", C31329c.this.m126946a());
                                                            EfsReporter reporter = PowerManager.getReporter();
                                                            if (reporter != null) {
                                                                reporter.send(efsJSONLog);
                                                            }
                                                        } catch (Throwable unused) {
                                                        }
                                                        handler2.postDelayed(this, i11 * 1000);
                                                    }
                                                } else {
                                                    handler2.postDelayed(this, i11 * 1000);
                                                }
                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                            }
                                        });
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    } catch (Throwable unused) {
                                        handler.sendEmptyMessage(C31329c.this.f120467a);
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    }
                                }
                            });
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    }
                    if (!isDebug) {
                        return;
                    } else {
                        str = "invalid init ！";
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
                return;
            }
        }
        Log.e(TAG, str);
    }

    public static boolean isInit() {
        return f120456b;
    }

    public static void onActivityResumed(Activity activity) {
        C31329c c31329c = C31329c.a.f120483a;
        try {
            if (getPowerConfigManager() != null && getPowerConfigManager().enableTracer()) {
                c31329c.f120470d = new WeakReference<>(activity);
            }
        } catch (Throwable unused) {
        }
    }

    public static void onActivityStarted(Activity activity) {
        C31329c c31329c = C31329c.a.f120483a;
        try {
            if (getPowerConfigManager() != null && getPowerConfigManager().enableTracer() && activity != null) {
                if (c31329c.f120473g) {
                    c31329c.f120473g = false;
                    return;
                }
                int i11 = c31329c.f120472f + 1;
                c31329c.f120472f = i11;
                if (i11 == 1) {
                    c31329c.f120471e = true;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void onActivityStopped(Activity activity) {
        C31329c c31329c = C31329c.a.f120483a;
        try {
            if (getPowerConfigManager() != null && getPowerConfigManager().enableTracer() && activity != null) {
                if (activity.isChangingConfigurations()) {
                    c31329c.f120473g = true;
                    return;
                }
                int i11 = c31329c.f120472f - 1;
                c31329c.f120472f = i11;
                if (i11 == 0) {
                    c31329c.f120471e = false;
                }
            }
        } catch (Throwable unused) {
        }
    }
}
