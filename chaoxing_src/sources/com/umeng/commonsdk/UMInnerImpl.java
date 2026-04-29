package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.commonsdk.internal.C30905d;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.C30910c;
import com.umeng.commonsdk.internal.utils.C30918k;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.C30965d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class UMInnerImpl {
    private static boolean isInternal;

    public static synchronized void initAndSendInternal(final Context context) {
        if (context != null) {
            try {
                if (!isInternal) {
                    new Thread(new Runnable() { // from class: com.umeng.commonsdk.UMInnerImpl.2
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            try {
                                String currentProcessName = UMFrUtils.getCurrentProcessName(context);
                                String packageName = context.getPackageName();
                                if (!TextUtils.isEmpty(currentProcessName) && !TextUtils.isEmpty(packageName) && currentProcessName.equals(packageName)) {
                                    try {
                                        if (FieldManager.allow(C30965d.f119444aq) && !C30910c.m126043a(context).m126045a()) {
                                            C30910c.m126043a(context).m126046b();
                                        }
                                    } catch (Throwable th2) {
                                        ULog.m126175e(UMModuleRegister.INNER, "e is " + th2);
                                    }
                                    try {
                                        C30918k.m126068b(context);
                                    } catch (Throwable th3) {
                                        ULog.m126175e(UMModuleRegister.INNER, "e is " + th3);
                                    }
                                }
                            } catch (Throwable th4) {
                                UMCrashManager.reportCrash(context, th4);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }).start();
                    isInternal = true;
                    sendInternal(context);
                }
            } finally {
            }
        }
    }

    private static synchronized void sendInternal(final Context context) {
        if (context != null) {
            try {
                new Thread(new Runnable() { // from class: com.umeng.commonsdk.UMInnerImpl.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        try {
                            String currentProcessName = UMFrUtils.getCurrentProcessName(context);
                            String packageName = context.getPackageName();
                            if (!TextUtils.isEmpty(currentProcessName) && !TextUtils.isEmpty(packageName) && currentProcessName.equals(packageName)) {
                                try {
                                    C30905d.m126012b(context);
                                } catch (Throwable th2) {
                                    ULog.m126175e(UMModuleRegister.INNER, "e is " + th2);
                                }
                            }
                        } catch (Throwable th3) {
                            UMCrashManager.reportCrash(context, th3);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }).start();
                isInternal = true;
            } finally {
            }
        }
    }
}
