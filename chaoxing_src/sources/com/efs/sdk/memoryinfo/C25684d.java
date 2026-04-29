package com.efs.sdk.memoryinfo;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.memoryinfo.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
final class C25684d implements UMMemoryMonitorApi {

    /* renamed from: A */
    private boolean f98238A;

    /* renamed from: u */
    private boolean f98239u;

    /* renamed from: v */
    private boolean f98240v = true;

    /* renamed from: w */
    private C25682b f98241w;

    /* renamed from: x */
    private WeakReference<Activity> f98242x;

    /* renamed from: y */
    private boolean f98243y;

    /* renamed from: z */
    private int f98244z;

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final String getCurrentActivity() {
        Activity activity;
        WeakReference<Activity> weakReference = this.f98242x;
        return (weakReference == null || (activity = weakReference.get()) == null) ? "" : activity.getClass().getName();
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final boolean isEnable() {
        C25682b c25682b;
        return this.f98240v && (c25682b = this.f98241w) != null && c25682b.f98215b;
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final boolean isForeground() {
        return this.f98243y;
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void onActivityResumed(Activity activity) {
        if (this.f98240v) {
            this.f98242x = new WeakReference<>(activity);
        }
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void onActivityStarted(Activity activity) {
        if (this.f98240v && activity != null) {
            if (this.f98238A) {
                this.f98238A = false;
                return;
            }
            int i11 = this.f98244z + 1;
            this.f98244z = i11;
            if (i11 == 1) {
                this.f98243y = true;
            }
        }
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void onActivityStopped(Activity activity) {
        if (this.f98240v && activity != null) {
            if (activity.isChangingConfigurations()) {
                this.f98238A = true;
                return;
            }
            int i11 = this.f98244z - 1;
            this.f98244z = i11;
            if (i11 == 0) {
                this.f98243y = false;
            }
        }
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void setEnable(boolean z11) {
        this.f98240v = z11;
    }

    @Override // com.efs.sdk.memoryinfo.UMMemoryMonitorApi
    public final void start(Context context, EfsReporter efsReporter) {
        if ((this.f98240v || IntegrationTestingUtil.isIntegrationTestingInPeriod()) && !this.f98239u) {
            this.f98239u = true;
            final C25682b c25682b = new C25682b(context, efsReporter);
            this.f98241w = c25682b;
            c25682b.f98214a.getAllSdkConfig(new String[]{"apm_memperf_sampling_rate", "apm_memperf_collect_interval", "apm_memperf_collect_max_period_sec"}, new IConfigCallback() { // from class: com.efs.sdk.memoryinfo.b.1

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @NBSInstrumented
                /* renamed from: com.efs.sdk.memoryinfo.b$1$1 */
                public class HandlerC421971 extends Handler {

                    /* renamed from: d */
                    final /* synthetic */ HandlerThread f98217d;
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public HandlerC421971(Looper looper, HandlerThread handlerThread) {
                        super(looper);
                        handlerThread = handlerThread;
                    }

                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        super.handleMessage(message);
                        if (message.what == 1) {
                            try {
                                handlerThread.quit();
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return;
                            } catch (Throwable unused) {
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @NBSInstrumented
                /* renamed from: com.efs.sdk.memoryinfo.b$1$2 */
                public class AnonymousClass2 implements Runnable {

                    /* renamed from: f */
                    final /* synthetic */ Handler f98220f;

                    /* renamed from: g */
                    final /* synthetic */ int f98221g;

                    /* renamed from: h */
                    final /* synthetic */ int f98222h;
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    public AnonymousClass2(Handler handler, int i11, int i12) {
                        handler = handler;
                        i = i11;
                        i = i12;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            String string = UUID.randomUUID().toString();
                            String lowerCase = UMUtils.MD5(Process.myPid() + string).toLowerCase();
                            C25682b c25682b = C25682b.this;
                            Handler handler = handler;
                            handler.post(new Runnable() { // from class: com.efs.sdk.memoryinfo.b.2

                                /* renamed from: f */
                                final /* synthetic */ Handler f98224f;

                                /* renamed from: i */
                                final /* synthetic */ long f98225i;

                                /* renamed from: j */
                                final /* synthetic */ int f98226j;

                                /* renamed from: k */
                                final /* synthetic */ C25685e f98227k;

                                /* renamed from: l */
                                final /* synthetic */ String f98228l;

                                /* renamed from: m */
                                final /* synthetic */ int f98229m;
                                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                public AnonymousClass2(long j11, int i11, Handler handler2, C25685e c25685e, String lowerCase2, int i12) {
                                    j = j11;
                                    i = i11;
                                    handler = handler2;
                                    c25685e = c25685e;
                                    str = lowerCase2;
                                    i = i12;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    NBSRunnableInstrumentation.preRunMethod(this);
                                    if (SystemClock.elapsedRealtime() - j > i * 1000) {
                                        handler.sendEmptyMessage(1);
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        return;
                                    }
                                    try {
                                        C25682b.m105057a(C25682b.this, c25685e, str);
                                    } catch (Throwable th2) {
                                        C25686f.m105065a("collect ", th2);
                                    }
                                    handler.postDelayed(this, i * 1000);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            });
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        } catch (Throwable unused) {
                            handler.sendEmptyMessage(1);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                }

                public AnonymousClass1() {
                }

                @Override // com.efs.sdk.base.observer.IConfigCallback
                public final void onChange(Map<String, Object> map) {
                    Object obj;
                    Object obj2;
                    try {
                        if (!C25682b.this.f98215b && (obj = map.get("apm_memperf_sampling_rate")) != null) {
                            int i11 = Integer.parseInt(obj.toString());
                            if ((i11 == 0 || (i11 != 100 && !SamplingWhiteListUtil.isHitWL() && new Random().nextInt(100) > i11)) && !IntegrationTestingUtil.isIntegrationTestingInPeriod()) {
                                return;
                            }
                            Object obj3 = map.get("apm_memperf_collect_interval");
                            if (obj3 == null || (obj2 = map.get("apm_memperf_collect_max_period_sec")) == null) {
                                return;
                            }
                            int i12 = Integer.parseInt(obj3.toString());
                            int i13 = Integer.parseInt(obj2.toString());
                            HandlerThread handlerThread = new HandlerThread("mem-info");
                            handlerThread.start();
                            HandlerC421971 handlerC421971 = new Handler(handlerThread.getLooper()) { // from class: com.efs.sdk.memoryinfo.b.1.1

                                /* renamed from: d */
                                final /* synthetic */ HandlerThread f98217d;
                                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public HandlerC421971(Looper looper, HandlerThread handlerThread2) {
                                    super(looper);
                                    handlerThread = handlerThread2;
                                }

                                @Override // android.os.Handler
                                public final void handleMessage(Message message) {
                                    NBSRunnableInstrumentation.preRunMethod(this);
                                    super.handleMessage(message);
                                    if (message.what == 1) {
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
                            handlerC421971.post(new Runnable() { // from class: com.efs.sdk.memoryinfo.b.1.2

                                /* renamed from: f */
                                final /* synthetic */ Handler f98220f;

                                /* renamed from: g */
                                final /* synthetic */ int f98221g;

                                /* renamed from: h */
                                final /* synthetic */ int f98222h;
                                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                public AnonymousClass2(Handler handlerC4219712, int i122, int i132) {
                                    handler = handlerC4219712;
                                    i = i122;
                                    i = i132;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    NBSRunnableInstrumentation.preRunMethod(this);
                                    try {
                                        String string = UUID.randomUUID().toString();
                                        String lowerCase2 = UMUtils.MD5(Process.myPid() + string).toLowerCase();
                                        C25682b c25682b2 = C25682b.this;
                                        Handler handler2 = handler;
                                        handler2.post(new Runnable() { // from class: com.efs.sdk.memoryinfo.b.2

                                            /* renamed from: f */
                                            final /* synthetic */ Handler f98224f;

                                            /* renamed from: i */
                                            final /* synthetic */ long f98225i;

                                            /* renamed from: j */
                                            final /* synthetic */ int f98226j;

                                            /* renamed from: k */
                                            final /* synthetic */ C25685e f98227k;

                                            /* renamed from: l */
                                            final /* synthetic */ String f98228l;

                                            /* renamed from: m */
                                            final /* synthetic */ int f98229m;
                                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                            public AnonymousClass2(long j11, int i112, Handler handler22, C25685e c25685e, String lowerCase22, int i122) {
                                                j = j11;
                                                i = i112;
                                                handler = handler22;
                                                c25685e = c25685e;
                                                str = lowerCase22;
                                                i = i122;
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                NBSRunnableInstrumentation.preRunMethod(this);
                                                if (SystemClock.elapsedRealtime() - j > i * 1000) {
                                                    handler.sendEmptyMessage(1);
                                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                                    return;
                                                }
                                                try {
                                                    C25682b.m105057a(C25682b.this, c25685e, str);
                                                } catch (Throwable th2) {
                                                    C25686f.m105065a("collect ", th2);
                                                }
                                                handler.postDelayed(this, i * 1000);
                                                NBSRunnableInstrumentation.sufRunMethod(this);
                                            }
                                        });
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    } catch (Throwable unused) {
                                        handler.sendEmptyMessage(1);
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    }
                                }
                            });
                            C25682b.this.f98215b = true;
                        }
                    } catch (Throwable th2) {
                        C25686f.m105065a("collect ", th2);
                    }
                }
            });
        }
    }
}
