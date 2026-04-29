package com.huawei.hms.framework.common;

import android.content.Context;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AssetsUtil {
    private static final int GET_SP_TIMEOUT = 5;
    private static final String TAG = "AssetsUtil";
    private static final String THREAD_NAME = "AssetsUtil_Operate";
    private static final ExecutorService EXECUTOR_SERVICE = ExecutorsUtils.newSingleThreadExecutor(THREAD_NAME);

    public static String[] list(final Context context, final String str) {
        if (context == null) {
            Logger.m109882w(TAG, "context is null");
            return new String[0];
        }
        FutureTask futureTask = new FutureTask(new Callable<String[]>() { // from class: com.huawei.hms.framework.common.AssetsUtil.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ String[] call() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                String[] strArrCall2 = call2();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return strArrCall2;
            }

            @Override // java.util.concurrent.Callable
            /* renamed from: call, reason: avoid collision after fix types in other method */
            public String[] call2() throws Exception {
                NBSRunnableInstrumentation.preRunMethod(this);
                String[] list = context.getAssets().list(str);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return list;
            }
        });
        EXECUTOR_SERVICE.execute(futureTask);
        try {
            return (String[]) futureTask.get(5L, TimeUnit.SECONDS);
        } catch (InterruptedException e11) {
            Logger.m109883w(TAG, "get local config files from sp task interrupted", e11);
            return new String[0];
        } catch (ExecutionException e12) {
            Logger.m109883w(TAG, "get local config files from sp task failed", e12);
            return new String[0];
        } catch (TimeoutException unused) {
            Logger.m109882w(TAG, "get local config files from sp task timed out");
            return new String[0];
        } catch (Exception unused2) {
            Logger.m109882w(TAG, "get local config files from sp task occur unknown Exception");
            return new String[0];
        } finally {
            futureTask.cancel(true);
        }
    }

    public static InputStream open(Context context, String str) throws IOException {
        if (context == null) {
            Logger.m109882w(TAG, "context is null");
            return null;
        }
        try {
            return context.getAssets().open(str);
        } catch (RuntimeException e11) {
            Logger.m109876e(TAG, "AssetManager has been destroyed", e11);
            return null;
        }
    }
}
