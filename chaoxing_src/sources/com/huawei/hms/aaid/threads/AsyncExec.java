package com.huawei.hms.aaid.threads;

import android.util.Log;
import com.huawei.hms.opendevice.RunnableC27525o;
import com.huawei.hms.opendevice.ThreadFactoryC27513c;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AsyncExec {

    /* renamed from: a */
    private static final ThreadPoolExecutor f102533a = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC27513c("SeqIO"), new ThreadPoolExecutor.AbortPolicy());

    public static void submitSeqIO(Runnable runnable) {
        try {
            f102533a.execute(new RunnableC27525o(runnable));
        } catch (Exception e11) {
            Log.e("HmsPushThreads", "submit seq io task failed, Exception:" + e11);
        }
    }
}
