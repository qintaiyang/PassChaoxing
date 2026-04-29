package com.huawei.hms.adapter.sysobs;

import android.os.Handler;
import android.os.Looper;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.huawei.hms.support.log.HMSLog;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ApkResolutionFailedManager {

    /* renamed from: c */
    private static final ApkResolutionFailedManager f102608c = new ApkResolutionFailedManager();

    /* renamed from: a */
    private final Handler f102609a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    private final Map<String, Runnable> f102610b = new HashMap(2);

    public static ApkResolutionFailedManager getInstance() {
        return f102608c;
    }

    private ApkResolutionFailedManager() {
    }

    public void postTask(String str, Runnable runnable) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            HMSLog.m112534e("ApkResolutionFailedManager", "postTask is not in main thread");
        } else {
            this.f102610b.put(str, runnable);
            this.f102609a.postDelayed(runnable, C23470c.f86893b);
        }
    }

    public void removeTask(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            HMSLog.m112534e("ApkResolutionFailedManager", "removeTask is not in main thread");
            return;
        }
        Runnable runnableRemove = this.f102610b.remove(str);
        if (runnableRemove == null) {
            HMSLog.m112534e("ApkResolutionFailedManager", "cancel runnable is null");
        } else {
            this.f102609a.removeCallbacks(runnableRemove);
        }
    }

    public void removeValueOnly(String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            HMSLog.m112534e("ApkResolutionFailedManager", "removeValueOnly is not in main thread");
        } else {
            this.f102610b.remove(str);
        }
    }
}
