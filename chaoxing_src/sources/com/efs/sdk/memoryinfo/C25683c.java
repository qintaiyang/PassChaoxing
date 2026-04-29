package com.efs.sdk.memoryinfo;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import com.fanzhou.document.SpeechInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.memoryinfo.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
final class C25683c {
    final String activity;

    /* renamed from: bg */
    final String f98230bg;

    /* renamed from: n */
    final long f98231n;

    /* renamed from: o */
    final long f98232o;

    /* renamed from: p */
    final long f98233p;

    /* renamed from: q */
    final long f98234q;

    /* renamed from: r */
    final float f98235r;

    /* renamed from: s */
    final long f98236s;

    /* renamed from: t */
    final long f98237t;

    public C25683c(Context context) {
        String str;
        Debug.MemoryInfo[] processMemoryInfo;
        Debug.MemoryInfo memoryInfo = null;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && (processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()})) != null && processMemoryInfo.length > 0) {
                memoryInfo = processMemoryInfo[0];
            }
        } catch (Throwable unused) {
        }
        if (memoryInfo == null) {
            memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
        }
        if (UMMemoryMonitor.get().isForeground()) {
            str = "fg";
        } else {
            str = SpeechInfo.BEGIN;
        }
        this.f98230bg = str;
        this.f98231n = memoryInfo.getTotalPss() * 1024;
        this.f98232o = memoryInfo.dalvikPss * 1024;
        this.f98233p = memoryInfo.nativePss * 1024;
        this.f98236s = C25686f.m105064a(memoryInfo) * 1024;
        long jFreeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        this.f98234q = jFreeMemory;
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        if (jMaxMemory != 0) {
            this.f98235r = (jFreeMemory * 1.0f) / jMaxMemory;
        } else {
            this.f98235r = 1.0f;
        }
        this.f98237t = C25686f.m105063a() * 1024;
        this.activity = UMMemoryMonitor.get().getCurrentActivity();
    }
}
